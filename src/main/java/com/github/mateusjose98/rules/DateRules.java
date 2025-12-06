package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.util.Date;

public final class DateRules {

    private DateRules() {}

    public static Regra<Date> notPast() {
        return d -> {
            if (d != null && d.before(new Date()))
                throw new ValidacaoException("data não pode estar no passado");
        };
    }

    public static Regra<Date> notFuture() {
        return d -> {
            if (d != null && d.after(new Date()))
                throw new ValidacaoException("data não pode estar no futuro");
        };
    }

    public static Regra<Date> between(Date min, Date max) {
        return d -> {
            if (d != null && (d.before(min) || d.after(max)))
                throw new ValidacaoException("data deve estar entre " + min + " e " + max);
        };
    }
}
