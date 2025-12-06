package com.company.storeapi.util.validation.core;

import java.util.ArrayList;
import java.util.List;

public final class Validator<T> {

    private final List<Regra<T>> regras = new ArrayList<>();

    public static <T> Validator<T> criar() {
        return new Validator<>();
    }

    public Validator<T> addRegra(Regra<T> regra) {
        if (regra != null) {
            regras.add(regra);
        }
        return this;
    }

    public void validateOrThrow(T valor) {
        for (Regra<T> regra : regras) {
            regra.executar(valor);
        }
    }

    public ResultadoValidacao validar(T valor) {
        ResultadoValidacao result = new ResultadoValidacao();
        for (Regra<T> rule : regras) {
            try {
                rule.executar(valor);
            } catch (ValidacaoException e) {
                result.addErro(e.getMessage());
            }
        }
        return result;
    }
}
