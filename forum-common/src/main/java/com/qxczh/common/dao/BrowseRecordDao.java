package com.qxczh.common.dao;

import com.qxczh.common.entity.BrowseRecord;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BrowseRecordDao extends JpaRepository<BrowseRecord, Integer>, JpaSpecificationExecutor<BrowseRecord> {

    // 根据用户查询浏览记录
    List<BrowseRecord> findByUserOrderByBrowseTimeDesc(User user);

    // 根据用户和帖子查询浏览记录
    BrowseRecord findByUserAndPosts(User user, Posts posts);

    // 查询用户最近浏览的帖子
    @Query("select b.posts from BrowseRecord b where b.user = ?1 order by b.browseTime desc limit ?2")
    List<Posts> findRecentBrowsePostsByUser(User user, int limit);
}
