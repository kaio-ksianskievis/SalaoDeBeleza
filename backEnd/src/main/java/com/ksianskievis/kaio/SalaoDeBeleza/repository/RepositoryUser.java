package com.ksianskievis.kaio.SalaoDeBeleza.repository;

import com.ksianskievis.kaio.SalaoDeBeleza.model.ModelUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RepositoryUser extends JpaRepository<ModelUser, Long> {

    Optional<ModelUser> findByEmail(String email);

    boolean existsByEmail(String email);
}
