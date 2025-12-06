package com.github.mateusjose98.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ResultadoValidacao {

    private final List<String> erros = new ArrayList<>();

    public void addErro(String message) {
        if (message != null && !message.isBlank()) {
            erros.add(message);
        }
    }

    public boolean ehValido() {
        return erros.isEmpty();
    }

    public List<String> getErros() {
        return Collections.unmodifiableList(erros);
    }

    public void lancaExceptionQuandoInvalido(String field) {
        if (!ehValido()) {
            String prefix = (field == null || field.isBlank()) ? "" : field + ": ";
            throw new ValidacaoException(prefix + String.join(", ", erros));
        }
    }

    public ResultadoValidacao merge(ResultadoValidacao outroResultado) {
        if (outroResultado != null) {
            this.erros.addAll(outroResultado.getErros());
        }
        return this;
    }
}
