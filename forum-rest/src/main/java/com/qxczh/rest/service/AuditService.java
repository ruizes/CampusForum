package com.qxczh.rest.service;

import com.qxczh.common.base.BaseService;
import com.qxczh.common.entity.AuditKeyword;
import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.Posts;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AuditService extends BaseService<AuditRecord> {

    /**
     * 审核帖子内容
     * @param posts 帖子对象
     * @return 审核记录
     */
    AuditRecord auditPosts(Posts posts);

    /**
     * 添加审核关键词
     * @param keyword 关键词对象
     * @return 关键词对象
     */
    AuditKeyword addKeyword(AuditKeyword keyword);

    /**
     * 删除审核关键词
     * @param id 关键词ID
     */
    void deleteKeyword(Integer id);

    /**
     * 更新审核关键词
     * @param keyword 关键词对象
     * @return 关键词对象
     */
    AuditKeyword updateKeyword(AuditKeyword keyword);

    /**
     * 查询所有审核关键词
     * @return 关键词列表
     */
    List<AuditKeyword> getAllKeywords();

    /**
     * 分页查询审核记录
     * @param pageNo 页码
     * @param length 每页数量
     * @return 审核记录分页结果
     */
    Page<AuditRecord> getAuditRecordsByPage(int pageNo, int length);
}
