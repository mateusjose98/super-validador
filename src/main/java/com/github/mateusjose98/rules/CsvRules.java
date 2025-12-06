package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public final class CsvRules {

    private CsvRules(){}

    public static Regra<InputStream> csvHeaderMinColumns(int min){
        return stream -> {
            if(stream==null) return;
            try{
                InputStream in = prepare(stream);
                BufferedReader r = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));

                String header = r.readLine();
                in.reset();

                if(header == null) throw new ValidacaoException("CSV vazio");

                String[] col = detectDelimiter(header);
                if(col.length < min) throw new ValidacaoException("CSV possui menos colunas do que o mínimo: "+min);

            }catch(Exception e){
                throw new ValidacaoException("Falha ao validar CSV", e);
            }
        };
    }

    private static String[] detectDelimiter(String line){
        if(line.contains(";")) return line.split(";");
        if(line.contains(",")) return line.split(",");
        if(line.contains("\t")) return line.split("\t");
        return new String[]{line};
    }

    private static InputStream prepare(InputStream s){
        if(!s.markSupported()) s=new BufferedInputStream(s);
        s.mark(1_000_000);
        return s;
    }
}