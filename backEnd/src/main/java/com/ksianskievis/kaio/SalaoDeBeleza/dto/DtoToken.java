package com.ksianskievis.kaio.SalaoDeBeleza.dto;

import java.time.LocalDateTime;

public record DtoToken(
        String token,
        int expiration,
        LocalDateTime expirationDate
) {
}
