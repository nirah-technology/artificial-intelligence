package io.nirahtech.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/**
 * La classe {@code FuzzyRule} représente une règle floue dans un système de logique floue.
 * Une règle floue est composée d'antécédents (conditions) et d'un conséquent (résultat ou action).
 * Elle est utilisée pour établir une relation entre des valeurs d'entrée et une sortie en fonction de conditions définies.
 * 
 * Une règle a la forme suivante : 
 * {@code IF <condition1> AND <condition2> AND ... THEN <action>}
 * 
 * Par exemple : {@code IF température IS haute AND humidité IS faible THEN vitesse du ventilateur IS rapide}
 * 
 * @author Nicolas
 * @version 1.0
 */
public class FuzzyRule {
    /**
     * Liste des expressions floues représentant les antécédents (conditions) de la règle.
     */
    private final List<FuzzyExpression> antecedents;

    /**
     * L'expression floue représentant le conséquent (action ou résultat) de la règle.
     */
    private final FuzzyExpression consequent;

    /**
     * Constructeur permettant de créer une nouvelle règle floue.
     * 
     * @param antecedents La liste des expressions floues représentant les conditions de la règle.
     * @param consequent L'expression floue représentant le résultat ou l'action de la règle.
     */
    public FuzzyRule(List<FuzzyExpression> antecedents, FuzzyExpression consequent) {
        this.antecedents = new ArrayList<>(antecedents);
        this.consequent = Objects.requireNonNull(consequent, "Le conséquent ne peut pas être nul");
    }

    /**
     * Retourne la liste des antécédents de la règle.
     * 
     * @return La liste des expressions floues représentant les conditions de la règle.
     */
    public List<FuzzyExpression> getAntecedents() {
        return new ArrayList<>(antecedents);
    }

    /**
     * Retourne l'expression floue représentant le conséquent de la règle.
     * 
     * @return L'expression floue représentant le résultat ou l'action de la règle.
     */
    public FuzzyExpression getConsequent() {
        return consequent;
    }

    /**
     * Applique la règle floue aux valeurs numériques données, c'est-à-dire calcule le degré d'adhésion
     * de chaque antécédent aux valeurs et applique la règle pour obtenir le résultat flou.
     * 
     * @param problems La liste des valeurs numériques correspondant aux variables d'entrée du système flou.
     * @return Un {@code FuzzySet} représentant le résultat flou de l'application de la règle, ou {@code null} si le degré d'adhésion est nul.
     */
    public FuzzySet apply(List<NumericValue> problems) {
        AtomicReference<Double> degree = new AtomicReference<>(1.0);

        for (FuzzyExpression antecedent : antecedents) {
            double localDegree = problems.stream()
                    .filter(problem -> antecedent.getVariable().equals(problem.getVariable()))
                    .map(problem -> antecedent.getVariable()
                            .findLinguisticValue(antecedent.getLinguisticValueName())
                            .map(value -> value.computeMembershipValue(problem.getValue()))
                            .orElse(0.0))
                    .findFirst()
                    .orElse(0.0);

            if (localDegree == 0.0) {
                return null;
            }
            degree.set(Math.min(degree.get(), localDegree));
        }

        return consequent.getVariable()
                .findLinguisticValue(consequent.getLinguisticValueName())
                .map(linguisticValue -> linguisticValue.getFuzzySet().multiply(degree.get()))
                .orElse(null);
    }

    /**
     * Analyse une chaîne de caractères représentant une règle floue et la transforme en un objet {@code FuzzyRule}.
     * La chaîne de caractères doit respecter le format : {@code IF <condition1> AND <condition2> ... THEN <action>}
     * 
     * @param ruleAsString La chaîne de caractères représentant la règle floue.
     * @param controller Le contrôleur flou dans lequel les variables sont définies.
     * @return Une instance de {@code FuzzyRule} représentant la règle floue analysée.
     * @throws RuntimeException Si la chaîne de caractères ne respecte pas le format attendu.
     */
    public static FuzzyRule parseString(String ruleAsString, FuzzyController controller) {
        List<FuzzyExpression> antecedents = new ArrayList<>();

        String[] ruleParts = ruleAsString.trim().toUpperCase().split(" THEN ");
        if (ruleParts.length != 2) {
            throw new RuntimeException("Format de règle invalide. Attendu 'IF ... THEN ...'");
        }

        String[] antecedentsAsString = ruleParts[0].replaceFirst("^IF ", "").trim().split(" AND ");
        for (String expression : antecedentsAsString) {
            String[] parts = expression.trim().split(" IS ");
            if (parts.length != 2) {
                throw new RuntimeException("Format d'antécédent invalide : " + expression);
            }
            LinguisticVariable variable = controller.findVariableByName(parts[0])
                    .orElseThrow(() -> new IllegalArgumentException("Variable inconnue : " + parts[0]));
            antecedents.add(new FuzzyExpression(variable, parts[1]));
        }

        String[] conclusionParts = ruleParts[1].trim().split(" IS ");
        if (conclusionParts.length != 2) {
            throw new RuntimeException("Format de conclusion invalide : " + ruleParts[1]);
        }
        LinguisticVariable outputVariable = controller.findVariableByName(conclusionParts[0])
                .orElseThrow(
                        () -> new RuntimeException("Variable inconnue dans la conclusion : " + conclusionParts[0]));
        FuzzyExpression consequent = new FuzzyExpression(outputVariable, conclusionParts[1]);

        return new FuzzyRule(antecedents, consequent);
    }
}
