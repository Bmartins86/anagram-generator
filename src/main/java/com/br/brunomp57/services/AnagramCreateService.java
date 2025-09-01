package com.br.brunomp57.services;

import io.vavr.collection.CharSeq;

import java.util.List;

public class AnagramCreateService implements AnagramService {

    @Override
    public List<String> create(final String letters) {
        String formattedLetters = parseLetters(letters);
        validate(formattedLetters);
        return CharSeq.of(formattedLetters)
                .permutations()
                .map(CharSeq::toString)
                .sorted()
                .asJava();
    }

    private String parseLetters(String raw) {
        if (raw == null) return null;
        return raw.replaceAll("[\\s,{}]", "");
    }

    private void validate(String s) {
        if (s == null || s.isBlank())
            throw new IllegalArgumentException("Adicione ao menos uma letra.");
        if (!s.chars().allMatch(Character::isLetter))
            throw new IllegalArgumentException("A entrada deve conter apenas letras.");
        var set = new java.util.HashSet<Integer>();
        for (int cp : s.codePoints().toArray())
            if (!set.add(cp))
                throw new IllegalArgumentException("As letras devem ser diferentes.");
    }
}
