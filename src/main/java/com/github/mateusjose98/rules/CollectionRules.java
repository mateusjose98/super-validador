package com.company.storeapi.util.validation.rules;

import com.company.storeapi.util.validation.core.Regra;
import com.company.storeapi.util.validation.core.ValidacaoException;

import java.util.Collection;
import java.util.HashSet;
import java.util.function.Function;

public class CollectionRules {
    private CollectionRules() {}

    /** Lista não pode estar vazia */
    public static <T> Regra<Collection<T>> notEmpty() {
        return list -> {
            if (list == null || list.isEmpty())
                throw new ValidacaoException("lista não pode ser vazia");
        };
    }

    /** Tamanho mínimo */
    public static <T> Regra<Collection<T>> minSize(int min) {
        return list -> {
            if (list != null && list.size() < min)
                throw new ValidacaoException("mínimo de " + min + " itens");
        };
    }

    /** Tamanho máximo */
    public static <T> Regra<Collection<T>> maxSize(int max) {
        return list -> {
            if (list != null && list.size() > max)
                throw new ValidacaoException("máximo de " + max + " itens");
        };
    }

    /** Não permitir valores nulos dentro da lista */
    public static <T> Regra<Collection<T>> noNulls() {
        return list -> {
            if (list != null && list.stream().anyMatch(x -> x == null))
                throw new ValidacaoException("a coleção contém valores nulos");
        };
    }

    /** Todos os elementos devem ser únicos (com equals/hashCode) */
    public static <T> Regra<Collection<T>> unique() {
        return list -> {
            if (list != null) {
                var set = new HashSet<>(list);
                if (set.size() != list.size())
                    throw new ValidacaoException("a coleção contém elementos duplicados");
            }
        };
    }

    /** Unicidade baseada em um atributo */
    public static <T> Regra<Collection<T>> uniqueBy(Function<T, ?> extractor) {
        return list -> {
            if (list != null) {
                var set = new HashSet<>();
                for (T item : list) {
                    var key = extractor.apply(item);
                    if (!set.add(key))
                        throw new ValidacaoException("duplicidade detectada pelo campo: " + key);
                }
            }
        };
    }
}
