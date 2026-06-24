package com.first.OnlineVideoStreaming.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.first.OnlineVideoStreaming.Entity.VideoEntity;

@Repository
public interface VideoRepository extends JpaRepository<VideoEntity,Integer>{

}
