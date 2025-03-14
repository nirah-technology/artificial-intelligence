package io.nirahtech.fragments.artificialintelligence.nlp.pos;

/**
 * Représente un token (ou mot) extrait d'une phrase lors du processus de tokenisation.
 * Un token est une unité de texte (généralement un mot ou un symbole) utilisée dans
 * le traitement du langage naturel (NLP). Ce record encapsule la valeur d'un token sous forme
 * de chaîne de caractères.
 * 
 * <p>Un token est une partie fondamentale de la tokenisation, une étape préalable dans
 * l'analyse de texte où un texte brut est segmenté en mots ou symboles individuels. Les tokens
 * peuvent ensuite être analysés, étiquetés et traités pour diverses tâches NLP telles que
 * l'analyse grammaticale, la reconnaissance d'entités nommées, la traduction automatique, etc.
 * 
 * Exemple d'utilisation :
 * <pre>
 * Token token = new Token("chat");
 * System.out.println(token.value()); // Affichera : chat
 * </pre>
 * 
 * <p>La classe {@link Token} est un record, ce qui signifie qu'elle est immutable et
 * que l'accès à la valeur du token se fait uniquement par le biais de la méthode {@link #value()}.
 * </p>
 * 
 * @param value La valeur du token sous forme de chaîne de caractères.
 */
public record Token(String value) {
    // Le record fournit automatiquement un constructeur, des méthodes 'equals', 'hashCode' et 'toString'.
}
