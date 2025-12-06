package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public class NumberRules {

    private NumberRules() {}

    public static Regra<Integer> min(int min) {
        return n -> {
            if (n != null && n < min)
                throw new ValidacaoException("valor mínimo permitido: " + min);
        };
    }

    public static Regra<Integer> max(int max) {
        return n -> {
            if (n != null && n > max)
                throw new ValidacaoException("valor máximo permitido: " + max);
        };
    }

    public static Regra<Integer> positive() {
        return n -> {
            if (n != null && n <= 0)
                throw new ValidacaoException("deve ser > 0");
        };
    }

    public static Regra<Integer> negative() {
        return n -> {
            if (n != null && n >= 0)
                throw new ValidacaoException("deve ser < 0");
        };
    }

    public static Regra<Integer> notZero() {
        return n -> {
            if (n != null && n == 0)
                throw new ValidacaoException("não pode ser zero");
        };
    }

    /** Long */
    public static Regra<Long> minLong(long min) {
        return n -> {
            if (n != null && n < min)
                throw new ValidacaoException("valor mínimo permitido: " + min);
        };
    }

    public static Regra<Long> maxLong(long max) {
        return n -> {
            if (n != null && n > max)
                throw new ValidacaoException("valor máximo permitido: " + max);
        };
    }

    public static Regra<Long> positiveLong() {
        return n -> {
            if (n != null && n <= 0)
                throw new ValidacaoException("deve ser > 0");
        };
    }

    public static Regra<Long> notZeroLong() {
        return n -> {
            if (n != null && n == 0)
                throw new ValidacaoException("não pode ser zero");
        };
    }
}
