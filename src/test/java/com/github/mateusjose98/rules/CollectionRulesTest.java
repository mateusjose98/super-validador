package com.github.mateusjose98.rules;


import com.github.mateusjose98.core.Regra;
import com.github.mateusjose98.core.ValidacaoException;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CollectionRulesTest {
    @Test void notEmpty_valido() {
        assertDoesNotThrow(() -> CollectionRules.notEmpty().executar(List.of("A")));
    }

    @Test void notEmpty_invalido() {
        assertThrows(ValidacaoException.class,
                () -> CollectionRules.notEmpty().executar(List.of()));
    }

    @Test
    void minSize() {
        assertDoesNotThrow(() -> CollectionRules.minSize(2).executar(List.of("A","B")));
        assertThrows(ValidacaoException.class,
                () -> CollectionRules.minSize(3).executar(List.of("A","B")));
    }

    @Test void maxSize() {
        assertDoesNotThrow(() -> CollectionRules.maxSize(2).executar(List.of("A","B")));
        assertThrows(ValidacaoException.class,
                () -> CollectionRules.maxSize(1).executar(List.of("A","B")));
    }

    @Test void contains() {
        assertDoesNotThrow(() -> CollectionRules.contains("X").executar(List.of("X","Y")));
        assertThrows(ValidacaoException.class,
                () -> CollectionRules.contains("Z").executar(List.of("X","Y")));
    }

    @Test void noNullElements() {
        assertDoesNotThrow(() -> CollectionRules.noNullElements().executar(List.of("A","B")));
        assertThrows(ValidacaoException.class,
                () -> CollectionRules.noNullElements().executar(Arrays.asList("A", null)));
    }
}
