package com.buffer.cric_api.repository;

import com.buffer.cric_api.entity.PlayerEntity;
import com.buffer.cric_api.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUsername(String username);
}
