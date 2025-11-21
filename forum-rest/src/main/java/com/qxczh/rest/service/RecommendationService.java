package com.qxczh.rest.service;

import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;

import java.util.List;

/**
 * 智能推荐服务接口
 */
public interface RecommendationService {

    // 根据用户行为推荐帖子
    List<Posts> recommendPostsByUserBehavior(User user, int limit);

    // 根据帖子推荐相似帖子
    List<Posts> recommendSimilarPosts(Posts posts, int limit);

    // 根据用户推荐相似用户
    List<User> recommendSimilarUsers(User user, int limit);

    // 记录用户浏览行为
    void recordUserBrowse(User user, Posts posts, Integer duration);

    // 获取用户的兴趣标签
    List<String> getUserInterestLabels(User user);
}
