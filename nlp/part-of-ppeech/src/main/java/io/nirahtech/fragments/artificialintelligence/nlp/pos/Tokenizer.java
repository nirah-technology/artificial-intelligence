package io.nirahtech.fragments.artificialintelligence.nlp.pos;

import java.util.stream.Stream;

public final class Tokenizer {

    private static final String TOKEN_REGEX = "[\\wàâçéèêëîïôûùüÿñæœ'-]+"; // Capture les mots français
    private static final String SPACE = "\\s+";

    private Tokenizer() { }

    public static Token[] tokenize(final String sentence) {
        return Stream.of(sentence.split(SPACE))
                     .flatMap(word -> Stream.of(word.split("(?<=\\p{Punct})|(?=\\p{Punct})"))) // Sépare ponctuation et mots
                     .filter(word -> word.matches(TOKEN_REGEX)) // Filtre les espaces et caractères non désirés
                     .map(Token::new)
                     .toArray(Token[]::new);
    }
}
