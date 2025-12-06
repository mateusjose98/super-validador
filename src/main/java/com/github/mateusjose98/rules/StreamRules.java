package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class StreamRules {

    private StreamRules(){}

    /** Máximo permitido - não consome o stream */
    public static Regra<InputStream> maxSize(long maxBytes) {
        return stream -> {
            if (stream == null) return;

            try {
                InputStream in = prepare(stream, maxBytes);

                long total = 0;
                byte[] buffer = new byte[8192];
                int l;

                while ((l = in.read(buffer)) != -1) {
                    total += l;
                    if (total > maxBytes) {
                        in.reset();
                        throw new ValidacaoException("stream maior que " + maxBytes + " bytes");
                    }
                }

                in.reset();
            } catch (Exception e) {
                throw new ValidacaoException("falha ao validar stream", e);
            }
        };
    }

    /** Mínimo permitido */
    public static Regra<InputStream> minSize(long minBytes) {
        return stream -> {
            if (stream == null) return;

            try {
                InputStream in = prepare(stream, minBytes);

                long total = 0;
                byte[] buffer = new byte[8192];
                int l;

                while ((l = in.read(buffer)) != -1) {
                    total += l;
                    if (total >= minBytes) {
                        in.reset();
                        return;
                    }
                }

                in.reset();
                throw new ValidacaoException("stream menor que " + minBytes + " bytes");

            } catch (Exception e) {
                throw new ValidacaoException("falha ao validar stream", e);
            }
        };
    }

    /** Garante NON-DESTRUCTIVE com mark/reset */
    private static InputStream prepare(InputStream in, long markLimit) {
        if (!in.markSupported())
            in = new BufferedInputStream(in);

        in.mark((int) Math.min(markLimit, Integer.MAX_VALUE)); // evita overflow
        return in;
    }
}