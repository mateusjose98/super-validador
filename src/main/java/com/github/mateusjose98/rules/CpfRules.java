package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public final class CpfRules {

    private CpfRules() {}

    public static Regra<String> validCpf() {
        return cpf -> {
            if (cpf == null || cpf.isBlank())
                throw new ValidacaoException("cpf não informado");

            String digits = cpf.replaceAll("\\D", "");

            if (digits.length() != 11)
                throw new ValidacaoException("cpf deve ter 11 dígitos");

            if (digits.chars().distinct().count() == 1)
                throw new ValidacaoException("cpf não pode ter dígitos repetidos");

            if (!isValidDigit(digits))
                throw new ValidacaoException("cpf inválido");
        };
    }

    private static boolean isValidDigit(String cpf) {
        int dv1 = calcDigit(cpf.substring(0, 9), 10);
        int dv2 = calcDigit(cpf.substring(0, 10), 11);
        return dv1 == charToInt(cpf.charAt(9)) && dv2 == charToInt(cpf.charAt(10));
    }

    private static int calcDigit(String str, int weight) {
        int sum = 0;
        for (char c : str.toCharArray()) sum += charToInt(c) * (weight--);
        int mod = sum % 11;
        return (mod < 2) ? 0 : 11 - mod;
    }

    private static int charToInt(char c) { return c - '0'; }
}
