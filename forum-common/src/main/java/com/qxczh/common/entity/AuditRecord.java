package com.qxczh.common.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.qxczh.common.utils.Constants;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * 审核记录
 */
@Entity
@Table(name = "cczu_forum_audit_record")
public class AuditRecord implements Serializable {

    @Id
    @GeneratedValue
    private Integer id;

    // 关联的帖子ID
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(nullable = false, name = "posts_id")
    private Posts posts;

    // 审核类型（1：AI自动审核，2：人工审核）
    @Column(nullable = false)
    private Integer type;

    // 审核结果（1：通过，2：拦截，3：待审核）
    @Column(nullable = false)
    private Integer result;

    // 违规原因
    private String reason;

    // 违规关键词（逗号分隔）
    private String violationKeywords;

    // 审核时间
    @Column(nullable = false)
    @JsonFormat(pattern = Constants.DATETIME_FORMAT, timezone = "GMT+8")
    private Date auditTime;

    // 审核人员ID（AI审核时为0）
    private Integer auditorId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Posts getPosts() {
        return posts;
    }

    public void setPosts(Posts posts) {
        this.posts = posts;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getResult() {
        return result;
    }

    public void setResult(Integer result) {
        this.result = result;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getViolationKeywords() {
        return violationKeywords;
    }

    public void setViolationKeywords(String violationKeywords) {
        this.violationKeywords = violationKeywords;
    }

    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }

    public Integer getAuditorId() {
        return auditorId;
    }

    public void setAuditorId(Integer auditorId) {
        this.auditorId = auditorId;
    }
}