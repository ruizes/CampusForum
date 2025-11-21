package com.qxczh.common.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * 审核关键词
 */
@Entity
@Table(name = "cczu_forum_audit_keyword")
public class AuditKeyword implements Serializable {

    @Id
    @GeneratedValue
    private Integer id;

    // 关键词内容
    @Column(unique = true, nullable = false)
    private String keyword;

    // 关键词类型（1：敏感词，2：广告词，3：违规词等）
    @Column(nullable = false)
    private Integer type;

    // 状态（1：启用，0：禁用）
    @Column(nullable = false)
    private Integer status = 1;

    // 创建时间
    @Column(nullable = false)
    private Date createTime;

    // 更新时间
    private Date updateTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}