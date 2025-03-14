package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * Classe représentant un ensemble flou particulier sous la forme d'un trapèze droit.
 * Un ensemble flou en forme de trapèze droit est défini par un plateau à droite qui commence à zéro
 * et se termine par une pente gauche.
 * La forme de l'ensemble flou est la suivante :
 * 
 * <pre>
 * *         __________
 * *        / 
 * *       /  
 * *______/  
 * ***********************
 * </pre>
 * 
 * Cette classe hérite de la classe {@link FuzzySet} et représente un ensemble flou dont la pente à droite
 * est une transition entre la valeur 1 et 0, et la pente à gauche est une transition entre la valeur 0 et 0.
 * 
 * <p>Le constructeur de cette classe prend en paramètre les valeurs de l'intervalle flou et les coordonnées
 * du plateau bas et haut. Ces valeurs permettent de créer un ensemble flou qui est un trapèze avec un côté droit
 * plat et un côté gauche incliné.</p>
 * 
 * @see FuzzySet
 */
public final class RightTrapeziusFuzzySet extends FuzzySet {
    
    /**
     * Constructeur pour créer un ensemble flou en forme de trapèze droit.
     * Ce constructeur initialise l'ensemble flou en ajoutant les points nécessaires pour former la
     * représentation du trapèze. Les coordonnées des points sont ajoutées dans l'ordre suivant :
     * - Un point à l'extrémité gauche avec une valeur d'appartenance de 0
     * - Un point au début du plateau bas avec une valeur d'appartenance de 0
     * - Un point au début du plateau haut avec une valeur d'appartenance de 1
     * - Un point à l'extrémité droite avec une valeur d'appartenance de 1
     * 
     * @param min La valeur minimale de l'intervalle de l'ensemble flou
     * @param max La valeur maximale de l'intervalle de l'ensemble flou
     * @param finPlateauBas La valeur x correspondant à la fin du plateau inférieur
     * @param debutPlateauHaut La valeur x correspondant au début du plateau supérieur
     */
    public RightTrapeziusFuzzySet(double min, double max, double finPlateauBas, double debutPlateauHaut) {
        super(min, max);
        // Ajouter les points pour former un trapèze droit
        add(new Point(min, 0));                    // Point de départ avec degré d'appartenance 0
        add(new Point(finPlateauBas, 0));          // Point de fin du plateau bas avec degré d'appartenance 0
        add(new Point(debutPlateauHaut, 1));       // Point de début du plateau haut avec degré d'appartenance 1
        add(new Point(max, 1));                   // Point de fin avec degré d'appartenance 1
    }
}
