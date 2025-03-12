package io.nirahtech.artificialintelligence.fuzzylogic;

import io.nirahtech.artificialintelligence.utils.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

public class FuzzyRule {
    private final List<FuzzyExpression> antecedents;
    private final FuzzyExpression consequent;

    public FuzzyRule(List<FuzzyExpression> antecedents, FuzzyExpression consequent) {
        Log.debug("Création d'une nouvelle règle floue avec " + antecedents.size() + " antécédents et un conséquent.");
        this.antecedents = new ArrayList<>(antecedents);
        this.consequent = Objects.requireNonNull(consequent, "Le conséquent ne peut pas être nul");
    }

    public List<FuzzyExpression> getAntecedents() {
        Log.trace("Récupération des antécédents : " + antecedents);
        return new ArrayList<>(antecedents);
    }

    public FuzzyExpression getConsequent() {
        Log.trace("Récupération du conséquent : " + consequent);
        return consequent;
    }
    public FuzzySet apply(List<NumericValue> problems) {
        Log.info("=== Début de l'application de la règle floue ===");
        Log.info("Règle analysée : " + this);
        
        AtomicReference<Double> degree = new AtomicReference<>(1.0);
    
        for (FuzzyExpression antecedent : antecedents) {
            Log.debug("-> Traitement de l'antécédent : " + antecedent.getLinguisticValueName());
            double localDegree = 0.0;
    
            for (NumericValue problem : problems) {
                Log.debug("   Vérification du problème : Variable=" + problem.getVariable().getName() + ", Valeur=" + problem.getValue());
    
                if (antecedent.getVariable().equals(problem.getVariable())) {
                    Log.debug("   ➤ Correspondance trouvée avec la variable de l'antécédent : " + antecedent.getVariable().getName());
    
                    Optional<LinguisticValue> valueFound = antecedent.getVariable().findLinguisticValue(antecedent.getLinguisticValueName());
    
                    if (valueFound.isPresent()) {
                        LinguisticValue value = valueFound.get();
                        Log.debug("   ➤ Valeur linguistique trouvée : " + value.getName());
    
                        localDegree = value.computeMembershipValue(problem.getValue());
                        Log.debug("   ➤ Degré d'adhésion calculé : " + localDegree);
                        break; // On sort de la boucle dès qu'on a un match
                    } else {
                        Log.warning("   ⚠ Valeur linguistique introuvable pour : " + antecedent.getLinguisticValueName());
                    }
                } else {
                    Log.debug("   ❌ Pas de correspondance avec la variable de l'antécédent: " + antecedent.getVariable().getName() + " != " + problem.getVariable().getName());
                }
            }
    
            Log.debug("-> Degré d'adhésion final pour cet antécédent : " + localDegree);
    
            // TODO - [NME] - Identifier ce bug par rapport au livre...

            if (localDegree == 0.0) {
                Log.warning("⚠ Degré d'adhésion nul, la règle ne s'applique pas.");
                return null;
            }
            degree.set(Math.min(degree.get(), localDegree));
        }
    
        Log.info("=== Application du conséquent ===");
        Log.info("   ➤ Variable du conséquent : " + consequent.getVariable());
        Log.info("   ➤ Nom de la valeur linguistique attendue : " + consequent.getLinguisticValueName());
    
        return consequent.getVariable()
                .findLinguisticValue(consequent.getLinguisticValueName())
                .map(linguisticValue -> {
                    Log.info("   ✅ Valeur linguistique trouvée : " + linguisticValue.getName());
                    Log.info("   ✅ Application du conséquent avec degré d'adhésion final : " + degree.get());
    
                    return linguisticValue.getFuzzySet().multiply(degree.get());
                })
                .orElseGet(() -> {
                    Log.error("   ❌ Impossible de trouver la valeur linguistique pour le conséquent.");
                    return null;
                });
    }
    
    public static FuzzyRule parseString(String ruleAsString, FuzzyController controller) {
        Log.info("Analyse de la règle : " + ruleAsString);
        List<FuzzyExpression> antecedents = new ArrayList<>();

        String[] ruleParts = ruleAsString.trim().toUpperCase().split(" THEN ");
        if (ruleParts.length != 2) {
            Log.error("Format de règle invalide.");
            throw new RuntimeException("Format de règle invalide. Attendu 'IF ... THEN ...'");
        }

        String[] antecedentsAsString = ruleParts[0].replaceFirst("^IF ", "").trim().split(" AND ");
        for (String expression : antecedentsAsString) {
            String[] parts = expression.trim().split(" IS ");
            if (parts.length != 2) {
                Log.error("Format d'antécédent invalide : " + expression);
                throw new RuntimeException("Format d'antécédent invalide : " + expression);
            }
            LinguisticVariable variable = controller.findVariableByName(parts[0])
                    .orElseThrow(() -> new IllegalArgumentException("Variable inconnue : " + parts[0]));
            antecedents.add(new FuzzyExpression(variable, parts[1]));
            Log.debug("Ajout d'un antécédent : " + expression);
        }

        String[] conclusionParts = ruleParts[1].trim().split(" IS ");
        if (conclusionParts.length != 2) {
            Log.error("Format de conclusion invalide : " + ruleParts[1]);
            throw new RuntimeException("Format de conclusion invalide : " + ruleParts[1]);
        }
        LinguisticVariable outputVariable = controller.findVariableByName(conclusionParts[0])
                .orElseThrow(() -> new RuntimeException("Variable inconnue dans la conclusion : " + conclusionParts[0]));
        FuzzyExpression consequent = new FuzzyExpression(outputVariable, conclusionParts[1]);

        Log.info("Règle floue analysée avec succès : " + ruleAsString);
        return new FuzzyRule(antecedents, consequent);
    }

    @Override
    public String toString() {
        return "FuzzyRule [antecedents=" + antecedents + ", consequent=" + consequent + "]";
    }
}
