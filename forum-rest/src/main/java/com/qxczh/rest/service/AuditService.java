package com.qxczh.rest.service;

import com.qxczh.common.entity.AuditKeyword;
import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;

import java.util.List;

/**
 * AI审核服务接口
 */
public interface AuditService {

    // 审核帖子内容
    AuditRecord auditPosts(Posts posts, User user);

    // 添加审核关键词
    AuditKeyword addKeyword(AuditKeyword keyword);

    // 删除审核关键词
    void deleteKeyword(Integer id);

    // 更新审核关键词
    AuditKeyword updateKeyword(AuditKeyword keyword);

    // 根据ID查询审核关键词
    AuditKeyword getKeywordById(Integer id);

    // 查询所有审核关键词
    List<AuditKeyword> getAllKeywords();

    // 查询启用的审核关键词
    List<AuditKeyword> getEnabledKeywords();

    // 查询审核记录
    List<AuditRecord> getAuditRecords();

    // 根据帖子查询审核记录
    List<AuditRecord> getAuditRecordsByPosts(Posts posts);

    // 人工审核帖子
    AuditRecord manualAuditPosts(Posts posts, Integer auditorId, Integer result, String reason);
}
