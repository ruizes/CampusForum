package com.qxczh.common.dao;

import com.qxczh.common.entity.Browse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BrowseDao extends JpaRepository<Browse, Integer> {
    List<Browse> findByUser(com.qxczh.common.entity.User user);
}
