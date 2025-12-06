package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public final class StringRules {

    private StringRules() {

    }

    /** valor != null && !vazio */
    public static Regra<String> notEmpty() {
        return v -> {
            if (v == null || v.isBlank()) {
                throw new ValidacaoException("valor vazio ou não informado");
            }
        };
    }

    /** null = OK → se quiser obrigatório deve usar notEmpty() junto */
    public static Regra<String> minLen(int min) {
        return v -> {
            if (v != null && v.length() < min) {
                throw new ValidacaoException("tamanho mínimo permitido: " + min);
            }
        };
    }

    public static Regra<String> maxLen(int max) {
        return v -> {
            if (v != null && v.length() > max) {
                throw new ValidacaoException("tamanho máximo permitido: " + max);
            }
        };
    }

    public static Regra<String> exactLen(int size) {
        return v -> {
            if (v != null && v.length() != size) {
                throw new ValidacaoException("tamanho obrigatório: " + size);
            }
        };
    }

    public static Regra<String> matches(String regex) {
        return v -> {
            if (v != null && !v.matches(regex)) {
                throw new ValidacaoException("formato inválido");
            }
        };
    }

    public static Regra<String> onlyLetters() {
        return matches("^[a-zA-ZÀ-ÿ\\s]+$");
    }

    public static Regra<String> onlyNumbers() {
        return matches("^[0-9]+$");
    }
}
