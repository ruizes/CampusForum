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

    // 关联的帖子
    @ManyToOne
    @JoinColumn(name = "posts_id")
    private Posts posts;

    // 审核内容
    @Column(columnDefinition = "text")
    private String content;

    // 审核结果：0-通过，1-拦截
    private Integer result;

    // 违规原因
    private String reason;

    // 匹配到的关键词
    private String matchedKeywords;

    // 审核时间
    @Column(nullable = false)
    @JsonFormat(pattern = Constants.DATETIME_FORMAT, timezone = "GMT+8")
    private Date auditTime;

    // 审核类型：0-自动审核，1-人工审核
    private Integer auditType;

    // getter和setter方法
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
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

    public String getMatchedKeywords() {
        return matchedKeywords;
    }

    public void setMatchedKeywords(String matchedKeywords) {
        this.matchedKeywords = matchedKeywords;
    }

    public Date getAuditTime() {
        return auditTime;
    }

    public void setAuditTime(Date auditTime) {
        this.auditTime = auditTime;
    }

    public Integer getAuditType() {
        return auditType;
    }

    public void setAuditType(Integer auditType) {
        this.auditType = auditType;
    }
}
