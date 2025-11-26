package com.qxczh.common.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.qxczh.common.utils.Constants;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * 用户行为记录
 */
@Entity
@Table(name = "cczu_forum_user_behavior")
public class UserBehavior implements Serializable {

    @Id
    @GeneratedValue
    private Integer id;

    //与用户的关联关系
    @ManyToOne
    @JoinColumn(nullable = false, name = "user_id")
    private User user;

    //与帖子的关联关系（可为空，如关注用户行为）
    @ManyToOne
    @JoinColumn(name = "posts_id")
    private Posts posts;

    //行为类型：1-浏览帖子，2-收藏帖子，3-关注用户，4-点赞帖子，5-回复帖子
    @Column(name = "behavior_type", nullable = false)
    private int behaviorType;

    //行为时间
    @Column(name = "behavior_time", nullable = false)
    @JsonFormat(pattern = Constants.DATETIME_FORMAT, timezone = "GMT+8")
    private Date behaviorTime;

    //关联的用户ID（如关注用户行为时的被关注用户ID）
    @Column(name = "related_user_id")
    private Integer relatedUserId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Posts getPosts() {
        return posts;
    }

    public void setPosts(Posts posts) {
        this.posts = posts;
    }

    public int getBehaviorType() {
        return behaviorType;
    }

    public void setBehaviorType(int behaviorType) {
        this.behaviorType = behaviorType;
    }

    public Date getBehaviorTime() {
        return behaviorTime;
    }

    public void setBehaviorTime(Date behaviorTime) {
        this.behaviorTime = behaviorTime;
    }

    public Integer getRelatedUserId() {
        return relatedUserId;
    }

    public void setRelatedUserId(Integer relatedUserId) {
        this.relatedUserId = relatedUserId;
    }

    @Override
    public String toString() {
        return "UserBehavior{" +
                "id=" + id +
                ", user=" + user +
                ", posts=" + posts +
                ", behaviorType=" + behaviorType +
                ", behaviorTime=" + behaviorTime +
                ", relatedUserId=" + relatedUserId +
                '}';
    }
}