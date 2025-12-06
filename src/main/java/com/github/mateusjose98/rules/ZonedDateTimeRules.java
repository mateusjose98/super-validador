package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.time.ZonedDateTime;

public final class ZonedDateTimeRules {

    private ZonedDateTimeRules() {}

    public static Regra<ZonedDateTime> after(ZonedDateTime min) {
        return z -> {
            if (z != null && !z.isAfter(min))
                throw new ValidacaoException("data/hora deve ser após " + min);
        };
    }

    public static Regra<ZonedDateTime> before(ZonedDateTime max) {
        return z -> {
            if (z != null && !z.isBefore(max))
                throw new ValidacaoException("data/hora deve ser antes de " + max);
        };
    }

    public static Regra<ZonedDateTime> between(ZonedDateTime min, ZonedDateTime max) {
        return z -> {
            if (z != null && (z.isBefore(min) || z.isAfter(max)))
                throw new ValidacaoException("deve estar entre " + min + " e " + max);
        };
    }
}
