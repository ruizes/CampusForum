package com.qxczh.rest.service;

import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;

import java.util.List;

public interface RecommendationService {
    /**
     * 根据用户ID推荐相关帖子
     * @param userId 用户ID
     * @param limit 推荐数量
     * @return 推荐帖子列表
     */
    List<Posts> recommendPostsForUser(Integer userId, int limit);

    /**
     * 根据用户ID推荐相关用户
     * @param userId 用户ID
     * @param limit 推荐数量
     * @return 推荐用户列表
     */
    List<User> recommendUsersForUser(Integer userId, int limit);

    /**
     * 根据帖子ID推荐相关帖子
     * @param postsId 帖子ID
     * @param limit 推荐数量
     * @return 推荐帖子列表
     */
    List<Posts> recommendRelatedPosts(Integer postsId, int limit);
}
