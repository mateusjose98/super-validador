package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public final class TelefoneRules {

    private TelefoneRules() {}

    /**
     * ✓ Aceita fixo e celular
     * ✓ DDD obrigatório
     * ✓ Aceita mascarado e sem máscara
     * ✓ DDI opcional (+55)
     */
    public static Regra<String> telefoneBR() {
        return value -> {

            if (value == null) return;

            // remove caracteres não numéricos
            String digits = value.replaceAll("\\D", "");

            // Se vier com DDI → remove +55
            if (digits.startsWith("55"))
                digits = digits.substring(2);

            // Agora deve ter: DDD(2) + número(8 ou 9)
            if (digits.length() != 10 && digits.length() != 11) // fixo 10 / celular 11
                throw new ValidacaoException("telefone inválido: DDD + 8 ou 9 dígitos");

            String ddd = digits.substring(0, 2);
            String numero = digits.substring(2);

            // DDD não pode iniciar com 0 e só faixa válida
            int dddInt = Integer.parseInt(ddd);
            if (dddInt < 11 || dddInt > 99)
                throw new ValidacaoException("DDD inválido");

            // Se 11 dígitos → celular → deve começar com 9
            if (numero.length() == 9 && !numero.startsWith("9"))
                throw new ValidacaoException("celular deve começar com 9");

            // Se 8 dígitos → fixo → deve começar 2 a 5
            if (numero.length() == 8 && !numero.matches("[2-5].*"))
                throw new ValidacaoException("fixo deve iniciar com 2,3,4 ou 5");
        };
    }
}