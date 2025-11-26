package com.qxczh.rest.service.impl;

import com.qxczh.common.base.BaseServiceImpl;
import com.qxczh.common.dao.UserBehaviorDao;
import com.qxczh.common.entity.UserBehavior;
import com.qxczh.rest.service.UserBehaviorService;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class UserBehaviorServiceImpl extends BaseServiceImpl<UserBehaviorDao, UserBehavior> implements UserBehaviorService {

    @Transactional
    @Override
    public void recordUserBehavior(UserBehavior userBehavior) {
        if (userBehavior != null) {
            userBehavior.setBehaviorTime(new Date());
            repository.save(userBehavior);
        }
    }

    @Override
    public List<UserBehavior> getUserBehaviorByUserId(Integer userId) {
        if (userId == null) {
            return null;
        }
        Sort sort = new Sort(new Sort.Order(Sort.Direction.DESC, "behaviorTime"));
        return repository.findByUserId(userId, sort);
    }

    @Override
    public List<UserBehavior> getUserBehaviorByUserIdAndType(Integer userId, int behaviorType) {
        if (userId == null) {
            return null;
        }
        Sort sort = new Sort(new Sort.Order(Sort.Direction.DESC, "behaviorTime"));
        return repository.findByUserIdAndBehaviorType(userId, behaviorType, sort);
    }

    @Override
    public List<UserBehavior> getUserBrowseHistory(Integer userId) {
        // 行为类型1表示浏览帖子
        return getUserBehaviorByUserIdAndType(userId, 1);
    }

    @Override
    public List<UserBehavior> getUserFavorites(Integer userId) {
        // 行为类型2表示收藏帖子
        return getUserBehaviorByUserIdAndType(userId, 2);
    }

    @Override
    public List<UserBehavior> getUserFollows(Integer userId) {
        // 行为类型3表示关注用户
        return getUserBehaviorByUserIdAndType(userId, 3);
    }
}
