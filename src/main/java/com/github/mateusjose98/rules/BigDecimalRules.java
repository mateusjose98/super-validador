package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.math.BigDecimal;

public class BigDecimalRules {

    private BigDecimalRules() {}

    public static Regra<BigDecimal> positive() {
        return n -> {
            if (n != null && n.compareTo(BigDecimal.ZERO) <= 0)
                throw new ValidacaoException("valor deve ser maior que zero");
        };
    }

    public static Regra<BigDecimal> notZero() {
        return n -> {
            if (n != null && n.compareTo(BigDecimal.ZERO) == 0)
                throw new ValidacaoException("valor não pode ser zero");
        };
    }

    public static Regra<BigDecimal> min(BigDecimal min) {
        return n -> {
            if (n != null && n.compareTo(min) < 0)
                throw new ValidacaoException("valor mínimo permitido: " + min);
        };
    }

    public static Regra<BigDecimal> max(BigDecimal max) {
        return n -> {
            if (n != null && n.compareTo(max) > 0)
                throw new ValidacaoException("valor máximo permitido: " + max);
        };
    }

    public static Regra<BigDecimal> scale(int casas) {
        return n -> {
            if (n != null && n.scale() > casas)
                throw new ValidacaoException("máximo de " + casas + " casas decimais");
        };
    }

    public static Regra<BigDecimal> between(BigDecimal min, BigDecimal max) {
        return n -> {
            if (n != null && (n.compareTo(min) < 0 || n.compareTo(max) > 0))
                throw new ValidacaoException("valor deve estar entre " + min + " e " + max);
        };
    }

    public static Regra<BigDecimal> positiveOrZero() {
        return n -> {
            if (n != null && n.compareTo(BigDecimal.ZERO) < 0)
                throw new ValidacaoException("valor deve ser >= 0");
        };
    }
}
