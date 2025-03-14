package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente une règle floue dans un système de logique floue. 
 * Une règle se compose d'un ensemble de prémisses (antécédents) et d'une conclusion.
 * 
 * Les règles floues sont généralement de la forme :
 * <pre>
 * IF [prémisse1] AND [prémisse2] AND ... THEN [conclusion]
 * </pre>
 * Une règle floue permet de déduire une valeur de sortie (conclusion) à partir de plusieurs conditions (prémisses) en utilisant la logique floue.

 * @param antecedents Premisses
 * @param conclusion Conclusion
 * 
 * @see FuzzyExpression
 */
public record FuzzyRule(List<FuzzyExpression> antecedents, FuzzyExpression conclusion) {

    /**
     * Parse une règle floue exprimée sous la forme d'une chaîne de caractères, dans un format humain.
     * Le format attendu pour la règle est le suivant :
     * <pre>
     * IF [prémisse1] AND [prémisse2] AND ... THEN [conclusion]
     * </pre>
     * 
     * Exemple de règle : "IF température IS HAUTE AND humidité IS BASSE THEN ventilation IS ON"
     *
     * @param ruleAsHumanStringFormat La règle floue sous forme de chaîne de caractères.
     * @param controller L'instance du contrôleur utilisé pour accéder aux variables linguistiques.
     * @return Une instance de la règle floue correspondant à la chaîne fournie.
     * @throws IllegalArgumentException Si le format de la règle est incorrect.
     */
    public static FuzzyRule parseHumanStringFormat(String ruleAsHumanStringFormat, Controller controller) {
        List<FuzzyExpression> antecedents = new ArrayList<>();
        FuzzyExpression conclusion = null;
        
        // Passage de la règle en majuscule pour uniformité
        ruleAsHumanStringFormat = ruleAsHumanStringFormat.toUpperCase();
        
        // Séparation prémisses / conclusion (mot-clé THEN)
        String[] rule = ruleAsHumanStringFormat.split(" THEN ");
        if (rule.length == 2) {
            // Traitement des prémisses : retrait du "IF" et séparation sur "AND"
            rule[0] = rule[0].replaceFirst("IF ", "").trim();
            String[] premissesStr = rule[0].split(" AND ");
            
            for (String exp : premissesStr) {
                // Séparation sur le mot-clé "IS" pour créer une expression floue
                String[] parties = exp.trim().split(" IS ");
                if (parties.length == 2) {
                    FuzzyExpression expFloue = new FuzzyExpression(controller.findVariableByName(parties[0]), parties[1]);
                    antecedents.add(expFloue);
                }
            }
            
            // Traitement de la conclusion
            String[] concluStr = rule[1].trim().split(" IS ");
            if (concluStr.length == 2) {
                conclusion = new FuzzyExpression(controller.findVariableByName(concluStr[0]), concluStr[1]);
            }
        }
        
        return new FuzzyRule(antecedents, conclusion);
    }
    
    /**
     * Applique la règle à un problème numérique donné. Cela produit un ensemble flou 
     * basé sur le degré d'appartenance des prémisses et de la conclusion.
     *
     * @param problem Liste des valeurs numériques représentant les variables du problème.
     * @return Un ensemble flou représentant la conclusion de la règle après application.
     *         Si une variable n'est pas trouvée, la méthode retourne {@code null}.
     */
    public FuzzySet apply(List<NumericValue> problem) {
        double degre = 1;
        
        // Pour chaque prémisse, calcul du degré d'appartenance
        for (FuzzyExpression premisse : antecedents) {
            double degreLocal = 0;
            LinguisticValue variable = null;
            
            // Recherche de la variable dans le problème
            for (NumericValue pb : problem) {
                if (premisse.variable().equals(pb.variable())) {
                    variable = premisse.variable().findValueByName(premisse.linguisticValueName());
                    if (variable != null) {
                        degreLocal = variable.computeMembershipValue(pb.value());
                        break;
                    }
                }
            }
            
            if (variable == null) {
                return null; // Si la variable n'est pas trouvée, la règle ne peut pas être appliquée
            }
            
            // Prendre le minimum des degrés d'appartenance des prémisses
            degre = Math.min(degre, degreLocal);
        }
        
        // Appliquer la règle à la conclusion en multipliant le degré d'appartenance
        return conclusion.variable().findValueByName(conclusion.linguisticValueName()).fuzzySet().multiplay(degre);
    }
}
