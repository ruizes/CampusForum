package com.qxczh.common.dao;

import com.qxczh.common.entity.Collect;
import com.qxczh.common.entity.Posts;
import com.qxczh.common.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CollectDao extends JpaRepository<Collect, Integer>, JpaSpecificationExecutor<Collect> {

    // 根据用户查询收藏记录
    List<Collect> findByUserOrderByInitTimeDesc(User user);

    // 根据用户查询收藏记录（分页）
    List<Collect> findByUserOrderByInitTimeDesc(User user, org.springframework.data.domain.Pageable pageable);

    // 根据用户和帖子查询收藏记录
    Collect findByUserAndPosts(User user, Posts posts);

    // 查询用户收藏的帖子
    @Query("select c.posts from Collect c where c.user = ?1 order by c.initTime desc")
    List<Posts> findCollectedPostsByUser(User user);

    // 查询用户收藏的帖子（分页）
    @Query("select c.posts from Collect c where c.user = ?1 order by c.initTime desc")
    List<Posts> findCollectedPostsByUser(User user, org.springframework.data.domain.Pageable pageable);
}
