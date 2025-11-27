package com.qxczh.common.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.qxczh.common.utils.Constants;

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

    // 关键词类型
    private String type;

    // 创建时间
    @Column(nullable = false)
    @JsonFormat(pattern = Constants.DATETIME_FORMAT, timezone = "GMT+8")
    private Date createTime;

    // 创建者
    private String creator;

    // 是否启用
    private boolean enabled = true;

    // getter和setter方法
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
