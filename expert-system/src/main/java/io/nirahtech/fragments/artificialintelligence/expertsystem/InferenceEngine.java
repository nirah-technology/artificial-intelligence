package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;
import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.FactsFactory;
import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.Log;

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

    private static final Log LOGGER = Log.getLogger(InferenceEngine.class);

    private final FactsRegistry factsRegistry;
    private final RulesRegistry rulesRegistry;
    private int maxRuleLevel;

    /**
     * Constructeur de {@code InferenceEngine}.
     * 
     * Initialise le moteur d'inférence avec l'interface utilisateur fournie, un registre de faits vide
     * et un registre de règles vide.
     * 
     */
    InferenceEngine() {
        this.factsRegistry = new FactsRegistry(new ArrayList<>());
        this.rulesRegistry = new RulesRegistry();
        LOGGER.info("Moteur d'inférence initialisé.");

    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur entière.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur entière fournie par l'utilisateur.
     */
    @Override
    public int askIntegerValue(ExpertSystemUserInterface userInterface, Question question) {
        return userInterface.askIntegerValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur booléenne.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur booléenne fournie par l'utilisateur.
     */
    @Override
    public boolean askBooleanValue(ExpertSystemUserInterface userInterface, Question question) {
        return userInterface.askBooleanValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur flottante.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur flottante fournie par l'utilisateur.
     */
    @Override
    public float askFloatValue(ExpertSystemUserInterface userInterface, Question question) {
        return userInterface.askFloatValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur sous forme de chaîne de caractères.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La chaîne de caractères fournie par l'utilisateur.
     */
    @Override
    public String askStringValue(ExpertSystemUserInterface userInterface, Question question) {
        return userInterface.askStringValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDateTime}.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDateTime} fournie par l'utilisateur.
     */
    @Override
    public LocalDateTime askDateTimeValue(ExpertSystemUserInterface userInterface, Question question) {
        return userInterface.askDateTimeValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDateTime}.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDateTime} fournie par l'utilisateur.
     */
    @Override
    public LocalDate askDateValue(ExpertSystemUserInterface userInterface, Question question) {
        return userInterface.askDateValue(question);
    }

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDateTime}.
     * 
     * Cette méthode délègue la question à l'interface utilisateur.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDateTime} fournie par l'utilisateur.
     */
    @Override
    public LocalTime askTimeValue(ExpertSystemUserInterface userInterface, Question question) {
        return userInterface.askTimeValue(question);
    }

    public Collection<Rule> getRules() {
        return Collections.unmodifiableCollection(this.rulesRegistry.getRules());
    }

    /**
     * Récupère le niveau maximum auquel une règle peut être appliquée en fonction des faits disponibles.
     * 
     * Cette méthode vérifie les prémisses de chaque règle pour déterminer si elle peut être appliquée. Si un fait
     * manque, elle interroge l'utilisateur et l'ajoute au registre de faits. Si un fait existe mais que sa valeur
     * ne correspond pas à celle attendue, la règle ne peut pas être appliquée.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param rule La règle à vérifier.
     * @return Le niveau auquel la règle peut être appliquée, ou -1 si la règle ne peut pas être appliquée.
     */
    private int retrieveLevelIfRuleCanBeApplyed(ExpertSystemUserInterface userInterface, Rule rule) {
        LOGGER.debug("Vérification du niveau d'application pour la règle : " + rule.getPremisses());
        int maxLevel = -1;
        for (Fact fact : rule.getPremisses()) {
            Fact factFound = this.factsRegistry.searchByName(fact.getName());
            if (factFound == null) {
                LOGGER.warning("Fait manquant : " + fact.getName() + ". Demande à l'utilisateur.");
                if (fact.getQuestion() != null) {
                    factFound = FactsFactory.createFact(userInterface, fact, this);
                    this.factsRegistry.add(factFound);
                    LOGGER.info("Fait ajouté : " + factFound);
                } else {
                    LOGGER.warning("Impossible d'appliquer la règle sans fait : " + fact.getName());
                    return -1;
                }
            }
            if (!factFound.getValue().equals(fact.getValue())) {
                LOGGER.warning("Valeur du fait incorrecte pour " + fact.getName() + ". Attendu : " + fact.getValue() + ", trouvé : " + factFound.getValue());
                return -1;
            } else {
                maxLevel = Math.max(maxLevel, factFound.getLevel());
                LOGGER.debug("Niveau mis à jour pour " + fact.getName() + " : " + maxLevel);
            }
        }
        LOGGER.debug("Niveau d'application de la règle : " + maxLevel);
        return maxLevel;

    }

    /**
     * Recherche la première règle pouvant être appliquée à partir du registre des règles.
     * 
     * Cette méthode vérifie chaque règle du registre des règles pour déterminer celle qui peut être appliquée en
     * fonction des faits disponibles. Elle retourne la première règle valide.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param rulesRegistry Le registre des règles dans lequel rechercher.
     * @return La règle pouvant être appliquée, ou {@code null} si aucune règle ne peut être appliquée.
     */
    private Rule findRule(ExpertSystemUserInterface userInterface, RulesRegistry rulesRegistry) {
        LOGGER.debug("Recherche de la première règle applicable...");
        Rule ruleFound = null;
        for (Rule rule : rulesRegistry.getRules()) {
            int level = this.retrieveLevelIfRuleCanBeApplyed(userInterface, rule);
            if (level != -1) {
                this.maxRuleLevel = level;
                ruleFound = rule;
                LOGGER.info("Règle trouvée : " + ruleFound.getPremisses() + " avec niveau " + level);
                ruleFound.getOnEvaluationSucceededCallback().ifPresent(Runnable::run);
                break;
            }
        }
        if (ruleFound == null) {
            LOGGER.debug("Aucune règle applicable trouvée.");
        }
        return ruleFound;

    }

    /**
     * Résout les règles en appliquant les conclusions sur les faits disponibles.
     * 
     * Cette méthode parcourt les règles du registre, applique celles qui peuvent être appliquées,
     * et génère de nouveaux faits. Les faits sont ajoutés au registre et affichés à l'utilisateur.
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * 
     * @return La liste des faits après résolution des règles.
     */
    public List<Fact> resolve(final ExpertSystemUserInterface userInterface) {
        LOGGER.info("Démarrage de la résolution des règles...");
        RulesRegistry localRulesRegistry = new RulesRegistry();
        localRulesRegistry.setRules(this.rulesRegistry.getRules());
        // this.rulesRegistry.clear();

        Rule rule = this.findRule(userInterface, localRulesRegistry);
        while (rule != null) {
            Fact newFact = rule.getConclusion();
            newFact.setLevel(this.maxRuleLevel + 1);
            this.factsRegistry.add(newFact);
            LOGGER.info("Nouvel fait généré : " + newFact);
            localRulesRegistry.remove(rule);
            rule = this.findRule(userInterface, localRulesRegistry);
        }

        LOGGER.info("Affichage des faits résolus : " + this.factsRegistry.facts());
        userInterface.displayFacts(this.factsRegistry.facts());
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
        LOGGER.info("Ajout de la règle : " + ruleAsHumanFormat);
        Rule rule = Rule.parseRuleAsHumanFormat(ruleAsHumanFormat);
        if (rule != null) {
            this.addRule(rule);
        }

    }
    
    /**
     * Ajoute une règle au moteur d'inférence.
     * 
     * Cette méthode ajoute au registre des règles si elle est valide.
     * 
     * @param rule La règle à ajouter.
     */
    public void addRule(Rule rule) {
        this.rulesRegistry.add(rule);
        LOGGER.info("Règle ajoutée : " + rule.getPremisses());
    }
}
