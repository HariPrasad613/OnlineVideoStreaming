package com.first.OnlineVideoStreaming.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.first.OnlineVideoStreaming.Entity.CommentEntity;
import java.util.List;
@Repository
public interface CommentRepository extends JpaRepository<CommentEntity, Integer> {

}
