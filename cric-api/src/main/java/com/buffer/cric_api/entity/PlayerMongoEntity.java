package com.buffer.cric_api.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "player")
public class PlayerMongoEntity {
    @Id
    private Long playerId;

    private String playerName;

    private String role;

    @Override
    public String toString() {
        return "PlayerEntity{" +
                "playerId=" + playerId +
                ", role='" + role + '\'' +
                ", playerName='" + playerName + '\'' +
                '}';
    }
}
