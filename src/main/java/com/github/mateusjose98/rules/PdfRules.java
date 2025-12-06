package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class PdfRules {

    private PdfRules(){}

    private static final byte[] PDF_SIG = "%PDF-".getBytes();

    public static Regra<InputStream> validPdf() {
        return stream -> {
            if (stream == null) return;

            try {
                InputStream in = wrap(stream);
                byte[] head = in.readNBytes(5);
                in.reset();

                for(int i=0;i<5;i++){
                    if(head[i] != PDF_SIG[i]){
                        throw new ValidacaoException("Arquivo não é PDF válido");
                    }
                }

            } catch (IOException e) {
                throw new ValidacaoException("Erro validando PDF", e);
            }
        };
    }

    private static InputStream wrap(InputStream in){
        if(!in.markSupported()) in=new BufferedInputStream(in);
        in.mark(10);
        return in;
    }
}