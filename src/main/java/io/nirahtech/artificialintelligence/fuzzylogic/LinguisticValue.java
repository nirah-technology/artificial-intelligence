package io.nirahtech.artificialintelligence.fuzzylogic;

/**
 * La classe <code>LinguisticValue</code> représente une valeur linguistique associée à un ensemble flou. 
 * Une valeur linguistique est utilisée dans les systèmes flous pour représenter un concept ou une étiquette 
 * (par exemple, "grand", "petit", "moyenne") qui est associé à un ensemble flou décrivant le degré d'appartenance 
 * à ce concept.
 * <p>
 * Cette classe permet de lier un nom à un ensemble flou, et de calculer la valeur d'appartenance d'une valeur crisp 
 * (valeur précise) à cet ensemble flou.
 * </p>
 * 
 * @author [Votre Nom]
 * @version 1.0
 * @since 2025-03-12
 */
public class LinguisticValue {
    private final String name;
    private final FuzzySet fuzzySet;

    /**
     * Crée une nouvelle valeur linguistique avec un nom et un ensemble flou associé.
     * <p>
     * Ce constructeur permet de créer un objet représentant une valeur linguistique avec son nom 
     * et l'ensemble flou qui définit son comportement en termes de degré d'appartenance.
     * </p>
     * 
     * @param name Le nom de la valeur linguistique (par exemple, "haut", "bas", "moyenne").
     * @param fuzzySet L'ensemble flou associé à cette valeur linguistique.
     * @throws IllegalArgumentException si <code>name</code> ou <code>fuzzySet</code> est null.
     */
    public LinguisticValue(String name, FuzzySet fuzzySet) {
        if (name == null || fuzzySet == null) {
            throw new IllegalArgumentException("Le nom et l'ensemble flou ne peuvent pas être null.");
        }
        this.name = name;
        this.fuzzySet = fuzzySet;
    }

    /**
     * Récupère le nom de la valeur linguistique.
     * <p>
     * Cette méthode permet d'obtenir le nom associé à la valeur linguistique, 
     * qui représente un concept comme "haut", "bas", "moyenne", etc.
     * </p>
     * 
     * @return Le nom de la valeur linguistique.
     */
    public String getName() {
        return name;
    }

    /**
     * Récupère l'ensemble flou associé à la valeur linguistique.
     * <p>
     * Cette méthode permet d'obtenir l'ensemble flou qui définit le degré d'appartenance 
     * de la valeur crisp à cette valeur linguistique.
     * </p>
     * 
     * @return L'ensemble flou associé à la valeur linguistique.
     */
    public FuzzySet getFuzzySet() {
        return fuzzySet;
    }

    /**
     * Calcule la valeur d'appartenance de la valeur crisp à l'ensemble flou associé.
     * <p>
     * Cette méthode permet de calculer le degré d'appartenance d'une valeur précise (crisp) 
     * à l'ensemble flou associé à cette valeur linguistique, ce qui permet de savoir dans quelle mesure 
     * la valeur crisp fait partie du concept représenté par cette valeur linguistique.
     * </p>
     * 
     * @param crispValue La valeur crisp (précise) pour laquelle on souhaite calculer le degré d'appartenance.
     * @return Le degré d'appartenance de <code>crispValue</code> à l'ensemble flou associé.
     * @throws IllegalArgumentException si <code>crispValue</code> est en dehors des bornes de l'ensemble flou.
     */
    public double computeMembershipValue(double crispValue) {
        return fuzzySet.computeMembershipValue(crispValue);
    }

    @Override
    public String toString() {
        return "LinguisticValue [name=" + name + ", fuzzySet=" + fuzzySet + "]";
    }

    
}
