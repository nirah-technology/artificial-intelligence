package io.nirahtech.fragments.artificialintelligence.nlp.pos;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public enum Punctuation {
    PERIOD('.'), // Point
    COMMA(','), // Virgule
    SEMICOLON(';'), // Point-virgule
    COLON(':'), // Deux-points
    QUESTION_MARK('?'), // Point d'interrogation
    EXCLAMATION_MARK('!'), // Point d'exclamation
    QUOTATION_MARK('"'), // Guillemets
    APOSTROPHE('\''), // Apostrophe
    HYPHEN('-'), // Tiret
    UNDERSCORE('_'), // Underscore
    LEFT_PARENTHESIS('('), // Parenthèse ouvrante
    RIGHT_PARENTHESIS(')'), // Parenthèse fermante
    LEFT_BRACKET('['), // Crochet ouvrant
    RIGHT_BRACKET(']'), // Crochet fermant
    LEFT_BRACE('{'), // Accolade ouvrante
    RIGHT_BRACE('}'), // Accolade fermante
    SLASH('/'), // Slash
    BACKSLASH('\\'), // Antislash
    PIPE('|'), // Barre verticale
    AMPERSAND('&'), // Esperluette
    AT_SYMBOL('@'), // Arobase
    HASH('#'), // Dièse
    DOLLAR_SIGN('$'), // Symbole dollar
    PERCENT('%'), // Pourcentage
    CARET('^'), // Accent circonflexe
    ASTERISK('*'), // Astérisque
    PLUS('+'), // Plus
    EQUALS('='), // Égal
    LESS_THAN('<'), // Inférieur
    GREATER_THAN('>'); // Supérieur

    private final char symbol;

    private static final Map<Character, Punctuation> LOOKUP = new HashMap<>();

    static {
        for (Punctuation p : values()) {
            LOOKUP.put(p.symbol, p);
        }
    }

    Punctuation(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    public static Punctuation fromSymbol(char symbol) {
        return LOOKUP.get(symbol);
    }

    public static boolean isPunctuation(char c) {
        return LOOKUP.containsKey(c);
    }

    public static final Optional<Punctuation> retrievePunctuationFromString(final String stringToCheck) {
        Optional<Punctuation> punctuationFound = Optional.empty();
        if (stringToCheck != null && stringToCheck.length() == 1) {
            punctuationFound = Optional.ofNullable(Punctuation.fromSymbol(stringToCheck.charAt(0)));
        }
        return punctuationFound;
    }

}