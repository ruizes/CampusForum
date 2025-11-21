package com.qxczh.common.dao;

import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.Posts;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditRecordDao extends JpaRepository<AuditRecord, Integer>, JpaSpecificationExecutor<AuditRecord> {

    // 根据帖子查询审核记录
    List<AuditRecord> findByPosts(Posts posts);

    // 查询最近的审核记录
    @Query("select a from AuditRecord a order by a.auditTime desc")
    List<AuditRecord> findRecentAuditRecords();
}
