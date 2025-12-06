package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.time.LocalDate;

public final class LocalDateRules {

    private LocalDateRules() {}

    public static Regra<LocalDate> notPast() {
        return d -> {
            if (d != null && d.isBefore(LocalDate.now()))
                throw new ValidacaoException("data não pode estar no passado");
        };
    }

    public static Regra<LocalDate> notFuture() {
        return d -> {
            if (d != null && d.isAfter(LocalDate.now()))
                throw new ValidacaoException("data não pode estar no futuro");
        };
    }

    public static Regra<LocalDate> after(LocalDate min) {
        return d -> {
            if (d != null && !d.isAfter(min))
                throw new ValidacaoException("data deve ser após " + min);
        };
    }

    public static Regra<LocalDate> before(LocalDate max) {
        return d -> {
            if (d != null && !d.isBefore(max))
                throw new ValidacaoException("data deve ser antes de " + max);
        };
    }

    public static Regra<LocalDate> between(LocalDate min, LocalDate max) {
        return d -> {
            if (d != null && (d.isBefore(min) || d.isAfter(max)))
                throw new ValidacaoException("data deve estar entre " + min + " e " + max);
        };
    }
}
