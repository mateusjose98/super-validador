package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public final class CepRules {

    private CepRules() {}

    /**
     * ✓ Aceita ambos:
     *   "30123456"   → sem máscara
     *   "30123-456"  → com máscara
     *
     * ✓ Converte para numérico antes de validar
     * ✓ Exige exatamente 8 dígitos finais
     */
    public static Regra<String> cepBR() {
        return value -> {
            if (value == null) return;

            // remove não numéricos
            String digits = value.replaceAll("\\D", "");

            if (digits.length() != 8)
                throw new ValidacaoException("cep inválido (esperado 8 dígitos)");

            // opcionalmente poderíamos validar ranges reais de CEP (MG, SP, CO, NE...)
        };
    }
}
