package com.ksianskievis.kaio.SalaoDeBeleza.controller;

import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoLogin;
import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoRegister;
import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoResponseUser;
import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoToken;
import com.ksianskievis.kaio.SalaoDeBeleza.service.ServiceUser;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class ControllerUser {

    private final ServiceUser serviceUser;

    @PostMapping("/login")
    public ResponseEntity<DtoToken> login(@RequestBody @Valid DtoLogin dtoLogin) {
        return ResponseEntity.ok(serviceUser.fazerLogin(dtoLogin));
    }
    @PostMapping("/register")
    public ResponseEntity<DtoResponseUser> login(@RequestBody @Valid DtoRegister dtoRegister) {
        return ResponseEntity.ok(serviceUser.fazerRegister(dtoRegister));
    }

    @GetMapping("/oi")
    public ResponseEntity<String> kkk(){
        return ResponseEntity.ok("passou");
    }
}
