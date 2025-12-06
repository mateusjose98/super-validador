package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.time.Instant;

public final class InstantRules {

    private InstantRules() {}

    public static Regra<Instant> notPast() {
        return t -> {
            if (t != null && t.isBefore(Instant.now()))
                throw new ValidacaoException("instante no passado");
        };
    }

    public static Regra<Instant> notFuture() {
        return t -> {
            if (t != null && t.isAfter(Instant.now()))
                throw new ValidacaoException("instante no futuro");
        };
    }

    public static Regra<Instant> between(Instant min, Instant max) {
        return t -> {
            if (t != null && (t.isBefore(min) || t.isAfter(max)))
                throw new ValidacaoException("instante deve estar entre " + min + " e " + max);
        };
    }
}
