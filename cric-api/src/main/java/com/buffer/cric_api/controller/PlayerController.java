package com.buffer.cric_api.controller;
import com.buffer.cric_api.model.PlayerRequest;
import com.buffer.cric_api.model.PlayerResponse;
import com.buffer.cric_api.service.PlayerService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/player")
@Log4j2
public class PlayerController {
    @Autowired
    private PlayerService service;

    @PostMapping
    public ResponseEntity<PlayerResponse> addPlayer(
            @Valid @RequestBody PlayerRequest request
            ){
        log.info("Inside player controller...");
        PlayerResponse response=service.addPlayer(request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/csrf")
    public CsrfToken getToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @GetMapping
    public ResponseEntity<List<PlayerResponse>> getAllPLayers(){
        List<PlayerResponse> responses=service.getAllPlayers();
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlayerResponse> getPlayerDetails(@PathVariable("id") Integer playerId){
        PlayerResponse response=service.getPlayerDetails(playerId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlayerById(@PathVariable("id") Integer playerId){
        String message=service.deletePlayerById(playerId);
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<PlayerResponse>> searchPlayers(
            @RequestParam("role") String role
    ){
        List<PlayerResponse> responses=service.searchPlayers(role);

        return new ResponseEntity<>(responses, HttpStatus.OK);
    }
}
