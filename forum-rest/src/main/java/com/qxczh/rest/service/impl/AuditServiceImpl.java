package com.qxczh.rest.service.impl;

import com.qxczh.common.base.BaseServiceImpl;
import com.qxczh.common.dao.AuditKeywordDao;
import com.qxczh.common.dao.AuditRecordDao;
import com.qxczh.common.entity.AuditKeyword;
import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.exception.ServiceProcessException;
import com.qxczh.rest.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class AuditServiceImpl extends BaseServiceImpl<AuditRecordDao, AuditRecord> implements AuditService {

    @Autowired
    private AuditKeywordDao auditKeywordDao;

    @Transactional
    @Override
    public AuditRecord auditPosts(Posts posts) {
        try {
            // 获取所有启用的关键词
            List<AuditKeyword> keywords = auditKeywordDao.findByEnabledTrue();
            if (keywords.isEmpty()) {
                // 没有关键词，直接通过审核
                return createAuditRecord(posts, 0, "无违规内容", "", 0);
            }

            // 构建关键词正则表达式
            StringBuilder regexBuilder = new StringBuilder();
            for (int i = 0; i < keywords.size(); i++) {
                if (i > 0) {
                    regexBuilder.append("|");
                }
                regexBuilder.append(Pattern.quote(keywords.get(i).getKeyword()));
            }
            Pattern pattern = Pattern.compile(regexBuilder.toString(), Pattern.CASE_INSENSITIVE);

            // 检查帖子标题和内容
            String contentToCheck = posts.getTitle() + " " + posts.getContent();
            Matcher matcher = pattern.matcher(contentToCheck);

            List<String> matchedKeywords = new ArrayList<>();
            while (matcher.find()) {
                matchedKeywords.add(matcher.group());
            }

            if (matchedKeywords.isEmpty()) {
                // 没有匹配到关键词，通过审核
                return createAuditRecord(posts, 0, "无违规内容", "", 0);
            } else {
                // 匹配到关键词，拦截帖子
                String matchedKeywordsStr = String.join(", ", matchedKeywords);
                return createAuditRecord(posts, 1, "包含违规关键词", matchedKeywordsStr, 0);
            }
        } catch (Exception e) {
            throw new ServiceProcessException("帖子审核失败: " + e.getMessage());
        }
    }

    @Transactional
    @Override
    public AuditKeyword addKeyword(AuditKeyword keyword) {
        try {
            keyword.setCreateTime(new Date());
            return auditKeywordDao.save(keyword);
        } catch (Exception e) {
            throw new ServiceProcessException("添加关键词失败: " + e.getMessage());
        }
    }

    @Transactional
    @Override
    public void deleteKeyword(Integer id) {
        try {
            auditKeywordDao.delete(id);
        } catch (Exception e) {
            throw new ServiceProcessException("删除关键词失败: " + e.getMessage());
        }
    }

    @Transactional
    @Override
    public AuditKeyword updateKeyword(AuditKeyword keyword) {
        try {
            return auditKeywordDao.save(keyword);
        } catch (Exception e) {
            throw new ServiceProcessException("更新关键词失败: " + e.getMessage());
        }
    }

    @Override
    public List<AuditKeyword> getAllKeywords() {
        try {
            return auditKeywordDao.findAll();
        } catch (Exception e) {
            throw new ServiceProcessException("查询关键词失败: " + e.getMessage());
        }
    }

    @Override
    public Page<AuditRecord> getAuditRecordsByPage(int pageNo, int length) {
        try {
            // 按审核时间倒序排序
            Sort sort = new Sort(new Sort.Order(Sort.Direction.DESC, "auditTime"));
            Pageable pageable = new PageRequest(pageNo, length, sort);
            return repository.findAll(pageable);
        } catch (Exception e) {
            throw new ServiceProcessException("查询审核记录失败: " + e.getMessage());
        }
    }

    /**
     * 创建审核记录
     * @param posts 帖子对象
     * @param result 审核结果：0-通过，1-拦截
     * @param reason 违规原因
     * @param matchedKeywords 匹配到的关键词
     * @param auditType 审核类型：0-自动审核，1-人工审核
     * @return 审核记录对象
     */
    private AuditRecord createAuditRecord(Posts posts, int result, String reason, String matchedKeywords, int auditType) {
        AuditRecord auditRecord = new AuditRecord();
        auditRecord.setPosts(posts);
        auditRecord.setContent(posts.getTitle() + " " + posts.getContent());
        auditRecord.setResult(result);
        auditRecord.setReason(reason);
        auditRecord.setMatchedKeywords(matchedKeywords);
        auditRecord.setAuditTime(new Date());
        auditRecord.setAuditType(auditType);
        return repository.save(auditRecord);
    }
}
