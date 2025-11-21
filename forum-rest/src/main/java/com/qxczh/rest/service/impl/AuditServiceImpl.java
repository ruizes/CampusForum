package com.qxczh.rest.service.impl;

import com.qxczh.common.base.BaseServiceImpl;
import com.qxczh.common.dao.AuditKeywordDao;
import com.qxczh.common.dao.AuditRecordDao;
import com.qxczh.common.entity.AuditKeyword;
import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import com.qxczh.common.exception.ServiceProcessException;
import com.qxczh.rest.service.AuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class AuditServiceImpl extends BaseServiceImpl<AuditKeywordDao, AuditKeyword> implements AuditService {

    @Autowired
    private AuditRecordDao auditRecordDao;

    @Override
    @Transactional
    public AuditRecord auditPosts(Posts posts, User user) {
        try {
            // 获取所有启用的关键词
            List<AuditKeyword> keywords = repository.findByStatus(1);
            
            // 检查帖子标题和内容是否包含违规关键词
            List<String> violationKeywords = new ArrayList<>();
            
            // 检查标题
            if (posts.getTitle() != null && !posts.getTitle().isEmpty()) {
                violationKeywords.addAll(checkContentForKeywords(posts.getTitle(), keywords));
            }
            
            // 检查内容
            if (posts.getContent() != null && !posts.getContent().isEmpty()) {
                violationKeywords.addAll(checkContentForKeywords(posts.getContent(), keywords));
            }
            
            // 创建审核记录
            AuditRecord auditRecord = new AuditRecord();
            auditRecord.setPosts(posts);
            auditRecord.setType(1); // AI自动审核
            auditRecord.setAuditTime(new Date());
            auditRecord.setAuditorId(0); // AI审核，审核人员ID为0
            
            if (violationKeywords.isEmpty()) {
                // 审核通过
                auditRecord.setResult(1);
                auditRecord.setReason("内容合规，审核通过");
            } else {
                // 审核不通过，拦截帖子
                auditRecord.setResult(2);
                auditRecord.setReason("内容包含违规关键词");
                auditRecord.setViolationKeywords(String.join(",", violationKeywords));
            }
            
            // 保存审核记录
            auditRecordDao.save(auditRecord);
            
            return auditRecord;
        } catch (Exception e) {
            throw new ServiceProcessException("帖子审核失败！", e);
        }
    }

    @Override
    @Transactional
    public AuditKeyword addKeyword(AuditKeyword keyword) {
        try {
            keyword.setCreateTime(new Date());
            keyword.setUpdateTime(new Date());
            return repository.save(keyword);
        } catch (Exception e) {
            throw new ServiceProcessException("添加关键词失败！", e);
        }
    }

    @Override
    @Transactional
    public void deleteKeyword(Integer id) {
        try {
            repository.delete(id);
        } catch (Exception e) {
            throw new ServiceProcessException("删除关键词失败！", e);
        }
    }

    @Override
    @Transactional
    public AuditKeyword updateKeyword(AuditKeyword keyword) {
        try {
            keyword.setUpdateTime(new Date());
            return repository.save(keyword);
        } catch (Exception e) {
            throw new ServiceProcessException("更新关键词失败！", e);
        }
    }

    @Override
    public AuditKeyword getKeywordById(Integer id) {
        try {
            return repository.findOne(id);
        } catch (Exception e) {
            throw new ServiceProcessException("根据ID查询关键词失败！", e);
        }
    }

    @Override
    public List<AuditKeyword> getAllKeywords() {
        try {
            return repository.findAll();
        } catch (Exception e) {
            throw new ServiceProcessException("获取关键词列表失败！", e);
        }
    }

    @Override
    public List<AuditKeyword> getEnabledKeywords() {
        try {
            return repository.findByStatus(1);
        } catch (Exception e) {
            throw new ServiceProcessException("获取启用的关键词失败！", e);
        }
    }

    @Override
    public List<AuditRecord> getAuditRecords() {
        try {
            return auditRecordDao.findRecentAuditRecords();
        } catch (Exception e) {
            throw new ServiceProcessException("获取审核记录失败！", e);
        }
    }

    @Override
    public List<AuditRecord> getAuditRecordsByPosts(Posts posts) {
        try {
            return auditRecordDao.findByPosts(posts);
        } catch (Exception e) {
            throw new ServiceProcessException("获取帖子审核记录失败！", e);
        }
    }

    @Override
    @Transactional
    public AuditRecord manualAuditPosts(Posts posts, Integer auditorId, Integer result, String reason) {
        try {
            // 创建人工审核记录
            AuditRecord auditRecord = new AuditRecord();
            auditRecord.setPosts(posts);
            auditRecord.setType(2); // 人工审核
            auditRecord.setResult(result);
            auditRecord.setReason(reason);
            auditRecord.setAuditTime(new Date());
            auditRecord.setAuditorId(auditorId);
            
            // 保存审核记录
            auditRecordDao.save(auditRecord);
            
            return auditRecord;
        } catch (Exception e) {
            throw new ServiceProcessException("人工审核帖子失败！", e);
        }
    }

    /**
     * 检查内容中是否包含违规关键词
     * @param content 要检查的内容
     * @param keywords 违规关键词列表
     * @return 包含的违规关键词列表
     */
    private List<String> checkContentForKeywords(String content, List<AuditKeyword> keywords) {
        List<String> violationKeywords = new ArrayList<>();
        
        for (AuditKeyword keyword : keywords) {
            // 使用正则表达式匹配关键词，忽略大小写
            Pattern pattern = Pattern.compile(keyword.getKeyword(), Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(content);
            
            if (matcher.find()) {
                violationKeywords.add(keyword.getKeyword());
            }
        }
        
        return violationKeywords;
    }
}