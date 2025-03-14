package io.nirahtech.fragments.artificialintelligence.nlp.pos;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Enumération représentant les signes de ponctuation.
 * 
 * Cette énumération permet de représenter différents symboles de ponctuation couramment utilisés
 * dans la langue française et d'effectuer des opérations sur eux, telles que la récupération du
 * symbole correspondant ou la vérification de leur présence dans une chaîne de caractères.
 * 
 * Chaque valeur de l'énumération correspond à un signe de ponctuation spécifique avec son symbole
 * associé sous forme de caractère.
 * 
 * L'énumération fournit également des méthodes utilitaires pour rechercher un signe de ponctuation
 * à partir de son symbole, vérifier si un caractère donné est un signe de ponctuation ou encore
 * extraire un signe de ponctuation à partir d'une chaîne de caractères.
 * 
 * Exemples d'utilisation :
 * 
 * <pre>
 * Punctuation p = Punctuation.PERIOD;
 * System.out.println(p.getSymbol()); // Affiche : .
 * 
 * boolean isComma = Punctuation.isPunctuation(',');
 * System.out.println(isComma); // Affiche : true
 * 
 * Optional&lt;Punctuation> punctuation = Punctuation.retrievePunctuationFromString("!");
 * punctuation.ifPresent(p -> System.out.println(p.getSymbol())); // Affiche : !
 * </pre>
 */
public enum Punctuation {
    
    /**
     * Point (.)
     */
    PERIOD('.'),

    /**
     * Virgule (,)
     */
    COMMA(','),

    /**
     * Point-virgule (;)
     */
    SEMICOLON(';'),

    /**
     * Deux-points (:)
     */
    COLON(':'),

    /**
     * Point d'interrogation (?)
     */
    QUESTION_MARK('?'),

    /**
     * Point d'exclamation (!)
     */
    EXCLAMATION_MARK('!'),

    /**
     * Guillemets (")
     */
    QUOTATION_MARK('"'),

    /**
     * Apostrophe (')
     */
    APOSTROPHE('\''),

    /**
     * Tiret (-)
     */
    HYPHEN('-'),

    /**
     * Underscore (_)
     */
    UNDERSCORE('_'),

    /**
     * Parenthèse ouvrante (()
     */
    LEFT_PARENTHESIS('('),

    /**
     * Parenthèse fermante ())
     */
    RIGHT_PARENTHESIS(')'),

    /**
     * Crochet ouvrant ([)
     */
    LEFT_BRACKET('['),

    /**
     * Crochet fermant (])
     */
    RIGHT_BRACKET(']'),

    /**
     * Accolade ouvrante ({)
     */
    LEFT_BRACE('{'),

    /**
     * Accolade fermante (})
     */
    RIGHT_BRACE('}'),

    /**
     * Slash (/)
     */
    SLASH('/'),

    /**
     * Antislash (\)
     */
    BACKSLASH('\\'),

    /**
     * Barre verticale (|)
     */
    PIPE('|'),

    /**
     * Esperluette (and)
     */
    AMPERSAND('&'),

    /**
     * Arobase (@)
     */
    AT_SYMBOL('@'),

    /**
     * Dièse (#)
     */
    HASH('#'),

    /**
     * Symbole dollar ($)
     */
    DOLLAR_SIGN('$'),

    /**
     * Pourcentage (%)
     */
    PERCENT('%'),

    /**
     * Accent circonflexe (^)
     */
    CARET('^'),

    /**
     * Astérisque (*)
     */
    ASTERISK('*'),

    /**
     * Plus (+)
     */
    PLUS('+'),

    /**
     * Égal (=)
     */
    EQUALS('='),

    /**
     * Inférieur (&lt;)
     */
    LESS_THAN('<'),

    /**
     * Supérieur (>)
     */
    GREATER_THAN('>');

    // Symbole associé au signe de ponctuation
    private final char symbol;

    // Carte de recherche pour associer un caractère à une ponctuation
    private static final Map<Character, Punctuation> LOOKUP = new HashMap<>();

    static {
        // Remplir la carte de recherche avec les signes de ponctuation
        for (Punctuation p : values()) {
            LOOKUP.put(p.symbol, p);
        }
    }

    /**
     * Constructeur de l'énumération avec le symbole de ponctuation associé.
     *
     * @param symbol Le symbole de ponctuation.
     */
    Punctuation(char symbol) {
        this.symbol = symbol;
    }

    /**
     * Retourne le symbole de ponctuation associé à cette valeur de l'énumération.
     *
     * @return Le symbole de ponctuation sous forme de caractère.
     */
    public char getSymbol() {
        return symbol;
    }

    /**
     * Récupère la valeur de l'énumération associée à un symbole de ponctuation.
     *
     * @param symbol Le symbole de ponctuation.
     * @return L'énumération associée au symbole, ou null si le symbole n'est pas trouvé.
     */
    public static Punctuation fromSymbol(char symbol) {
        return LOOKUP.get(symbol);
    }

    /**
     * Vérifie si un caractère donné est un signe de ponctuation.
     *
     * @param c Le caractère à vérifier.
     * @return true si le caractère est un signe de ponctuation, sinon false.
     */
    public static boolean isPunctuation(char c) {
        return LOOKUP.containsKey(c);
    }

    /**
     * Extrait un signe de ponctuation à partir d'une chaîne de caractères d'une longueur de 1.
     *
     * @param stringToCheck La chaîne de caractères à vérifier.
     * @return Une option contenant le signe de ponctuation trouvé si présent, sinon une option vide.
     */
    public static final Optional<Punctuation> retrievePunctuationFromString(final String stringToCheck) {
        Optional<Punctuation> punctuationFound = Optional.empty();
        if (stringToCheck != null && stringToCheck.length() == 1) {
            punctuationFound = Optional.ofNullable(Punctuation.fromSymbol(stringToCheck.charAt(0)));
        }
        return punctuationFound;
    }
}
