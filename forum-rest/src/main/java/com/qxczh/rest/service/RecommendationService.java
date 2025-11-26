package com.qxczh.rest.service;

import com.qxczh.common.base.BaseService;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import org.springframework.data.domain.Page;

import java.util.List;

public interface RecommendationService extends BaseService<Posts> {

    /**
     * 根据用户行为推荐相关帖子
     * @param userId 用户ID
     * @param pageNo 页码
     * @param length 每页数量
     * @return 推荐帖子列表
     */
    Page<Posts> recommendPostsForUser(Integer userId, int pageNo, int length);

    /**
     * 根据用户行为推荐相关用户
     * @param userId 用户ID
     * @param pageNo 页码
     * @param length 每页数量
     * @return 推荐用户列表
     */
    Page<User> recommendUsersForUser(Integer userId, int pageNo, int length);

    /**
     * 根据帖子推荐相关帖子
     * @param postsId 帖子ID
     * @param limit 推荐数量
     * @return 推荐帖子列表
     */
    List<Posts> recommendPostsForPosts(Integer postsId, int limit);
}
