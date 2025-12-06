package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.io.File;
import java.util.Arrays;

public final class FileRules {

    private FileRules(){}

    /** Arquivo não pode estar vazio */
    public static Regra<File> notEmpty() {
        return f -> {
            if (f != null && f.length() == 0)
                throw new ValidacaoException("arquivo vazio");
        };
    }

    /** Tamanho mínimo */
    public static Regra<File> minSize(long bytes) {
        return f -> {
            if (f != null && f.length() < bytes)
                throw new ValidacaoException("tamanho mínimo: " + bytes + " bytes");
        };
    }

    /** Tamanho máximo */
    public static Regra<File> maxSize(long bytes) {
        return f -> {
            if (f != null && f.length() > bytes)
                throw new ValidacaoException("tamanho máximo: " + bytes + " bytes");
        };
    }

    /** Extensões permitidas: pdf, jpg, png, txt... */
    public static Regra<File> extension(String... allowed) {
        return f -> {
            if (f == null) return;

            String name = f.getName();
            int idx = name.lastIndexOf('.');
            if (idx == -1)
                throw new ValidacaoException("arquivo sem extensão");

            String ext = name.substring(idx + 1).toLowerCase();
            if (Arrays.stream(allowed).map(String::toLowerCase).noneMatch(ext::equals))
                throw new ValidacaoException("extensão inválida: ." + ext);
        };
    }
}
