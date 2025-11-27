package com.qxczh.common.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.qxczh.common.utils.Constants;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * 浏览记录
 */
@Entity
@Table(name = "cczu_forum_browse")
public class Browse implements Serializable {

    @Id
    @GeneratedValue
    private Integer id;

    //与帖子的关联关系：立即加载
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(nullable = false, name = "posts_id")
    private Posts posts;

    //与用户的关联关系：立即加载
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(nullable = false, name = "user_id")
    private User user;

    //浏览时间
    @JsonFormat(pattern = Constants.DATETIME_FORMAT)
    private Date browseTime;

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Date getBrowseTime() {
        return browseTime;
    }

    public void setBrowseTime(Date browseTime) {
        this.browseTime = browseTime;
    }
}
