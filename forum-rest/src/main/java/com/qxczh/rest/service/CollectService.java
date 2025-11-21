package com.qxczh.rest.service;

import com.qxczh.common.entity.Collect;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;

import java.util.List;

/**
 * 收藏服务接口
 */
public interface CollectService {

    // 收藏帖子
    Collect collectPosts(User user, Posts posts);

    // 取消收藏帖子
    void uncollectPosts(User user, Posts posts);

    // 判断用户是否收藏了帖子
    boolean isCollected(User user, Posts posts);

    // 获取用户的收藏列表
    List<Collect> getUserCollects(User user);

    // 获取用户的收藏列表（分页）
    List<Collect> getUserCollects(User user, int page, int size);

    // 获取用户收藏的帖子列表
    List<Posts> getUserCollectedPosts(User user);

    // 获取用户收藏的帖子列表（分页）
    List<Posts> getUserCollectedPosts(User user, int page, int size);
}
