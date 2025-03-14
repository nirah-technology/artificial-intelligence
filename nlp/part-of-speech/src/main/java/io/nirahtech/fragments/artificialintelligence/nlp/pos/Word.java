package io.nirahtech.fragments.artificialintelligence.nlp.pos;

/**
 * Représente un mot dans une phrase avec son token et son étiquette grammaticale associée (tag).
 * Cette classe encapsule un {@link Token} (unité de texte) et son {@link Tags} (étiquette grammaticale)
 * permettant ainsi d'analyser la structure syntaxique et grammaticale d'une phrase.
 * 
 * <p>Un mot dans une phrase est composé d'une chaîne de caractères (le token) et d'une étiquette grammaticale
 * (le tag) qui détermine son rôle grammatical, comme "nom", "verbe", "adverbe", etc. Cette classe est
 * utilisée pour des tâches telles que l'étiquetage syntaxique et l'analyse linguistique.
 * 
 * Exemple d'utilisation :
 * <pre>
 * Token token = new Token("chat");
 * Tags tag = Tags.NOUN;
 * Word word = new Word(token, tag);
 * System.out.println(word.token().value()); // Affichera : chat
 * System.out.println(word.tag()); // Affichera : NOUN
 * </pre>
 * 
 * <p>La classe {@link Word} est un record, ce qui signifie qu'elle est immutable et que l'accès
 * aux attributs `token` et `tag` se fait par les méthodes `token()` et `tag()`.
 * </p>
 * 
 * @param token Le token représentant le mot dans la phrase.
 * @param tag L'étiquette grammaticale associée au mot (par exemple, "NOUN" pour un nom, "VERB" pour un verbe, etc.).
 */
public record Word(Token token, Tags tag) {
    // Le record fournit automatiquement un constructeur, des méthodes 'equals', 'hashCode' et 'toString'.
}
