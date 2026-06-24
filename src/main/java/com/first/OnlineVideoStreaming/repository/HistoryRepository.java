package com.first.OnlineVideoStreaming.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.first.OnlineVideoStreaming.Entity.HistoryEntity;

public interface HistoryRepository extends JpaRepository<HistoryEntity, Integer> {
    List<HistoryEntity> findByUser_UserId(int userId);

}
