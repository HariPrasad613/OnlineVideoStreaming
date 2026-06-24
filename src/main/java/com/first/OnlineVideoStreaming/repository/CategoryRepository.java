package com.first.OnlineVideoStreaming.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.first.OnlineVideoStreaming.Entity.CategoryEntity;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Integer> {

	CategoryEntity findByName(String name);

//	CategoryEntity findByName(String name);

}