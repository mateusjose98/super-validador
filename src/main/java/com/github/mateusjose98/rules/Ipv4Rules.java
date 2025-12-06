package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public final class Ipv4Rules {

    private Ipv4Rules() {}

    /**
     * IPv4 padrão
     * Ex: "192.168.0.10", "8.8.8.8", "127.0.0.1"
     *
     * localhost é permitido apenas se allowLocalhost = true
     */
    public static Regra<String> ipv4(boolean allowLocalhost) {
        return ip -> {
            if (ip == null) return;

            if (allowLocalhost && ip.equalsIgnoreCase("localhost"))
                return;

            String[] partes = ip.split("\\.");
            if (partes.length != 4)
                throw new ValidacaoException("IPv4 inválido — deve possuir 4 blocos");

            for (String bloco : partes) {
                if (bloco.isEmpty() || bloco.length() > 3)
                    throw new ValidacaoException("bloco IPv4 inválido: '" + bloco + "'");

                // evita NumberFormatException em blocos como ".."
                if (!bloco.chars().allMatch(Character::isDigit))
                    throw new ValidacaoException("IPv4 contém caracteres não numéricos");

                int valor = Integer.parseInt(bloco);
                if (valor < 0 || valor > 255)
                    throw new ValidacaoException("IPv4 inválido — bloco fora do range [0-255]");
            }
        };
    }

    /** versão simplificada (sem localhost) */
    public static Regra<String> ipv4() {
        return ipv4(false);
    }
}
