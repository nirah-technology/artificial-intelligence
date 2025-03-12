package io.nirahtech.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import io.nirahtech.artificialintelligence.utils.Log;

/**
 * La classe <code>LinguisticVariable</code> représente une variable linguistique utilisée dans un système flou. 
 * Une variable linguistique est une variable dont les valeurs possibles sont des valeurs linguistiques, 
 * associées à des ensembles flous, représentant des concepts flous (par exemple : "température", "vitesse", etc.).
 * <p>
 * Une variable linguistique est définie par un nom et une plage de valeurs, et elle contient une liste de valeurs 
 * linguistiques qui sont associées à des ensembles flous décrivant les concepts auxquels elles se réfèrent.
 * </p>
 * 
 * @author [Votre Nom]
 * @version 1.0
 * @since 2025-03-12
 */
public class LinguisticVariable {
    private final String name;
    private final List<LinguisticValue> linguisticValues;
    private final double min;
    private final double max;

    /**
     * Crée une nouvelle variable linguistique avec un nom et une plage de valeurs.
     * <p>
     * Ce constructeur permet de définir le nom de la variable ainsi que ses bornes minimale et maximale,
     * représentant la plage de valeurs possibles pour cette variable.
     * </p>
     * 
     * @param name Le nom de la variable linguistique (par exemple, "température").
     * @param min La valeur minimale de la plage.
     * @param max La valeur maximale de la plage.
     * @throws IllegalArgumentException si <code>min</code> est supérieur à <code>max</code>.
     */
    public LinguisticVariable(String name, double min, double max) {
        if (min > max) {
            throw new IllegalArgumentException("La valeur minimale ne peut pas être supérieure à la valeur maximale.");
        }
        this.name = name;
        this.min = min;
        this.max = max;
        this.linguisticValues = new ArrayList<>();
    }

    /**
     * Récupère le nom de la variable linguistique.
     * <p>
     * Cette méthode permet d'obtenir le nom de la variable linguistique, qui représente généralement un concept 
     * mesuré ou observé, tel que "température", "vitesse", etc.
     * </p>
     * 
     * @return Le nom de la variable linguistique.
     */
    public String getName() {
        return name;
    }

    /**
     * Récupère la valeur minimale de la plage de la variable linguistique.
     * <p>
     * Cette méthode permet d'obtenir la valeur minimale de la plage de valeurs possibles pour cette variable linguistique.
     * </p>
     * 
     * @return La valeur minimale de la plage.
     */
    public double getMin() {
        return min;
    }

    /**
     * Récupère la valeur maximale de la plage de la variable linguistique.
     * <p>
     * Cette méthode permet d'obtenir la valeur maximale de la plage de valeurs possibles pour cette variable linguistique.
     * </p>
     * 
     * @return La valeur maximale de la plage.
     */
    public double getMax() {
        return max;
    }

    /**
     * Ajoute une nouvelle valeur linguistique à la variable linguistique.
     * <p>
     * Cette méthode permet d'ajouter une nouvelle valeur linguistique à la liste des valeurs linguistiques associées 
     * à cette variable. Chaque valeur linguistique est constituée d'un nom et d'un ensemble flou.
     * </p>
     * 
     * @param name Le nom de la nouvelle valeur linguistique.
     * @param fuzzySet L'ensemble flou associé à la nouvelle valeur linguistique.
     * @throws IllegalArgumentException si le nom ou l'ensemble flou est null.
     */
    public void add(String name, FuzzySet fuzzySet) {
        if (name == null || fuzzySet == null) {
            throw new IllegalArgumentException("Le nom et l'ensemble flou ne peuvent pas être null.");
        }
        linguisticValues.add(new LinguisticValue(name, fuzzySet));
    }

    /**
     * Ajoute une valeur linguistique à la variable linguistique.
     * <p>
     * Cette méthode permet d'ajouter directement une valeur linguistique à la liste des valeurs linguistiques 
     * associées à cette variable.
     * </p>
     * 
     * @param linguisticValue La valeur linguistique à ajouter.
     * @throws IllegalArgumentException si la valeur linguistique est null.
     */
    public void add(LinguisticValue linguisticValue) {
        if (linguisticValue == null) {
            throw new IllegalArgumentException("La valeur linguistique ne peut pas être null.");
        }
        linguisticValues.add(linguisticValue);
    }

    /**
     * Récupère la liste de toutes les valeurs linguistiques associées à la variable linguistique.
     * <p>
     * Cette méthode permet d'obtenir la liste de toutes les valeurs linguistiques définies pour cette variable 
     * linguistique.
     * </p>
     * 
     * @return La liste des valeurs linguistiques associées à la variable linguistique.
     */
    public List<LinguisticValue> getLinguisticValues() {
        return linguisticValues;
    }

    /**
     * Efface toutes les valeurs linguistiques associées à la variable linguistique.
     * <p>
     * Cette méthode permet de vider la liste des valeurs linguistiques de la variable, permettant ainsi de réinitialiser 
     * la variable linguistique.
     * </p>
     */
    public void clear() {
        linguisticValues.clear();
    }

    /**
     * Recherche une valeur linguistique par son nom.
     * <p>
     * Cette méthode permet de rechercher une valeur linguistique spécifique par son nom dans la liste des valeurs linguistiques. 
     * Si la valeur linguistique est trouvée, elle est retournée, sinon une valeur vide est renvoyée.
     * </p>
     * 
     * @param name Le nom de la valeur linguistique à rechercher.
     * @return Un <code>Optional</code> contenant la valeur linguistique si elle est trouvée, sinon une valeur vide.
     */
    public Optional<LinguisticValue> findLinguisticValue(String name) {
        Log.info("Nom à rechercher : " + name);
        return linguisticValues.stream().filter(value -> value.getName().equalsIgnoreCase(name)).findFirst();
    }

    @Override
    public String toString() {
        return "LinguisticVariable [name=" + name + ", linguisticValues=" + linguisticValues + ", min=" + min + ", max="
                + max + "]";
    }

    
}
