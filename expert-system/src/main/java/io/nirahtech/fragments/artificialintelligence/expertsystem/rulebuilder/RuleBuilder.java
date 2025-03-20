package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

/**
 * Classe responsable de la création et de l'initialisation de contextes de règles.
 * <p>
 * Cette classe agit comme un constructeur de contextes de règles en fournissant une méthode permettant
 * d'instancier un {@link ScopedRulesContextBuilder}. Son utilisation permet de centraliser
 * la gestion et la création des contextes de règles au sein du système expert.
 * </p>
 * <p>
 * La classe {@code RuleBuilder} est déclarée comme finale pour empêcher toute extension,
 * garantissant ainsi l'intégrité du processus de création des contextes de règles.
 * </p>
 *
 * @author Votre Nom
 * @version 1.0
 * @since 1.0
 */
public final class RuleBuilder {

    /**
     * Constructeur par défaut de la classe {@code RuleBuilder}.
     * <p>
     * Ce constructeur est volontairement public pour permettre une utilisation directe de cette classe.
     * Il ne prend aucun paramètre et ne réalise aucune initialisation spécifique.
     * </p>
     */
    public RuleBuilder() {
    }

    /**
     * Crée une nouvelle instance de {@link ScopedRulesContextBuilder}.
     * <p>
     * Cette méthode permet d'obtenir un objet permettant de construire un contexte de règles
     * personnalisé selon les besoins du système expert.
     * </p>
     *
     * @return une nouvelle instance de {@link ScopedRulesContextBuilder} prête à être configurée.
     */
    public final ScopedRulesContextBuilder newContext() {
        return new ScopedRulesContextBuilder();
    }
}
