package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public final class CnpjRules {

    private CnpjRules() {}

    public static Regra<String> validCnpj() {
        return cnpj -> {
            if (cnpj == null || cnpj.isBlank())
                throw new ValidacaoException("cnpj não informado");

            String digits = cnpj.replaceAll("\\D", "");

            if (digits.length() != 14)
                throw new ValidacaoException("cnpj deve ter 14 dígitos");

            if (digits.chars().distinct().count() == 1)
                throw new ValidacaoException("cnpj não pode ter dígitos repetidos");

            if (!isValidDigit(digits))
                throw new ValidacaoException("cnpj inválido");
        };
    }

    private static boolean isValidDigit(String cnpj) {
        int dv1 = calcDigit(cnpj.substring(0, 12), new int[]{5,4,3,2,9,8,7,6,5,4,3,2});
        int dv2 = calcDigit(cnpj.substring(0, 13), new int[]{6,5,4,3,2,9,8,7,6,5,4,3,2});
        return dv1 == charToInt(cnpj.charAt(12)) && dv2 == charToInt(cnpj.charAt(13));
    }

    private static int calcDigit(String num, int[] weight) {
        int sum = 0;
        for (int i = 0; i < num.length(); i++) sum += charToInt(num.charAt(i)) * weight[i];
        int mod = sum % 11;
        return (mod < 2) ? 0 : 11 - mod;
    }

    private static int charToInt(char c) { return c - '0'; }
}
