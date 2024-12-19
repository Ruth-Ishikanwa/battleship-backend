package be.kdg.battleship.adapters.in.web;


import be.kdg.battleship.adapters.in.web.dtos.GameDto;
import be.kdg.battleship.domain.Game;
import be.kdg.battleship.ports.in.SeeAvailableGamesCommand;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping()

    public String sayHello() {
        return "Hello!";
    };
}