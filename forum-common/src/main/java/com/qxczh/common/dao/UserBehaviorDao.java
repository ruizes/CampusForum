package com.qxczh.common.dao;

import com.qxczh.common.entity.UserBehavior;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserBehaviorDao extends JpaRepository<UserBehavior, Integer> {

    // 根据用户ID和行为类型查询用户行为记录
    List<UserBehavior> findByUserIdAndBehaviorType(Integer userId, Integer behaviorType);

    // 根据用户ID查询所有行为记录
    List<UserBehavior> findByUserId(Integer userId);

    // 根据帖子ID查询所有行为记录
    List<UserBehavior> findByPostsId(Integer postsId);

    // 根据用户ID和帖子ID查询行为记录
    UserBehavior findByUserIdAndPostsId(Integer userId, Integer postsId);

    // 查询用户的浏览历史（按时间倒序）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 1 ORDER BY ub.behaviorTime DESC")
    List<UserBehavior> findBrowseHistoryByUserId(@Param("userId") Integer userId);

    // 查询用户的收藏列表（按时间倒序）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 2 ORDER BY ub.behaviorTime DESC")
    List<UserBehavior> findFavoritesByUserId(@Param("userId") Integer userId);

    // 查询用户的关注列表（按时间倒序）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 3 ORDER BY ub.behaviorTime DESC")
    List<UserBehavior> findFollowsByUserId(@Param("userId") Integer userId);

    // 查询用户的点赞列表（按时间倒序）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 4 ORDER BY ub.behaviorTime DESC")
    List<UserBehavior> findLikesByUserId(@Param("userId") Integer userId);

    // 查询用户的评论列表（按时间倒序）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 5 ORDER BY ub.behaviorTime DESC")
    List<UserBehavior> findCommentsByUserId(@Param("userId") Integer userId);

    // 查询用户的分享列表（按时间倒序）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 6 ORDER BY ub.behaviorTime DESC")
    List<UserBehavior> findSharesByUserId(@Param("userId") Integer userId);

    // 查询用户的举报列表（按时间倒序）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 7 ORDER BY ub.behaviorTime DESC")
    List<UserBehavior> findReportsByUserId(@Param("userId") Integer userId);

    // 查询用户的关注者列表（按时间倒序）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.relatedUserId = :userId AND ub.behaviorType = 3 ORDER BY ub.behaviorTime DESC")
    List<UserBehavior> findFollowersByUserId(@Param("userId") Integer userId);

    // 查询用户的粉丝数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.relatedUserId = :userId AND ub.behaviorType = 3")
    Long countFollowersByUserId(@Param("userId") Integer userId);

    // 查询用户的关注数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 3")
    Long countFollowsByUserId(@Param("userId") Integer userId);

    // 查询用户的点赞数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 4")
    Long countLikesByUserId(@Param("userId") Integer userId);

    // 查询用户的收藏数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 2")
    Long countFavoritesByUserId(@Param("userId") Integer userId);

    // 查询用户的评论数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 5")
    Long countCommentsByUserId(@Param("userId") Integer userId);

    // 查询用户的分享数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 6")
    Long countSharesByUserId(@Param("userId") Integer userId);

    // 查询用户的举报数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 7")
    Long countReportsByUserId(@Param("userId") Integer userId);

    // 查询用户的浏览数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 1")
    Long countBrowseByUserId(@Param("userId") Integer userId);

    // 查询帖子的浏览数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 1")
    Long countBrowseByPostsId(@Param("postsId") Integer postsId);

    // 查询帖子的点赞数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 4")
    Long countLikesByPostsId(@Param("postsId") Integer postsId);

    // 查询帖子的收藏数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 2")
    Long countFavoritesByPostsId(@Param("postsId") Integer postsId);

    // 查询帖子的评论数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 5")
    Long countCommentsByPostsId(@Param("postsId") Integer postsId);

    // 查询帖子的分享数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 6")
    Long countSharesByPostsId(@Param("postsId") Integer postsId);

    // 查询帖子的举报数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 7")
    Long countReportsByPostsId(@Param("postsId") Integer postsId);

    // 查询帖子的关注数量
    @Query("SELECT COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 3")
    Long countFollowsByPostsId(@Param("postsId") Integer postsId);

    // 查询用户是否已经关注了某个用户
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END FROM UserBehavior ub WHERE ub.userId = :userId AND ub.relatedUserId = :relatedUserId AND ub.behaviorType = 3")
    Boolean isFollowing(@Param("userId") Integer userId, @Param("relatedUserId") Integer relatedUserId);

    // 查询用户是否已经收藏了某个帖子
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END FROM UserBehavior ub WHERE ub.userId = :userId AND ub.postsId = :postsId AND ub.behaviorType = 2")
    Boolean isFavorite(@Param("userId") Integer userId, @Param("postsId") Integer postsId);

    // 查询用户是否已经点赞了某个帖子
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END FROM UserBehavior ub WHERE ub.userId = :userId AND ub.postsId = :postsId AND ub.behaviorType = 4")
    Boolean isLike(@Param("userId") Integer userId, @Param("postsId") Integer postsId);

    // 查询用户是否已经浏览了某个帖子
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END FROM UserBehavior ub WHERE ub.userId = :userId AND ub.postsId = :postsId AND ub.behaviorType = 1")
    Boolean isBrowse(@Param("userId") Integer userId, @Param("postsId") Integer postsId);

    // 查询用户是否已经评论了某个帖子
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END FROM UserBehavior ub WHERE ub.userId = :userId AND ub.postsId = :postsId AND ub.behaviorType = 5")
    Boolean isComment(@Param("userId") Integer userId, @Param("postsId") Integer postsId);

    // 查询用户是否已经分享了某个帖子
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END FROM UserBehavior ub WHERE ub.userId = :userId AND ub.postsId = :postsId AND ub.behaviorType = 6")
    Boolean isShare(@Param("userId") Integer userId, @Param("postsId") Integer postsId);

    // 查询用户是否已经举报了某个帖子
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END FROM UserBehavior ub WHERE ub.userId = :userId AND ub.postsId = :postsId AND ub.behaviorType = 7")
    Boolean isReport(@Param("userId") Integer userId, @Param("postsId") Integer postsId);

    // 查询用户是否已经关注了某个帖子
    @Query("SELECT CASE WHEN COUNT(ub) > 0 THEN true ELSE false END FROM UserBehavior ub WHERE ub.userId = :userId AND ub.postsId = :postsId AND ub.behaviorType = 3")
    Boolean isFollowPost(@Param("userId") Integer userId, @Param("postsId") Integer postsId);

    // 查询用户的最近浏览记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 1 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentBrowseHistoryByUserId(@Param("userId") Integer userId, @Param("limit") Integer limit);

    // 查询用户的最近收藏记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 2 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentFavoritesByUserId(@Param("userId") Integer userId, @Param("limit") Integer limit);

    // 查询用户的最近关注记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 3 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentFollowsByUserId(@Param("userId") Integer userId, @Param("limit") Integer limit);

    // 查询用户的最近点赞记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 4 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentLikesByUserId(@Param("userId") Integer userId, @Param("limit") Integer limit);

    // 查询用户的最近评论记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 5 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentCommentsByUserId(@Param("userId") Integer userId, @Param("limit") Integer limit);

    // 查询用户的最近分享记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 6 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentSharesByUserId(@Param("userId") Integer userId, @Param("limit") Integer limit);

    // 查询用户的最近举报记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.userId = :userId AND ub.behaviorType = 7 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentReportsByUserId(@Param("userId") Integer userId, @Param("limit") Integer limit);

    // 查询帖子的最近浏览记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 1 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentBrowseHistoryByPostsId(@Param("postsId") Integer postsId, @Param("limit") Integer limit);

    // 查询帖子的最近点赞记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 4 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentLikesByPostsId(@Param("postsId") Integer postsId, @Param("limit") Integer limit);

    // 查询帖子的最近收藏记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 2 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentFavoritesByPostsId(@Param("postsId") Integer postsId, @Param("limit") Integer limit);

    // 查询帖子的最近评论记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 5 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentCommentsByPostsId(@Param("postsId") Integer postsId, @Param("limit") Integer limit);

    // 查询帖子的最近分享记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 6 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentSharesByPostsId(@Param("postsId") Integer postsId, @Param("limit") Integer limit);

    // 查询帖子的最近举报记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 7 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentReportsByPostsId(@Param("postsId") Integer postsId, @Param("limit") Integer limit);

    // 查询帖子的最近关注记录（限制数量）
    @Query("SELECT ub FROM UserBehavior ub WHERE ub.postsId = :postsId AND ub.behaviorType = 3 ORDER BY ub.behaviorTime DESC LIMIT :limit")
    List<UserBehavior> findRecentFollowsByPostsId(@Param("postsId") Integer postsId, @Param("limit") Integer limit);

    // 查询用户的行为记录数量（按类型分组）
    @Query("SELECT ub.behaviorType, COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY ub.behaviorType")
    List<Object[]> countBehaviorByType(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按类型分组）
    @Query("SELECT ub.behaviorType, COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY ub.behaviorType")
    List<Object[]> countBehaviorByTypeAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按类型分组）
    @Query("SELECT ub.behaviorType, COUNT(ub) FROM UserBehavior ub GROUP BY ub.behaviorType")
    List<Object[]> countBehaviorByTypeAll();

    // 查询用户的行为记录数量（按时间分组）
    @Query("SELECT DATE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY DATE(ub.behaviorTime) ORDER BY DATE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByDate(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按时间分组）
    @Query("SELECT DATE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY DATE(ub.behaviorTime) ORDER BY DATE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByDateAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按时间分组）
    @Query("SELECT DATE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY DATE(ub.behaviorTime) ORDER BY DATE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByDateAll();

    // 查询用户的行为记录数量（按月份分组）
    @Query("SELECT MONTH(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY MONTH(ub.behaviorTime) ORDER BY MONTH(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByMonth(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按月份分组）
    @Query("SELECT MONTH(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY MONTH(ub.behaviorTime) ORDER BY MONTH(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByMonthAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按月份分组）
    @Query("SELECT MONTH(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY MONTH(ub.behaviorTime) ORDER BY MONTH(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByMonthAll();

    // 查询用户的行为记录数量（按年份分组）
    @Query("SELECT YEAR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY YEAR(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYear(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按年份分组）
    @Query("SELECT YEAR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY YEAR(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按年份分组）
    @Query("SELECT YEAR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY YEAR(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearAll();

    // 查询用户的行为记录数量（按季度分组）
    @Query("SELECT QUARTER(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY QUARTER(ub.behaviorTime) ORDER BY QUARTER(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByQuarter(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按季度分组）
    @Query("SELECT QUARTER(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY QUARTER(ub.behaviorTime) ORDER BY QUARTER(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByQuarterAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按季度分组）
    @Query("SELECT QUARTER(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY QUARTER(ub.behaviorTime) ORDER BY QUARTER(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByQuarterAll();

    // 查询用户的行为记录数量（按周分组）
    @Query("SELECT WEEK(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY WEEK(ub.behaviorTime) ORDER BY WEEK(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByWeek(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按周分组）
    @Query("SELECT WEEK(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY WEEK(ub.behaviorTime) ORDER BY WEEK(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByWeekAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按周分组）
    @Query("SELECT WEEK(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY WEEK(ub.behaviorTime) ORDER BY WEEK(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByWeekAll();

    // 查询用户的行为记录数量（按天分组）
    @Query("SELECT DAY(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY DAY(ub.behaviorTime) ORDER BY DAY(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByDay(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按天分组）
    @Query("SELECT DAY(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY DAY(ub.behaviorTime) ORDER BY DAY(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByDayAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按天分组）
    @Query("SELECT DAY(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY DAY(ub.behaviorTime) ORDER BY DAY(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByDayAll();

    // 查询用户的行为记录数量（按小时分组）
    @Query("SELECT HOUR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY HOUR(ub.behaviorTime) ORDER BY HOUR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByHour(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按小时分组）
    @Query("SELECT HOUR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY HOUR(ub.behaviorTime) ORDER BY HOUR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByHourAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按小时分组）
    @Query("SELECT HOUR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY HOUR(ub.behaviorTime) ORDER BY HOUR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByHourAll();

    // 查询用户的行为记录数量（按分钟分组）
    @Query("SELECT MINUTE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY MINUTE(ub.behaviorTime) ORDER BY MINUTE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByMinute(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按分钟分组）
    @Query("SELECT MINUTE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY MINUTE(ub.behaviorTime) ORDER BY MINUTE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByMinuteAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按分钟分组）
    @Query("SELECT MINUTE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY MINUTE(ub.behaviorTime) ORDER BY MINUTE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByMinuteAll();

    // 查询用户的行为记录数量（按秒分组）
    @Query("SELECT SECOND(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY SECOND(ub.behaviorTime) ORDER BY SECOND(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorBySecond(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按秒分组）
    @Query("SELECT SECOND(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY SECOND(ub.behaviorTime) ORDER BY SECOND(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorBySecondAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按秒分组）
    @Query("SELECT SECOND(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY SECOND(ub.behaviorTime) ORDER BY SECOND(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorBySecondAll();

    // 查询用户的行为记录数量（按时间段分组）
    @Query("SELECT CASE WHEN HOUR(ub.behaviorTime) BETWEEN 0 AND 5 THEN '凌晨' WHEN HOUR(ub.behaviorTime) BETWEEN 6 AND 11 THEN '上午' WHEN HOUR(ub.behaviorTime) BETWEEN 12 AND 17 THEN '下午' ELSE '晚上' END, COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY CASE WHEN HOUR(ub.behaviorTime) BETWEEN 0 AND 5 THEN '凌晨' WHEN HOUR(ub.behaviorTime) BETWEEN 6 AND 11 THEN '上午' WHEN HOUR(ub.behaviorTime) BETWEEN 12 AND 17 THEN '下午' ELSE '晚上' END")
    List<Object[]> countBehaviorByTimeSlot(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按时间段分组）
    @Query("SELECT CASE WHEN HOUR(ub.behaviorTime) BETWEEN 0 AND 5 THEN '凌晨' WHEN HOUR(ub.behaviorTime) BETWEEN 6 AND 11 THEN '上午' WHEN HOUR(ub.behaviorTime) BETWEEN 12 AND 17 THEN '下午' ELSE '晚上' END, COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY CASE WHEN HOUR(ub.behaviorTime) BETWEEN 0 AND 5 THEN '凌晨' WHEN HOUR(ub.behaviorTime) BETWEEN 6 AND 11 THEN '上午' WHEN HOUR(ub.behaviorTime) BETWEEN 12 AND 17 THEN '下午' ELSE '晚上' END")
    List<Object[]> countBehaviorByTimeSlotAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按时间段分组）
    @Query("SELECT CASE WHEN HOUR(ub.behaviorTime) BETWEEN 0 AND 5 THEN '凌晨' WHEN HOUR(ub.behaviorTime) BETWEEN 6 AND 11 THEN '上午' WHEN HOUR(ub.behaviorTime) BETWEEN 12 AND 17 THEN '下午' ELSE '晚上' END, COUNT(ub) FROM UserBehavior ub GROUP BY CASE WHEN HOUR(ub.behaviorTime) BETWEEN 0 AND 5 THEN '凌晨' WHEN HOUR(ub.behaviorTime) BETWEEN 6 AND 11 THEN '上午' WHEN HOUR(ub.behaviorTime) BETWEEN 12 AND 17 THEN '下午' ELSE '晚上' END")
    List<Object[]> countBehaviorByTimeSlotAll();

    // 查询用户的行为记录数量（按星期分组）
    @Query("SELECT CASE WHEN DAYOFWEEK(ub.behaviorTime) = 1 THEN '周日' WHEN DAYOFWEEK(ub.behaviorTime) = 2 THEN '周一' WHEN DAYOFWEEK(ub.behaviorTime) = 3 THEN '周二' WHEN DAYOFWEEK(ub.behaviorTime) = 4 THEN '周三' WHEN DAYOFWEEK(ub.behaviorTime) = 5 THEN '周四' WHEN DAYOFWEEK(ub.behaviorTime) = 6 THEN '周五' ELSE '周六' END, COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY CASE WHEN DAYOFWEEK(ub.behaviorTime) = 1 THEN '周日' WHEN DAYOFWEEK(ub.behaviorTime) = 2 THEN '周一' WHEN DAYOFWEEK(ub.behaviorTime) = 3 THEN '周二' WHEN DAYOFWEEK(ub.behaviorTime) = 4 THEN '周三' WHEN DAYOFWEEK(ub.behaviorTime) = 5 THEN '周四' WHEN DAYOFWEEK(ub.behaviorTime) = 6 THEN '周五' ELSE '周六' END")
    List<Object[]> countBehaviorByWeekday(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按星期分组）
    @Query("SELECT CASE WHEN DAYOFWEEK(ub.behaviorTime) = 1 THEN '周日' WHEN DAYOFWEEK(ub.behaviorTime) = 2 THEN '周一' WHEN DAYOFWEEK(ub.behaviorTime) = 3 THEN '周二' WHEN DAYOFWEEK(ub.behaviorTime) = 4 THEN '周三' WHEN DAYOFWEEK(ub.behaviorTime) = 5 THEN '周四' WHEN DAYOFWEEK(ub.behaviorTime) = 6 THEN '周五' ELSE '周六' END, COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY CASE WHEN DAYOFWEEK(ub.behaviorTime) = 1 THEN '周日' WHEN DAYOFWEEK(ub.behaviorTime) = 2 THEN '周一' WHEN DAYOFWEEK(ub.behaviorTime) = 3 THEN '周二' WHEN DAYOFWEEK(ub.behaviorTime) = 4 THEN '周三' WHEN DAYOFWEEK(ub.behaviorTime) = 5 THEN '周四' WHEN DAYOFWEEK(ub.behaviorTime) = 6 THEN '周五' ELSE '周六' END")
    List<Object[]> countBehaviorByWeekdayAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按星期分组）
    @Query("SELECT CASE WHEN DAYOFWEEK(ub.behaviorTime) = 1 THEN '周日' WHEN DAYOFWEEK(ub.behaviorTime) = 2 THEN '周一' WHEN DAYOFWEEK(ub.behaviorTime) = 3 THEN '周二' WHEN DAYOFWEEK(ub.behaviorTime) = 4 THEN '周三' WHEN DAYOFWEEK(ub.behaviorTime) = 5 THEN '周四' WHEN DAYOFWEEK(ub.behaviorTime) = 6 THEN '周五' ELSE '周六' END, COUNT(ub) FROM UserBehavior ub GROUP BY CASE WHEN DAYOFWEEK(ub.behaviorTime) = 1 THEN '周日' WHEN DAYOFWEEK(ub.behaviorTime) = 2 THEN '周一' WHEN DAYOFWEEK(ub.behaviorTime) = 3 THEN '周二' WHEN DAYOFWEEK(ub.behaviorTime) = 4 THEN '周三' WHEN DAYOFWEEK(ub.behaviorTime) = 5 THEN '周四' WHEN DAYOFWEEK(ub.behaviorTime) = 6 THEN '周五' ELSE '周六' END")
    List<Object[]> countBehaviorByWeekdayAll();

    // 查询用户的行为记录数量（按月份分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonth(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按月份分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按月份分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthAll();

    // 查询用户的行为记录数量（按季度分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), QUARTER(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY YEAR(ub.behaviorTime), QUARTER(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, QUARTER(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearQuarter(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按季度分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), QUARTER(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY YEAR(ub.behaviorTime), QUARTER(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, QUARTER(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearQuarterAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按季度分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), QUARTER(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY YEAR(ub.behaviorTime), QUARTER(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, QUARTER(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearQuarterAll();

    // 查询用户的行为记录数量（按周分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), WEEK(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY YEAR(ub.behaviorTime), WEEK(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, WEEK(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearWeek(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按周分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), WEEK(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY YEAR(ub.behaviorTime), WEEK(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, WEEK(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearWeekAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按周分组，带年份）
    @Query("SELECT YEAR(ub.behaviorTime), WEEK(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY YEAR(ub.behaviorTime), WEEK(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, WEEK(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearWeekAll();

    // 查询用户的行为记录数量（按天分组，带年份和月份）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDay(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按天分组，带年份和月份）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按天分组，带年份和月份）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayAll();

    // 查询用户的行为记录数量（按小时分组，带年份、月份和天）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHour(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按小时分组，带年份、月份和天）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHourAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按小时分组，带年份、月份和天）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHourAll();

    // 查询用户的行为记录数量（按分钟分组，带年份、月份、天和小时）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC, MINUTE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHourMinute(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按分钟分组，带年份、月份、天和小时）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC, MINUTE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHourMinuteAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按分钟分组，带年份、月份、天和小时）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC, MINUTE(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHourMinuteAll();

    // 查询用户的行为记录数量（按秒分组，带年份、月份、天、小时和分钟）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), SECOND(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.userId = :userId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), SECOND(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC, MINUTE(ub.behaviorTime) DESC, SECOND(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHourMinuteSecond(@Param("userId") Integer userId);

    // 查询帖子的行为记录数量（按秒分组，带年份、月份、天、小时和分钟）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), SECOND(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub WHERE ub.postsId = :postsId GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), SECOND(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC, MINUTE(ub.behaviorTime) DESC, SECOND(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHourMinuteSecondAndPostsId(@Param("postsId") Integer postsId);

    // 查询所有用户的行为记录数量（按秒分组，带年份、月份、天、小时和分钟）
    @Query("SELECT YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), SECOND(ub.behaviorTime), COUNT(ub) FROM UserBehavior ub GROUP BY YEAR(ub.behaviorTime), MONTH(ub.behaviorTime), DAY(ub.behaviorTime), HOUR(ub.behaviorTime), MINUTE(ub.behaviorTime), SECOND(ub.behaviorTime) ORDER BY YEAR(ub.behaviorTime) DESC, MONTH(ub.behaviorTime) DESC, DAY(ub.behaviorTime) DESC, HOUR(ub.behaviorTime) DESC, MINUTE(ub.behaviorTime) DESC, SECOND(ub.behaviorTime) DESC")
    List<Object[]> countBehaviorByYearMonthDayHourMinuteSecondAll();
}
