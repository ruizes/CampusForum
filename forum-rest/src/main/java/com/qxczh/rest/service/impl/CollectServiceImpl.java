package com.qxczh.rest.service.impl;

import com.qxczh.common.base.BaseServiceImpl;
import com.qxczh.common.dao.CollectDao;
import com.qxczh.common.entity.Collect;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import com.qxczh.common.exception.ServiceProcessException;
import com.qxczh.rest.service.CollectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class CollectServiceImpl extends BaseServiceImpl<CollectDao, Collect> implements CollectService {

    @Override
    @Transactional
    public Collect collectPosts(User user, Posts posts) {
        try {
            // 检查用户是否已经收藏了该帖子
            Collect existingCollect = repository.findByUserAndPosts(user, posts);
            if (existingCollect != null) {
                return existingCollect;
            }
            
            // 创建新的收藏记录
            Collect collect = new Collect();
            collect.setUser(user);
            collect.setPosts(posts);
            collect.setInitTime(new Date());
            
            return repository.save(collect);
        } catch (Exception e) {
            throw new ServiceProcessException("收藏帖子失败！", e);
        }
    }

    @Override
    @Transactional
    public void uncollectPosts(User user, Posts posts) {
        try {
            // 检查用户是否已经收藏了该帖子
            Collect existingCollect = repository.findByUserAndPosts(user, posts);
            if (existingCollect != null) {
                repository.delete(existingCollect);
            }
        } catch (Exception e) {
            throw new ServiceProcessException("取消收藏帖子失败！", e);
        }
    }

    @Override
    public boolean isCollected(User user, Posts posts) {
        try {
            Collect collect = repository.findByUserAndPosts(user, posts);
            return collect != null;
        } catch (Exception e) {
            throw new ServiceProcessException("检查收藏状态失败！", e);
        }
    }

    @Override
    public List<Collect> getUserCollects(User user) {
        try {
            return repository.findByUserOrderByInitTimeDesc(user);
        } catch (Exception e) {
            throw new ServiceProcessException("获取用户收藏列表失败！", e);
        }
    }

    @Override
    public List<Collect> getUserCollects(User user, int page, int size) {
        try {
            // 这里需要根据实际的分页实现来修改
            // 假设使用Spring Data JPA的Pageable分页
            org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page - 1, size, org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "initTime"));
            return repository.findByUserOrderByInitTimeDesc(user, pageable);
        } catch (Exception e) {
            throw new ServiceProcessException("获取用户收藏列表失败！", e);
        }
    }

    @Override
    public List<Posts> getUserCollectedPosts(User user) {
        try {
            return repository.findCollectedPostsByUser(user);
        } catch (Exception e) {
            throw new ServiceProcessException("获取用户收藏的帖子列表失败！", e);
        }
    }

    @Override
    public List<Posts> getUserCollectedPosts(User user, int page, int size) {
        try {
            // 这里需要根据实际的分页实现来修改
            // 假设使用Spring Data JPA的Pageable分页
            org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page - 1, size, org.springframework.data.domain.Sort.by(org.springframework.data.domain.Sort.Direction.DESC, "initTime"));
            return repository.findCollectedPostsByUser(user, pageable);
        } catch (Exception e) {
            throw new ServiceProcessException("获取用户收藏的帖子列表失败！", e);
        }
    }
}