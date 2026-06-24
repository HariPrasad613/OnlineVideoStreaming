package com.first.OnlineVideoStreaming.repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//import java.util.List;
import com.first.OnlineVideoStreaming.Entity.UserEntity;
@Repository
public interface UserRepository extends JpaRepository<UserEntity, Integer>{
	
    Page<UserEntity> findAll(Pageable pageable);

    Optional<UserEntity> findByUsername(String username); // Add this line
    List<UserEntity> findByUsernameStartingWith(String prefix);
    List<UserEntity> findByUsernameEndingWith(String suffix);
    List<UserEntity> findByUsernameContaining(String substring);
    List<UserEntity> findByUsernameNotContaining(String substring);
}
