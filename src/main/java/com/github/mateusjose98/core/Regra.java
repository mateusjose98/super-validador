package com.company.storeapi.util.validation.core;

@FunctionalInterface
public interface Regra<T> {

    void executar(T value) throws ValidacaoException;

}