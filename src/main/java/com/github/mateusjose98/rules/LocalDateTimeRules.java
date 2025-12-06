package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.time.LocalDateTime;

public final class LocalDateTimeRules {

    private LocalDateTimeRules() {}

    public static Regra<LocalDateTime> notPast() {
        return d -> {
            if (d != null && d.isBefore(LocalDateTime.now()))
                throw new ValidacaoException("data/hora não pode estar no passado");
        };
    }

    public static Regra<LocalDateTime> notFuture() {
        return d -> {
            if (d != null && d.isAfter(LocalDateTime.now()))
                throw new ValidacaoException("data/hora não pode estar no futuro");
        };
    }

    public static Regra<LocalDateTime> between(LocalDateTime min, LocalDateTime max) {
        return d -> {
            if (d != null && (d.isBefore(min) || d.isAfter(max)))
                throw new ValidacaoException("data deve estar entre " + min + " e " + max);
        };
    }
}
