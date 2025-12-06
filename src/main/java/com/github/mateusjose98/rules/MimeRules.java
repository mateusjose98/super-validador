package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public final class MimeRules {

    private static final Map<String, byte[]> MAGIC = Map.of(
            "pdf",  new byte[]{0x25,0x50,0x44,0x46},         // %PDF
            "jpg",  new byte[]{(byte)0xFF,(byte)0xD8,(byte)0xFF},
            "png",  new byte[]{(byte)0x89,0x50,0x4E,0x47},
            "gif",  new byte[]{0x47,0x49,0x46,0x38},
            "zip",  new byte[]{0x50,0x4B,0x03,0x04}
    );

    private MimeRules(){}

    public static Regra<InputStream> mimeAllowed(String... allowed) {
        return stream -> {
            if (stream == null) return;

            try {
                InputStream in = prepare(stream, 8);
                byte[] header = in.readNBytes(8);
                in.reset();

                for (String type : allowed) {
                    byte[] sig = MAGIC.get(type.toLowerCase());
                    if (sig != null && startsWith(header, sig)) return;
                }
                throw new ValidacaoException("MIME não permitido: somente " + String.join(",", allowed));

            } catch (IOException e) {
                throw new ValidacaoException("Erro lendo cabeçalho do arquivo", e);
            }
        };
    }

    private static boolean startsWith(byte[] file, byte[] sig){
        if (file.length < sig.length) return false;
        for(int i=0;i<sig.length;i++) if(file[i]!=sig[i]) return false;
        return true;
    }

    private static InputStream prepare(InputStream in, int mark){
        if(!in.markSupported()) in=new BufferedInputStream(in);
        in.mark(mark);
        return in;
    }
}
