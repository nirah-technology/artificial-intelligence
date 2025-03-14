package io.nirahtech.fragments.artificialintelligence.nlp.pos;

import java.util.stream.Stream;

/**
 * La classe {@link Tokenizer} fournit des méthodes utilitaires pour tokeniser une phrase en séparant
 * les mots et la ponctuation. Elle transforme une phrase en un tableau de {@link Token} en se basant
 * sur des règles de séparation simples, adaptées à la langue française.
 *
 * <p>La méthode principale {@link Tokenizer#tokenize(String)} prend une phrase sous forme de chaîne de
 * caractères et la découpe en mots et ponctuation. Elle utilise une expression régulière pour séparer les
 * mots, et une autre pour découper la ponctuation des mots.</p>
 *
 * <p>Cette classe est finale pour éviter l'héritage, car elle ne contient que des méthodes statiques et
 * ne doit pas être modifiée.</p>
 *
 * Exemple d'utilisation :
 * <pre>
 * String sentence = "Le chat mange rapidement !";
 * Token[] tokens = Tokenizer.tokenize(sentence);
 * for (Token token : tokens) {
 *     System.out.println(token.value());
 * }
 * </pre>
 *
 * <p>La méthode {@link Tokenizer#tokenize(String)} va découper la phrase en mots et en ponctuation et
 * retourner un tableau de {@link Token} correspondant à chaque élément.</p>
 */
public final class Tokenizer {

    /**
     * Expression régulière utilisée pour capturer les mots français incluant les caractères spéciaux
     * (accents, cédille, etc.).
     * Elle capture des mots formés de lettres, chiffres, apostrophes et tirets.
     */
    private static final String TOKEN_REGEX = "[\\wàâçéèêëîïôûùüÿñæœ'-]+"; // Capture les mots français

    /**
     * Expression régulière pour séparer les espaces dans la phrase.
     */
    private static final String SPACE = "\\s+";

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe {@link Tokenizer}.
     */
    private Tokenizer() { }

    /**
     * Tokenise une phrase en la découpant en mots et ponctuation. Les mots et la ponctuation sont séparés
     * en tokens individuels (objets {@link Token}).
     *
     * <p>La méthode découpe d'abord la phrase en mots, puis sépare la ponctuation des mots en utilisant
     * des expressions régulières. Les mots valides sont ensuite filtrés et transformés en objets {@link Token}.
     * </p>
     *
     * @param sentence La phrase à tokeniser.
     * @return Un tableau de {@link Token} représentant les mots et la ponctuation de la phrase.
     */
    public static Token[] tokenize(final String sentence) {
        return Stream.of(sentence.split(SPACE)) // Sépare la phrase en mots par les espaces
                     .flatMap(word -> Stream.of(word.split("(?<=\\p{Punct})|(?=\\p{Punct})"))) // Sépare ponctuation et mots
                     .filter(word -> word.matches(TOKEN_REGEX)) // Filtre les espaces et caractères non désirés
                     .map(Token::new) // Crée un Token pour chaque mot
                     .toArray(Token[]::new); // Retourne un tableau de tokens
    }
}
