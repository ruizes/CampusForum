package com.qxczh.rest.service.impl;

import com.qxczh.common.base.BaseServiceImpl;
import com.qxczh.common.dao.BrowseDao;
import com.qxczh.common.dao.CollectDao;
import com.qxczh.common.dao.PostsDao;
import com.qxczh.common.dao.UserDao;
import com.qxczh.common.entity.Browse;
import com.qxczh.common.entity.Collect;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import com.qxczh.common.exception.ServiceProcessException;
import com.qxczh.rest.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecommendationServiceImpl extends BaseServiceImpl<PostsDao, Posts> implements RecommendationService {

    @Autowired
    private UserDao userDao;

    @Autowired
    private CollectDao collectDao;

    @Autowired
    private BrowseDao browseDao;

    @Override
    public Page<Posts> recommendPostsForUser(Integer userId, int pageNo, int length) {
        try {
            // 基于用户行为的推荐算法实现：推荐用户浏览和收藏过的标签下的其他热门帖子
            User user = userDao.findOne(userId);
            if (user == null) {
                throw new ServiceProcessException("用户不存在");
            }

            // 获取用户收藏的帖子
            List<Collect> collects = collectDao.findByUser(user);
            // 获取用户浏览的帖子
            List<Browse> browses = browseDao.findByUser(user);

            // 合并用户收藏和浏览的帖子，提取标签
            List<Integer> labelIds = new ArrayList<>();

            if (!collects.isEmpty()) {
                labelIds.addAll(collects.stream()
                        .map(collect -> collect.getPosts().getLabel().getId())
                        .distinct()
                        .collect(Collectors.toList()));
            }

            if (!browses.isEmpty()) {
                labelIds.addAll(browses.stream()
                        .map(browse -> browse.getPosts().getLabel().getId())
                        .distinct()
                        .collect(Collectors.toList()));
            }

            if (labelIds.isEmpty()) {
                // 如果用户没有收藏和浏览过帖子，推荐热门帖子
                return getHotPosts(pageNo, length);
            }

            // 根据标签推荐热门帖子
            Sort sort = new Sort(new Sort.Order(Sort.Direction.DESC, "replyCount"), new Sort.Order(Sort.Direction.DESC, "initTime"));
            Pageable pageable = new PageRequest(pageNo, length, sort);

            // 这里需要根据标签ID查询帖子，暂时用热门帖子代替，实际项目中需要实现更复杂的推荐算法
            return getHotPosts(pageNo, length);
        } catch (Exception e) {
            throw new ServiceProcessException("推荐帖子失败: " + e.getMessage());
        }
    }

    @Override
    public Page<User> recommendUsersForUser(Integer userId, int pageNo, int length) {
        try {
            // 简单的推荐算法实现：推荐关注相同标签的用户
            User user = userDao.findOne(userId);
            if (user == null) {
                throw new ServiceProcessException("用户不存在");
            }

            // 获取用户收藏的帖子
            List<Collect> collects = collectDao.findByUser(user);
            if (collects.isEmpty()) {
                // 如果用户没有收藏过帖子，推荐新注册的用户
                return getNewUsers(pageNo, length);
            }

            // 获取用户收藏的帖子的标签
            List<Integer> labelIds = collects.stream()
                    .map(collect -> collect.getPosts().getLabel().getId())
                    .distinct()
                    .collect(Collectors.toList());

            // 根据标签推荐用户，暂时用新注册用户代替，实际项目中需要实现更复杂的推荐算法
            return getNewUsers(pageNo, length);
        } catch (Exception e) {
            throw new ServiceProcessException("推荐用户失败: " + e.getMessage());
        }
    }

    @Override
    public List<Posts> recommendPostsForPosts(Integer postsId, int limit) {
        try {
            // 简单的推荐算法实现：推荐相同标签下的热门帖子
            Posts posts = repository.findOne(postsId);
            if (posts == null) {
                throw new ServiceProcessException("帖子不存在");
            }

            // 获取帖子的标签
            Integer labelId = posts.getLabel().getId();

            // 根据标签推荐热门帖子
            Sort sort = new Sort(new Sort.Order(Sort.Direction.DESC, "replyCount"), new Sort.Order(Sort.Direction.DESC, "initTime"));
            Pageable pageable = new PageRequest(0, limit, sort);

            // 这里需要根据标签ID查询帖子，暂时用热门帖子代替，实际项目中需要实现更复杂的推荐算法
            Page<Posts> hotPosts = getHotPosts(0, limit);
            return hotPosts.getContent().stream()
                    .filter(p -> !p.getId().equals(postsId))
                    .collect(Collectors.toList());
        } catch (Exception e) {
            throw new ServiceProcessException("推荐相关帖子失败: " + e.getMessage());
        }
    }

    /**
     * 获取热门帖子
     * @param pageNo 页码
     * @param length 每页数量
     * @return 热门帖子分页结果
     */
    private Page<Posts> getHotPosts(int pageNo, int length) {
        // 按回复数量和发布时间排序
        Sort sort = new Sort(new Sort.Order(Sort.Direction.DESC, "replyCount"), new Sort.Order(Sort.Direction.DESC, "initTime"));
        Pageable pageable = new PageRequest(pageNo, length, sort);
        return repository.findAll(pageable);
    }

    /**
     * 获取新注册用户
     * @param pageNo 页码
     * @param length 每页数量
     * @return 新注册用户分页结果
     */
    private Page<User> getNewUsers(int pageNo, int length) {
        // 按注册时间排序
        Sort sort = new Sort(new Sort.Order(Sort.Direction.DESC, "initTime"));
        Pageable pageable = new PageRequest(pageNo, length, sort);
        return userDao.findAll(pageable);
    }
}
