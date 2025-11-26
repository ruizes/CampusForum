package com.qxczh.common.dao;

import com.qxczh.common.entity.AuditRecord;
import com.qxczh.common.entity.Posts;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditRecordDao extends JpaRepository<AuditRecord, Integer>, JpaSpecificationExecutor<AuditRecord> {

    // 根据帖子查询审核记录
    AuditRecord findByPosts(Posts posts);

    // 分页查询审核记录
    Page<AuditRecord> findAll(Pageable pageable);
}
