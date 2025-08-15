package com.buffer.cric_api.model;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlayerResponse {
    private Long playerId;
    private String playerName;
    private String role;

    @Override
    public String toString() {
        return "PlayerResponse{" +
                "playerId=" + playerId +
                ", playerName='" + playerName + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
