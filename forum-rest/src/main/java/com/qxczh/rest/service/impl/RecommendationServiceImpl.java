package com.qxczh.rest.service.impl;

import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import com.qxczh.common.entity.UserBehavior;
import com.qxczh.rest.service.PostsService;
import com.qxczh.rest.service.RecommendationService;
import com.qxczh.rest.service.UserBehaviorService;
import com.qxczh.rest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecommendationServiceImpl implements RecommendationService {

    @Autowired
    private UserBehaviorService userBehaviorService;

    @Autowired
    private PostsService postsService;

    @Autowired
    private UserService userService;

    @Override
    public List<Posts> recommendPostsForUser(Integer userId, int limit) {
        // 简单的推荐算法：根据用户的浏览历史和收藏记录，推荐相同标签的帖子
        List<Posts> recommendedPosts = new ArrayList<>();

        // 获取用户的浏览历史和收藏记录
        List<UserBehavior> browseHistory = userBehaviorService.getUserBrowseHistory(userId);
        List<UserBehavior> favorites = userBehaviorService.getUserFavorites(userId);

        // 合并浏览历史和收藏记录
        List<UserBehavior> userBehaviors = new ArrayList<>();
        if (browseHistory != null) {
            userBehaviors.addAll(browseHistory);
        }
        if (favorites != null) {
            userBehaviors.addAll(favorites);
        }

        // 提取用户感兴趣的标签
        List<Integer> interestedLabelIds = userBehaviors.stream()
                .filter(behavior -> behavior.getPosts() != null && behavior.getPosts().getLabel() != null)
                .map(behavior -> behavior.getPosts().getLabel().getId())
                .distinct()
                .collect(Collectors.toList());

        // 根据感兴趣的标签推荐帖子
        if (!interestedLabelIds.isEmpty()) {
            // 这里简单起见，只取第一个感兴趣的标签来推荐帖子
            Integer labelId = interestedLabelIds.get(0);
            Page<Posts> postsPage = postsService.getPostsByPage("", "", 0, limit);
            recommendedPosts = postsPage.getContent().stream()
                    .filter(post -> post.getLabel().getId().equals(labelId))
                    .limit(limit)
                    .collect(Collectors.toList());
        }

        // 如果推荐的帖子数量不足，补充热门帖子
        if (recommendedPosts.size() < limit) {
            Page<Posts> hotPostsPage = postsService.getPostsByPage("", "", 0, limit - recommendedPosts.size());
            recommendedPosts.addAll(hotPostsPage.getContent());
        }

        return recommendedPosts;
    }

    @Override
    public List<User> recommendUsersForUser(Integer userId, int limit) {
        // 简单的推荐算法：推荐关注同一用户的其他用户，或者发布相同标签帖子的用户
        List<User> recommendedUsers = new ArrayList<>();

        // 获取用户关注的用户
        List<UserBehavior> follows = userBehaviorService.getUserFollows(userId);

        if (follows != null && !follows.isEmpty()) {
            // 这里简单起见，只取第一个关注的用户，推荐关注该用户的其他用户
            Integer followedUserId = follows.get(0).getRelatedUserId();
            List<UserBehavior> otherFollows = userBehaviorService.getUserBehaviorByUserIdAndType(followedUserId, 3);
            if (otherFollows != null) {
                recommendedUsers = otherFollows.stream()
                        .map(behavior -> userService.findOne(behavior.getRelatedUserId()))
                        .filter(user -> user != null && !user.getId().equals(userId))
                        .distinct()
                        .limit(limit)
                        .collect(Collectors.toList());
            }
        }

        // 如果推荐的用户数量不足，补充活跃用户
        if (recommendedUsers.size() < limit) {
            // 这里简单起见，直接取前几个用户
            List<User> allUsers = userService.findAll();
            if (allUsers != null) {
                recommendedUsers.addAll(allUsers.stream()
                        .filter(user -> !user.getId().equals(userId))
                        .limit(limit - recommendedUsers.size())
                        .collect(Collectors.toList()));
            }
        }

        return recommendedUsers;
    }

    @Override
    public List<Posts> recommendRelatedPosts(Integer postsId, int limit) {
        // 简单的推荐算法：推荐相同标签的帖子
        List<Posts> recommendedPosts = new ArrayList<>();

        Posts posts = postsService.findOne(postsId);
        if (posts != null && posts.getLabel() != null) {
            Integer labelId = posts.getLabel().getId();
            Page<Posts> postsPage = postsService.getPostsByPage("", "", 0, limit + 1);
            recommendedPosts = postsPage.getContent().stream()
                    .filter(post -> post.getLabel().getId().equals(labelId) && !post.getId().equals(postsId))
                    .limit(limit)
                    .collect(Collectors.toList());
        }

        return recommendedPosts;
    }
}
