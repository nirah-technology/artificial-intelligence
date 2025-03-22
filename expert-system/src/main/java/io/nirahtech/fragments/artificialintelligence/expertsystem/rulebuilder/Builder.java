package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.List;
import java.util.stream.Collectors;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;

/**
 * Cette classe permet de construire une règle à partir d'une liste d'énoncés (statements).
 * Elle fournit des méthodes pour ajouter des actions à exécuter lorsque la règle est évaluée avec succès
 * et pour générer l'objet <code>Rule</code> final.
 * <p>
 * Le <code>Builder</code> agrège des conditions et des actions sous forme de chaînes de caractères
 * et fournit une méthode pour assembler ces éléments en une règle complète.
 * </p>
 */
public final class Builder {

    /**
     * La liste des énoncés qui composent la règle.
     */
    private final List<String> statements;

    private final ScopedRulesContextBuilder scopedRulesContextBuilder;

    /**
     * Le callback à exécuter lorsque l'évaluation de la règle réussit.
     */
    private Runnable onEvaluationSucceededCallback;

    /**
     * Constructeur de la classe <code>Builder</code>.
     * <p>
     * Ce constructeur initialise un objet <code>Builder</code> avec une liste d'énoncés qui
     * seront utilisés pour construire la règle finale.
     * </p>
     *
     * @param statements La liste des énoncés à assembler en une règle.
     * @param scopedRulesContextBuilder 
     */
    Builder(final List<String> statements, ScopedRulesContextBuilder scopedRulesContextBuilder) {
        this.statements = statements;
        this.scopedRulesContextBuilder = scopedRulesContextBuilder;
    }

    /**
     * Définit le callback à exécuter lorsque l'évaluation de la règle réussit.
     * <p>
     * Cette méthode permet d'attacher une action à exécuter après une évaluation réussie de la règle.
     * </p>
     *
     * @param onEvaluationSucceededCallback Le callback à exécuter lors d'une évaluation réussie.
     * @return L'objet <code>Builder</code> pour permettre un chaînage des appels.
     */
    public final Builder onEvaluationSucceeded(final Runnable onEvaluationSucceededCallback) {
        this.onEvaluationSucceededCallback = onEvaluationSucceededCallback;
        return this;
    }

    /**
     * Génère et retourne une règle basée sur les énoncés et actions définis dans le <code>Builder</code>.
     * <p>
     * Cette méthode assemble les énoncés dans une règle sous forme de chaîne de caractères,
     * puis crée un objet <code>Rule</code> à partir de cette chaîne. Le callback pour une évaluation réussie
     * est également attaché à la règle générée.
     * </p>
     *
     * @return L'objet <code>Rule</code> construit à partir des énoncés et actions spécifiés.
     */
    public final Rule build() {
        final String ruleAsStringFormat = this.statements.stream().collect(Collectors.joining(""));
        final Rule rule = Rule.parseRuleAsHumanFormat(ruleAsStringFormat);
        rule.setOnEvaluationSucceededCallback(this.onEvaluationSucceededCallback);
        this.statements.clear();
        return rule;
    }

    public ScopedRulesContextBuilder nextRule() {
        final Rule rule = this.build();
        return this.scopedRulesContextBuilder.addRule(rule);
    }
}
