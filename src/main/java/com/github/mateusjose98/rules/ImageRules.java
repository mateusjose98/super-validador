package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.InputStream;

public final class ImageRules {

    private ImageRules(){}

    public static Regra<InputStream> maxResolution(int maxW, int maxH){
        return stream -> {
            if(stream==null) return;
            try{
                InputStream in = resettable(stream);
                BufferedImage img = ImageIO.read(in);
                if(img==null){
                    in.reset();
                    throw new ValidacaoException("Arquivo não é imagem válida");
                }
                if(img.getWidth()>maxW || img.getHeight()>maxH){
                    in.reset();
                    throw new ValidacaoException("Resolução excede limite: "+maxW+"x"+maxH);
                }
                in.reset();
            }catch(Exception e){
                throw new ValidacaoException("Falha validando imagem",e);
            }
        };
    }

    private static InputStream resettable(InputStream s){
        if(!s.markSupported()) s=new BufferedInputStream(s);
        s.mark(10_000_000);
        return s;
    }
}
