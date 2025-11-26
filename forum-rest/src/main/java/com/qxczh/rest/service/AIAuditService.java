package com.qxczh.rest.service;

import com.qxczh.common.entity.Posts;

public interface AIAuditService {
    /**
     * 审核帖子内容
     * @param posts 帖子对象
     * @return 审核结果：0-待审核，1-审核通过，2-审核驳回
     */
    int auditPosts(Posts posts);

    /**
     * 获取违规原因
     * @return 违规原因
     */
    String getAuditResult();

    /**
     * 添加违规关键词
     * @param keyword 违规关键词
     */
    void addKeyword(String keyword);

    /**
     * 删除违规关键词
     * @param keyword 违规关键词
     */
    void removeKeyword(String keyword);

    /**
     * 获取所有违规关键词
     * @return 违规关键词列表
     */
    Iterable<String> getKeywords();
}