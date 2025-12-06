package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

public final class FileBytesRules {

    private FileBytesRules(){}

    public static Regra<byte[]> notEmpty() {
        return bytes -> {
            if (bytes != null && bytes.length == 0)
                throw new ValidacaoException("arquivo vazio");
        };
    }

    public static Regra<byte[]> maxSize(long bytes) {
        return b -> {
            if (b != null && b.length > bytes)
                throw new ValidacaoException("arquivo excede " + bytes + " bytes");
        };
    }

    public static Regra<byte[]> minSize(long bytes) {
        return b -> {
            if (b != null && b.length < bytes)
                throw new ValidacaoException("arquivo menor que " + bytes + " bytes");
        };
    }
}
