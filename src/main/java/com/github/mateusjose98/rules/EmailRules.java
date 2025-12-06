package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public final class EmailRules {

    private EmailRules() {}

    public static Regra<String> validEmail() {
        return email -> {
            if (email == null || email.isBlank())
                throw new ValidacaoException("email não informado");

            if (!email.contains("@") || !email.contains("."))
                throw new ValidacaoException("email inválido");

            if (email.startsWith("@") || email.endsWith("@"))
                throw new ValidacaoException("email inválido");

            if (email.endsWith("."))
                throw new ValidacaoException("email inválido");
        };
    }
}
