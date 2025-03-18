package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;
import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.FactsFactory;

/**
 * La classe {@code InferenceEngine} représente le moteur d'inférence d'un système expert. 
 * Elle est responsable de la gestion des faits, de l'application des règles et de l'interrogation de l'utilisateur 
 * pour collecter les informations nécessaires à la prise de décision. 
 * 
 * Elle utilise un registre de faits et un registre de règles pour tirer des conclusions en fonction des règles appliquées
 * sur les faits disponibles.
 * 
 * Le moteur d'inférence interroge l'utilisateur pour obtenir des informations lorsque les faits nécessaires ne sont pas
 * disponibles, puis applique les règles en fonction de ces faits. Une fois les règles appliquées, le moteur génère
 * de nouveaux faits et les affiche à l'utilisateur.
 * 
 * Exemple d'utilisation :
 * <pre>
 *   InferenceEngine inferenceEngine = new InferenceEngine(userInterface);
 *   inferenceEngine.addRule("Si l'âge est supérieur à 18, alors majeur");
 *   List&lt;Fact&lt;?&gt;&gt; facts = inferenceEngine.resolve();
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public final class InferenceEngine implements Interrogator {
    private final FactsRegistry factsRegistry;
    private final RulesRegistry rulesRegistry;
    private final UserInterface userInterface;
    private int maxRuleLevel;

    /**
     * Constructeur de {@code InferenceEngine}.
     * 
     * Initialise le moteur d'inférence avec l'interface utilisateur fournie, un registre de faits vide
     * et un registre de règles vide.
     * 
     * @param userInterface L'interface utilisateur permettant d'interroger l'utilisateur.
     */
    InferenceEngine(final UserInterface userInterface) {
        this.userInterface = userInterface;
        this.factsRegistry = new FactsRegistry(new ArrayList<>());
        this.rulesRegistry = new RulesRegistry();
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur entière.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur entière fournie par l'utilisateur.
     */
    @Override
    public int askIntegerValue(Question question) {
        return this.userInterface.askIntegerValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur booléenne.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur booléenne fournie par l'utilisateur.
     */
    @Override
    public boolean askBooleanValue(Question question) {
        return this.userInterface.askBooleanValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur flottante.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur flottante fournie par l'utilisateur.
     */
    @Override
    public float askFloatValue(Question question) {
        return this.userInterface.askFloatValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur sous forme de chaîne de caractères.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La chaîne de caractères fournie par l'utilisateur.
     */
    @Override
    public String askStringValue(Question question) {
        return this.userInterface.askStringValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDateTime}.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDateTime} fournie par l'utilisateur.
     */
    @Override
    public LocalDateTime askDateTimeValue(Question question) {
        return this.userInterface.askDateTimeValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDateTime}.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDateTime} fournie par l'utilisateur.
     */
    @Override
    public LocalDate askDateValue(Question question) {
        return this.userInterface.askDateValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDateTime}.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDateTime} fournie par l'utilisateur.
     */
    @Override
    public LocalTime askTimeValue(Question question) {
        return this.userInterface.askTimeValue(question);
    }

    /**
     * Récupère le niveau maximum auquel une règle peut être appliquée en fonction des faits disponibles.
     * 
     * Cette méthode vérifie les prémisses de chaque règle pour déterminer si elle peut être appliquée. Si un fait
     * manque, elle interroge l'utilisateur et l'ajoute au registre de faits. Si un fait existe mais que sa valeur
     * ne correspond pas à celle attendue, la règle ne peut pas être appliquée.
     * 
     * @param rule La règle à vérifier.
     * @return Le niveau auquel la règle peut être appliquée, ou -1 si la règle ne peut pas être appliquée.
     */
    private int retrieveLevelIfRuleCanBeApplyed(Rule rule) {
        int maxLevel = -1;
        for (Fact fact : rule.getPremisses()) {
            Fact factFound = this.factsRegistry.searchByName(fact.getName());
            if (factFound == null) {
                if (fact.getQuestion() != null) {
                    factFound = FactsFactory.createFact(fact, this);
                    this.factsRegistry.add(factFound);
                } else {
                    return -1;
                }
            }
            if (!factFound.getValue().equals(fact.getValue())) {
                return -1;
            } else {
                maxLevel = Math.max(maxLevel, factFound.getLevel());
            }
        }

        return maxLevel;
    }

    /**
     * Recherche la première règle pouvant être appliquée à partir du registre des règles.
     * 
     * Cette méthode vérifie chaque règle du registre des règles pour déterminer celle qui peut être appliquée en
     * fonction des faits disponibles. Elle retourne la première règle valide.
     * 
     * @param rulesRegistry Le registre des règles dans lequel rechercher.
     * @return La règle pouvant être appliquée, ou {@code null} si aucune règle ne peut être appliquée.
     */
    private Rule findRule(RulesRegistry rulesRegistry) {
        Rule ruleFound = null;
        for (Rule rule : rulesRegistry.getRules()) {
            int level = this.retrieveLevelIfRuleCanBeApplyed(rule);
            if (level != -1) {
                this.maxRuleLevel = level;
                ruleFound = rule;
                break;
            }
        }
        return ruleFound;
    }

    /**
     * Résout les règles en appliquant les conclusions sur les faits disponibles.
     * 
     * Cette méthode parcourt les règles du registre, applique celles qui peuvent être appliquées,
     * et génère de nouveaux faits. Les faits sont ajoutés au registre et affichés à l'utilisateur.
     * 
     * @return La liste des faits après résolution des règles.
     */
    public List<Fact> resolve() {
        RulesRegistry localRulesRegistry = new RulesRegistry();
        localRulesRegistry.setRules(this.rulesRegistry.getRules());
        this.rulesRegistry.clear();

        Rule rule = this.findRule(localRulesRegistry);
        while (rule != null) {
            Fact newFact = rule.getConclusion();
            newFact.setLevel(this.maxRuleLevel + 1);
            this.factsRegistry.add(newFact);
            localRulesRegistry.remove(rule);
            rule = this.findRule(localRulesRegistry);
        }

        this.userInterface.displayFacts(this.factsRegistry.facts());
        return this.factsRegistry.facts();
    }

    /**
     * Ajoute une règle au moteur d'inférence.
     * 
     * Cette méthode parse la règle sous forme de texte humain et l'ajoute au registre des règles
     * si elle est valide.
     * 
     * @param ruleAsHumanFormat La règle à ajouter sous forme de texte humain.
     */
    public void addRule(final String ruleAsHumanFormat) {
        Rule rule = Rule.parseRuleAsHumanFormat(ruleAsHumanFormat);
        if (rule != null) {
            this.rulesRegistry.add(rule);
        }
    }
}
