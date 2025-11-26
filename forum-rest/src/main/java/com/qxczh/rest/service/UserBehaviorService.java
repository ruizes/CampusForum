package com.qxczh.rest.service;

import com.qxczh.common.base.BaseService;
import com.qxczh.common.entity.UserBehavior;
import com.qxczh.common.entity.User;

import java.util.List;

public interface UserBehaviorService extends BaseService<UserBehavior> {
    /**
     * 记录用户行为
     * @param userBehavior 用户行为对象
     */
    void recordUserBehavior(UserBehavior userBehavior);

    /**
     * 根据用户ID获取用户行为记录
     * @param userId 用户ID
     * @return 用户行为记录列表
     */
    List<UserBehavior> getUserBehaviorByUserId(Integer userId);

    /**
     * 根据用户ID和行为类型获取用户行为记录
     * @param userId 用户ID
     * @param behaviorType 行为类型
     * @return 用户行为记录列表
     */
    List<UserBehavior> getUserBehaviorByUserIdAndType(Integer userId, int behaviorType);

    /**
     * 获取用户的浏览历史
     * @param userId 用户ID
     * @return 浏览历史列表
     */
    List<UserBehavior> getUserBrowseHistory(Integer userId);

    /**
     * 获取用户的收藏列表
     * @param userId 用户ID
     * @return 收藏列表
     */
    List<UserBehavior> getUserFavorites(Integer userId);

    /**
     * 获取用户的关注列表
     * @param userId 用户ID
     * @return 关注列表
     */
    List<UserBehavior> getUserFollows(Integer userId);
}
