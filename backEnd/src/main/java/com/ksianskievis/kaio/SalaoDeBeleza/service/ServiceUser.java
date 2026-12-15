package com.ksianskievis.kaio.SalaoDeBeleza.service;

import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoLogin;
import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoRegister;
import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoResponseUser;
import com.ksianskievis.kaio.SalaoDeBeleza.dto.DtoToken;
import com.ksianskievis.kaio.SalaoDeBeleza.exception.RegraDeNegocioException;
import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelUser;
import com.ksianskievis.kaio.SalaoDeBeleza.repository.RepositoryUser;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ServiceUser {

    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final RepositoryUser repositoryUser;
    private final JwtService jwtService;

    public DtoResponseUser fazerRegister(DtoRegister dtoRegister) {
        boolean existe = repositoryUser.existsByEmail(dtoRegister.email());
        if (!existe) {
            ModelUser user = dtoRegister.transformToModelUser();
            String novaSenha = passwordEncoder.encode(user.getSenha());
            user.setSenha(novaSenha);
            repositoryUser.save(user);
            return new DtoResponseUser(user);
        }else{
            throw  new RegraDeNegocioException("Já existe uma conta com esse E-mail!");
        }
    }

    public DtoToken fazerLogin(DtoLogin dtoLogin) {
        var authUser = new UsernamePasswordAuthenticationToken(dtoLogin.email(),dtoLogin.senha());
        var auth = authenticationManager.authenticate(authUser);
        String token = jwtService.generateToken((ModelUser) auth.getPrincipal());

        DtoToken response = new DtoToken(token,7200, LocalDateTime.now());

        return response;
    }
}
