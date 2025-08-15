package com.buffer.cric_api.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
@Table(name="PLAYER")
public class PlayerEntity {
    @Column(name="player_id")
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long playerId;

    @Column(name="player_name")
    private String playerName;

    @Column(name="role")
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
