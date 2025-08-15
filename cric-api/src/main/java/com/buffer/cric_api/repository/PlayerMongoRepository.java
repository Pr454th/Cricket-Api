package com.buffer.cric_api.repository;

import com.buffer.cric_api.entity.PlayerEntity;
import com.buffer.cric_api.entity.PlayerMongoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerMongoRepository extends MongoRepository<PlayerMongoEntity, Integer> {
    List<PlayerMongoEntity> findAllByRole(String role);
}
