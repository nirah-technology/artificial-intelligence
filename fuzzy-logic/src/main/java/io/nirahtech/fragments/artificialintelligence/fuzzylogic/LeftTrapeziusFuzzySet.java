package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * Classe représentant un ensemble flou particulier sous la forme d'un trapèze gauche.
 * Un ensemble flou en forme de trapèze gauche est défini par un plateau à gauche qui descend jusqu'à zéro
 * et se termine par une pente droite.
 * La forme de l'ensemble flou est la suivante :
 * 
 * <pre>
 * *_____
 * *     \
 * *      \
 * *       \_________
 * ***********************
 * </pre>
 * 
 * Cette classe hérite de la classe {@link FuzzySet} et représente un ensemble flou dont la pente à gauche
 * est une transition entre la valeur 1 et 0, et la pente à droite est une transition entre la valeur 0 et 0.
 * 
 * <p>Le constructeur de cette classe prend en paramètre les valeurs de l'intervalle flou et les coordonnées
 * du plateau à gauche et à droite. Ces valeurs permettent de créer un ensemble flou qui est un trapèze avec
 * un côté gauche plat et un côté droit incliné.</p>
 * 
 * @see FuzzySet
 */
public final class LeftTrapeziusFuzzySet extends FuzzySet {
    
    /**
     * Constructeur pour créer un ensemble flou en forme de trapèze gauche.
     * Ce constructeur initialise l'ensemble flou en ajoutant les points nécessaires pour former la
     * représentation du trapèze. Les coordonnées des points sont ajoutées dans l'ordre suivant :
     * - Un point à l'extrémité gauche avec une valeur d'appartenance de 1
     * - Un point au début du plateau haut avec une valeur d'appartenance de 1
     * - Un point au début du plateau bas avec une valeur d'appartenance de 0
     * - Un point à l'extrémité droite avec une valeur d'appartenance de 0
     * 
     * @param min La valeur minimale de l'intervalle de l'ensemble flou
     * @param max La valeur maximale de l'intervalle de l'ensemble flou
     * @param finPlateauHaut La valeur x correspondant à la fin du plateau supérieur
     * @param debutPlateauBas La valeur x correspondant au début du plateau inférieur
     */
    public LeftTrapeziusFuzzySet(double min, double max, double finPlateauHaut, double debutPlateauBas) {
        super(min, max);
        // Ajouter les points pour former un trapèze gauche
        this.add(new Point(min, 1));                 // Point de départ avec degré d'appartenance 1
        this.add(new Point(finPlateauHaut, 1));      // Point de fin du plateau haut avec degré d'appartenance 1
        this.add(new Point(debutPlateauBas, 0));     // Point de début du plateau bas avec degré d'appartenance 0
        this.add(new Point(max, 0));                 // Point de fin avec degré d'appartenance 0
    }
}
