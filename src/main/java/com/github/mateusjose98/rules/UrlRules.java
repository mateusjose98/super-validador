package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.net.URI;
import java.net.URISyntaxException;

public final class UrlRules {

    private UrlRules() {}

    /**
     * Aceita:
     * ✔ http://
     * ✔ https://
     * ✔ ftp://
     * ✔ sem esquema (assumimos como valido)
     * ✔ com porta / caminho / parâmetros
     * ✔ IPv4 como host
     */
    public static Regra<String> urlFlex() {
        return value -> {
            if (value == null) return;

            try {
                // Permitir URLs sem protocolo
                String finalUrl = value.contains("://") ? value : "http://" + value;

                URI uri = new URI(finalUrl);

                if (uri.getHost() == null)
                    throw new ValidacaoException("URL inválida: host não reconhecido");

                // Se porta presente, validar range permitido
                if (uri.getPort() != -1 && (uri.getPort() < 1 || uri.getPort() > 65535))
                    throw new ValidacaoException("porta inválida na URL");

                // sem caracteres ilegais no host
                if (!uri.getHost().matches("^[a-zA-Z0-9.-]+$"))
                    throw new ValidacaoException("URL contém caracteres inválidos no host");

            } catch (URISyntaxException e) {
                throw new ValidacaoException("URL inválida: sintaxe incorreta");
            }
        };
    }
}
