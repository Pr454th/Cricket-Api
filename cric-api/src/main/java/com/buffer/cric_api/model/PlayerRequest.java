package com.buffer.cric_api.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;


@Data
public class PlayerRequest {
    @NotNull
    @NotEmpty
    private String playerName;

    @NotNull
    @NotEmpty
    private String role;

    @Override
    public String toString() {
        return "PlayerRequest{" +
                "playerName='" + playerName + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
