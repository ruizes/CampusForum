package com.qxczh.common.dao;

import com.qxczh.common.entity.AuditKeyword;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AuditKeywordDao extends JpaRepository<AuditKeyword, Integer>, JpaSpecificationExecutor<AuditKeyword> {

    // 查询启用的关键词
    List<AuditKeyword> findByStatus(Integer status);

    // 根据关键词类型查询启用的关键词
    List<AuditKeyword> findByTypeAndStatus(Integer type, Integer status);
}
