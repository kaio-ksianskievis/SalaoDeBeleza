package com.ksianskievis.kaio.SalaoDeBeleza.config;

import com.ksianskievis.kaio.SalaoDeBeleza.repository.RepositoryUser;
import com.ksianskievis.kaio.SalaoDeBeleza.service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class SecurityFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    private final RepositoryUser repositoryUser;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String token = recoverToken(request);
        if(token != null){
            String email = jwtService.validateToken(token);
            if(email != null && !email.isBlank()){
                UserDetails user = repositoryUser.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado!"));
                var auth = new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
        filterChain.doFilter(request,response);
    }

    public String recoverToken(HttpServletRequest request){
        var token = request.getHeader("Authorization");
        if(token == null){
            return null;
        }
        token = token.replace("Bearer ","");
        return  token;
    }
}

