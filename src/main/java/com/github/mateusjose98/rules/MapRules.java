package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.util.Map;

public final class MapRules {

    private MapRules() {}

    public static <K,V> Regra<Map<K,V>> notEmpty() {
        return map -> {
            if (map == null || map.isEmpty())
                throw new ValidacaoException("map não pode ser vazio");
        };
    }

    public static <K,V> Regra<Map<K,V>> noNullKeys() {
        return map -> {
            if (map != null && map.keySet().stream().anyMatch(k -> k == null))
                throw new ValidacaoException("map contém chave nula");
        };
    }

    public static <K,V> Regra<Map<K,V>> noNullValues() {
        return map -> {
            if (map != null && map.values().stream().anyMatch(v -> v == null))
                throw new ValidacaoException("map contém valor nulo");
        };
    }

    public static <K,V> Regra<Map<K,V>> sizeMax(int max) {
        return map -> {
            if (map != null && map.size() > max)
                throw new ValidacaoException("map excede " + max + " entradas");
        };
    }

    public static <K,V> Regra<Map<K,V>> sizeMin(int min) {
        return map -> {
            if (map != null && map.size() < min)
                throw new ValidacaoException("map precisa conter ao menos " + min + " chaves");
        };
    }
}
