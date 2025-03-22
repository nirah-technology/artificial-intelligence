package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * Cette classe est responsable de la construction des variables liées à une question dans le cadre de la
 * création de règles pour un système expert. Elle permet de lier des variables à des questions et de
 * définir des conditions sur ces variables.
 * <p>
 * Elle gère les associations entre les variables et les questions ainsi que la création d'instances de
 * <code>ConditionOperatorBuilder</code> permettant de définir des conditions basées sur des variables.
 * </p>
 */
public final class VariableBuilder {

    /**
     * Une carte qui associe chaque question à un ensemble d'instances de <code>VariableBuilder</code>.
     * Cela permet de suivre les constructeurs de variables créés pour chaque question.
     */
    private static final Map<Question, Set<VariableBuilder>> BUILDERS_PER_QUESTION = new HashMap<>();

    /**
     * Une carte qui associe chaque instance de <code>VariableBuilder</code> à un ensemble de variables
     * (représentées par des noms de chaînes) qu'elle gère.
     */
    private static final Map<VariableBuilder, Set<String>> VARIABLES_PER_BUILDER = new HashMap<>();

    private final ScopedRulesContextBuilder scopedRulesContextBuilder;

    /**
     * La question à laquelle cette instance de <code>VariableBuilder</code> est associée.
     */
    private final Question question;

    /**
     * La liste des énoncés associés à cette instance de <code>VariableBuilder</code>.
     */
    private final List<String> statements;

    /**
     * Constructeur privé de la classe <code>VariableBuilder</code>.
     * <p>
     * Ce constructeur est utilisé pour créer une instance de <code>VariableBuilder</code> qui associe
     * une question à une liste d'énoncés.
     * </p>
     * 
     * @param question La question à laquelle cette instance est associée.
     * @param statements La liste des énoncés associés à la règle.
     */
    VariableBuilder(final Question question, final List<String> statements, final ScopedRulesContextBuilder scopedRulesContextBuilder) {
        this.question = question;
        this.statements = statements;
        this.scopedRulesContextBuilder = scopedRulesContextBuilder;
    }

    /**
     * Permet d'ajouter une variable à la règle et de spécifier un opérateur conditionnel pour cette variable.
     * <p>
     * Cette méthode ajoute le nom de la variable à l'ensemble des variables gérées par cette instance de
     * <code>VariableBuilder</code>, puis retourne un nouvel objet <code>ConditionOperatorBuilder</code>
     * pour définir l'opérateur conditionnel.
     * </p>
     * 
     * @param variableName Le nom de la variable à ajouter à la règle.
     * @return Un objet <code>ConditionOperatorBuilder</code> pour définir l'opérateur conditionnel de la variable.
     */
    public ConditionOperatorBuilder ifVariable(final String variableName) {
        // Si l'instance n'a pas encore de variables associées, on les initialise.
        if (!VARIABLES_PER_BUILDER.containsKey(this)) {
            VARIABLES_PER_BUILDER.put(this, new HashSet<>());
        }
        // Ajoute la variable à l'ensemble des variables de cet objet.
        VARIABLES_PER_BUILDER.get(this).add(variableName);
        // Retourne un builder pour définir l'opérateur de condition pour cette variable.
        return new ConditionOperatorBuilder(question, this.statements, variableName, this.scopedRulesContextBuilder);
    }

    /**
     * Crée une nouvelle instance de <code>VariableBuilder</code> et l'associe à une question donnée.
     * <p>
     * Cette méthode permet de créer une instance de <code>VariableBuilder</code> et de l'enregistrer dans
     * la carte <code>BUILDERS_PER_QUESTION</code> pour maintenir un suivi des constructeurs créés pour chaque question.
     * </p>
     * 
     * @param statements Liste des énoncés associés à la règle.
     * @param question La question à laquelle cette instance doit être associée.
     * @return Une nouvelle instance de <code>VariableBuilder</code>.
     * @throws NullPointerException Si la question fournie est nulle.
     */
    static final VariableBuilder newInstance(final List<String> statements, final Question question, final ScopedRulesContextBuilder scopedRulesContextBuilder) {
        Objects.requireNonNull(question);
        
        // Vérifie si des constructeurs existent déjà pour cette question.
        final Set<VariableBuilder> existingBuilders;
        if (!BUILDERS_PER_QUESTION.containsKey(question)) {
            existingBuilders = new HashSet<>();
            BUILDERS_PER_QUESTION.put(question, existingBuilders);
        } else {
            existingBuilders = BUILDERS_PER_QUESTION.get(question);
        }
        
        // Crée une nouvelle instance de VariableBuilder et l'ajoute à la liste des constructeurs pour cette question.
        final VariableBuilder builderInstance = new VariableBuilder(question, statements, scopedRulesContextBuilder);
        existingBuilders.add(builderInstance);
        
        return builderInstance;
    }
}
