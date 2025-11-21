package com.qxczh.rest.service.impl;

import com.qxczh.common.base.BaseServiceImpl;
import com.qxczh.common.dao.*;
import com.qxczh.common.entity.*;
import com.qxczh.common.exception.ServiceProcessException;
import com.qxczh.rest.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendationServiceImpl implements RecommendationService {

    @Autowired
    private BrowseRecordDao browseRecordDao;

    @Autowired
    private CollectDao collectDao;

    @Autowired
    private PostsDao postsDao;

    @Autowired
    private UserDao userDao;

    @Autowired
    private LabelDao labelDao;

    @Override
    public List<Posts> recommendPostsByUserBehavior(User user, int limit) {
        try {
            // 获取用户最近浏览的帖子
            List<Posts> recentBrowsePosts = browseRecordDao.findRecentBrowsePostsByUser(user, 10);
            
            // 获取用户收藏的帖子
            List<Posts> collectedPosts = collectDao.findCollectedPostsByUser(user);
            
            // 合并用户行为数据
            Set<Posts> userBehaviorPosts = new HashSet<>();
            userBehaviorPosts.addAll(recentBrowsePosts);
            userBehaviorPosts.addAll(collectedPosts);
            
            // 如果用户没有行为数据，推荐热门帖子
            if (userBehaviorPosts.isEmpty()) {
                return getHotPosts(limit);
            }
            
            // 获取用户感兴趣的标签
            List<String> interestLabels = getUserInterestLabels(user);
            
            // 根据兴趣标签推荐帖子
            List<Posts> recommendedPosts = new ArrayList<>();
            
            for (String labelName : interestLabels) {
                Label label = labelDao.findByName(labelName);
                if (label != null) {
                    Pageable pageable = new PageRequest(0, limit, new Sort(Sort.Direction.DESC, "id"));
                    List<Posts> postsByLabel = postsDao.findByLabel(label, pageable).getContent();
                    
                    // 过滤掉用户已经浏览或收藏过的帖子
                    for (Posts posts : postsByLabel) {
                        if (!userBehaviorPosts.contains(posts) && !recommendedPosts.contains(posts)) {
                            recommendedPosts.add(posts);
                            if (recommendedPosts.size() >= limit) {
                                return recommendedPosts;
                            }
                        }
                    }
                }
            }
            
            // 如果推荐的帖子不够，补充热门帖子
            if (recommendedPosts.size() < limit) {
                List<Posts> hotPosts = getHotPosts(limit - recommendedPosts.size());
                for (Posts posts : hotPosts) {
                    if (!recommendedPosts.contains(posts)) {
                        recommendedPosts.add(posts);
                    }
                }
            }
            
            return recommendedPosts;
        } catch (Exception e) {
            throw new ServiceProcessException("推荐帖子失败！", e);
        }
    }

    @Override
    public List<Posts> recommendSimilarPosts(Posts posts, int limit) {
        try {
            // 获取帖子的标签
            Label postsLabel = posts.getLabel();
            
            // 根据相同标签推荐帖子
            Pageable pageable = new PageRequest(0, limit + 1, new Sort(Sort.Direction.DESC, "id"));
            List<Posts> similarPosts = postsDao.findByLabel(postsLabel, pageable).getContent();
            
            // 过滤掉当前帖子本身
            List<Posts> result = new ArrayList<>();
            for (Posts p : similarPosts) {
                if (!p.getId().equals(posts.getId())) {
                    result.add(p);
                    if (result.size() >= limit) {
                        break;
                    }
                }
            }
            
            return result;
        } catch (Exception e) {
            throw new ServiceProcessException("推荐相似帖子失败！", e);
        }
    }

    @Override
    public List<User> recommendSimilarUsers(User user, int limit) {
        try {
            // 获取用户感兴趣的标签
            List<String> interestLabels = getUserInterestLabels(user);
            
            // 如果用户没有兴趣标签，推荐活跃用户
            if (interestLabels.isEmpty()) {
                return getActiveUsers(limit);
            }
            
            // 根据兴趣标签推荐用户
            List<User> recommendedUsers = new ArrayList<>();
            
            for (String labelName : interestLabels) {
                Label label = labelDao.findByName(labelName);
                if (label != null) {
                    // 获取该标签下的热门帖子
                    Pageable pageable = new PageRequest(0, 20, new Sort(Sort.Direction.DESC, "id"));
                    List<Posts> postsByLabel = postsDao.findByLabel(label, pageable).getContent();
                    
                    // 获取发布这些帖子的用户
                    for (Posts posts : postsByLabel) {
                        User postUser = posts.getUser();
                        if (!postUser.getId().equals(user.getId()) && !recommendedUsers.contains(postUser)) {
                            recommendedUsers.add(postUser);
                            if (recommendedUsers.size() >= limit) {
                                return recommendedUsers;
                            }
                        }
                    }
                }
            }
            
            // 如果推荐的用户不够，补充活跃用户
            if (recommendedUsers.size() < limit) {
                List<User> activeUsers = getActiveUsers(limit - recommendedUsers.size());
                for (User activeUser : activeUsers) {
                    if (!recommendedUsers.contains(activeUser)) {
                        recommendedUsers.add(activeUser);
                    }
                }
            }
            
            return recommendedUsers;
        } catch (Exception e) {
            throw new ServiceProcessException("推荐相似用户失败！", e);
        }
    }

    @Override
    @Transactional
    public void recordUserBrowse(User user, Posts posts, Integer duration) {
        try {
            // 检查用户是否已经浏览过该帖子
            BrowseRecord existingRecord = browseRecordDao.findByUserAndPosts(user, posts);
            
            if (existingRecord != null) {
                // 更新浏览时间和时长
                existingRecord.setBrowseTime(new Date());
                if (duration != null) {
                    existingRecord.setDuration(duration);
                }
                browseRecordDao.save(existingRecord);
            } else {
                // 创建新的浏览记录
                BrowseRecord browseRecord = new BrowseRecord();
                browseRecord.setUser(user);
                browseRecord.setPosts(posts);
                browseRecord.setBrowseTime(new Date());
                browseRecord.setDuration(duration);
                browseRecordDao.save(browseRecord);
            }
        } catch (Exception e) {
            throw new ServiceProcessException("记录用户浏览行为失败！", e);
        }
    }

    @Override
    public List<String> getUserInterestLabels(User user) {
        try {
            // 获取用户最近浏览的帖子
            List<Posts> recentBrowsePosts = browseRecordDao.findRecentBrowsePostsByUser(user, 20);
            
            // 获取用户收藏的帖子
            List<Posts> collectedPosts = collectDao.findCollectedPostsByUser(user);
            
            // 合并用户行为数据
            List<Posts> userBehaviorPosts = new ArrayList<>();
            userBehaviorPosts.addAll(recentBrowsePosts);
            userBehaviorPosts.addAll(collectedPosts);
            
            // 如果用户没有行为数据，返回空列表
            if (userBehaviorPosts.isEmpty()) {
                return new ArrayList<>();
            }
            
            // 统计用户感兴趣的标签
            Map<String, Integer> labelCountMap = new HashMap<>();
            
            for (Posts posts : userBehaviorPosts) {
                Label label = posts.getLabel();
                if (label != null) {
                    String labelName = label.getName();
                    labelCountMap.put(labelName, labelCountMap.getOrDefault(labelName, 0) + 1);
                }
            }
            
            // 按标签出现次数排序，取前5个
            List<Map.Entry<String, Integer>> sortedLabelEntries = labelCountMap.entrySet()
                    .stream()
                    .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                    .limit(5)
                    .collect(Collectors.toList());
            
            // 提取标签名称
            List<String> interestLabels = new ArrayList<>();
            for (Map.Entry<String, Integer> entry : sortedLabelEntries) {
                interestLabels.add(entry.getKey());
            }
            
            return interestLabels;
        } catch (Exception e) {
            throw new ServiceProcessException("获取用户兴趣标签失败！", e);
        }
    }

    /**
     * 获取热门帖子
     * @param limit 数量限制
     * @return 热门帖子列表
     */
    private List<Posts> getHotPosts(int limit) {
        // 这里简化处理，实际应该根据回复数、浏览量等综合排序
        Pageable pageable = new PageRequest(0, limit, new Sort(Sort.Direction.DESC, "replyCount", "id"));
        return postsDao.findAll(pageable).getContent();
    }

    /**
     * 获取活跃用户
     * @param limit 数量限制
     * @return 活跃用户列表
     */
    private List<User> getActiveUsers(int limit) {
        // 这里简化处理，实际应该根据发帖数、回复数等综合排序
        Pageable pageable = new PageRequest(0, limit, new Sort(Sort.Direction.DESC, "id"));
        return userDao.findAll(pageable).getContent();
    }
}