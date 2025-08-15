package com.buffer.cric_api.service.impl;

import com.buffer.cric_api.entity.PlayerEntity;
import com.buffer.cric_api.entity.PlayerMongoEntity;
import com.buffer.cric_api.exception.GeneralException;
import com.buffer.cric_api.model.PlayerRequest;
import com.buffer.cric_api.model.PlayerResponse;
import com.buffer.cric_api.repository.PlayerMongoRepository;
import com.buffer.cric_api.repository.PlayerRepository;
import com.buffer.cric_api.service.PlayerService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
@Profile("mongo")
public class PlayerMongoServiceImpl implements PlayerService {
    @Autowired
    private PlayerMongoRepository repository;

    @Override
    public PlayerResponse addPlayer(PlayerRequest request) {
        log.info("Inside add service layer...");

        PlayerMongoEntity player=new PlayerMongoEntity();
        Long unixTime = Instant.now().getEpochSecond();
        player.setPlayerId(unixTime);
        BeanUtils.copyProperties(request, player);
        repository.save(player);

        PlayerResponse response=new PlayerResponse();
        BeanUtils.copyProperties(player, response);
        return response;
    }

    @Override
    public String deletePlayerById(Integer playerId) {
        repository.deleteById(playerId);
        return "Player with id "+playerId+" deleted successfully!";
    }

    @Override
    public List<PlayerResponse> searchPlayers(String role) {
        log.info("Inside search player method...");
        List<PlayerMongoEntity> playerEntities=repository.findAllByRole(role);
        List<PlayerResponse> responses=playerEntities.stream()
                .map(player->{
                    PlayerResponse response=PlayerResponse.builder()
                            .playerId(player.getPlayerId())
                            .playerName(player.getPlayerName())
                            .role(player.getRole())
                    .build();
                    return response;
                }).collect(Collectors.toList());
        return responses;
    }

    @Override
    public PlayerResponse getPlayerDetails(Integer playerId) {
        PlayerMongoEntity playerEntity=repository
                .findById(playerId)
                .orElseThrow(()->new GeneralException("Player Not found", "PLAYER_NOT_FOUND"));

        PlayerResponse response=new PlayerResponse();
        BeanUtils.copyProperties(playerEntity, response);

        return response;
    }

    @Override
    public List<PlayerResponse> getAllPlayers() {
        List<PlayerMongoEntity> playerEntities=repository.findAll();
        List<PlayerResponse> playerResponses=playerEntities.stream().map(playerEntity -> {
            PlayerResponse playerResponse=new PlayerResponse();
            BeanUtils.copyProperties(playerEntity, playerResponse);
            return playerResponse;
        }).collect(Collectors.toList());
        return playerResponses;
    }
}
