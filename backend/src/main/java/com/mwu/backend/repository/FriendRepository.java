package com.mwu.backend.repository;

import com.mwu.backend.model.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface FriendRepository extends JpaRepository<Friend, Long> {
    @Query("SELECT CASE WHEN COUNT(f) > 0 THEN true ELSE false END FROM Friend f WHERE f.userId1 = ?1 AND f.userId2 = ?2")
    boolean existsFriendByUserId1AndUserId2(Long userId1, Long userId2);
}
