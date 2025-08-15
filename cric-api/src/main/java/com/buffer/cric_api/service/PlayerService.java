package com.buffer.cric_api.service;

import com.buffer.cric_api.model.PlayerRequest;
import com.buffer.cric_api.model.PlayerResponse;

import java.util.List;

public interface PlayerService {
    PlayerResponse addPlayer(PlayerRequest request);

    List<PlayerResponse> getAllPlayers();

    PlayerResponse getPlayerDetails(Integer playerId);

    String deletePlayerById(Integer playerId);

    List<PlayerResponse> searchPlayers(String role);
}
