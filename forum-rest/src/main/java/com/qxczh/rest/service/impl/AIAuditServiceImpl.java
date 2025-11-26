package com.qxczh.rest.service.impl;

import com.qxczh.common.entity.Posts;
import com.qxczh.rest.service.AIAuditService;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.HashSet;
import java.util.Set;

@Service
public class AIAuditServiceImpl implements AIAuditService {

    // 违规关键词集合
    private Set<String> keywords = new HashSet<>();

    // 审核结果
    private String auditResult;

    // 初始化默认违规关键词
    @PostConstruct
    public void init() {
        // 添加一些默认的违规关键词
        keywords.add("敏感词1");
        keywords.add("敏感词2");
        keywords.add("违规内容");
        keywords.add("不良信息");
    }

    @Override
    public int auditPosts(Posts posts) {
        auditResult = null;

        if (posts == null || posts.getContent() == null || posts.getTitle() == null) {
            auditResult = "帖子内容或标题不能为空";
            return 2; // 审核驳回
        }

        // 检查标题中是否包含违规关键词
        String title = posts.getTitle().toLowerCase();
        for (String keyword : keywords) {
            if (title.contains(keyword.toLowerCase())) {
                auditResult = "标题包含违规关键词：" + keyword;
                return 2; // 审核驳回
            }
        }

        // 检查内容中是否包含违规关键词
        String content = posts.getContent().toLowerCase();
        for (String keyword : keywords) {
            if (content.contains(keyword.toLowerCase())) {
                auditResult = "内容包含违规关键词：" + keyword;
                return 2; // 审核驳回
            }
        }

        // 审核通过
        auditResult = "审核通过";
        return 1;
    }

    @Override
    public String getAuditResult() {
        return auditResult;
    }

    @Override
    public void addKeyword(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            keywords.add(keyword.trim());
        }
    }

    @Override
    public void removeKeyword(String keyword) {
        if (keyword != null) {
            keywords.remove(keyword);
        }
    }

    @Override
    public Iterable<String> getKeywords() {
        return keywords;
    }
}