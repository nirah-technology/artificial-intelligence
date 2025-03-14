package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * Classe représentant un ensemble flou particulier sous la forme d'un trapèze.
 * Un ensemble flou en forme de trapèze est défini par un plateau central et deux pentes : une pente ascendante à gauche
 * et une pente descendante à droite. La forme de l'ensemble flou est la suivante :
 * 
 * <pre>
 * *         ____
 * *        /    \ 
 * *       /      \
 * *______/        \______
 * ***********************
 * </pre>
 * 
 * Cette classe hérite de la classe {@link FuzzySet} et représente un ensemble flou dont les bords sont définis par
 * des transitions linéaires entre 0 et 1.
 * 
 * <p>Le constructeur de cette classe prend en paramètre les valeurs de l'intervalle flou et les positions des différentes
 * sections du trapèze : les bases (début et fin) et les plateaux (début et fin). Ces valeurs permettent de créer un ensemble flou
 * qui est un trapèze symétrique ou asymétrique, selon les valeurs fournies.</p>
 * 
 * @see FuzzySet
 */
public final class TrapeziusFuzzySet extends FuzzySet {
    
    /**
     * Constructeur pour créer un ensemble flou en forme de trapèze.
     * Ce constructeur initialise l'ensemble flou en ajoutant les points nécessaires pour former la
     * représentation du trapèze. Les coordonnées des points sont ajoutées dans l'ordre suivant :
     * - Un point à l'extrémité gauche avec une valeur d'appartenance de 0
     * - Un point au début de la base gauche avec une valeur d'appartenance de 0
     * - Un point au début du plateau gauche avec une valeur d'appartenance de 1
     * - Un point à la fin du plateau droit avec une valeur d'appartenance de 1
     * - Un point à la fin de la base droite avec une valeur d'appartenance de 0
     * - Un point à l'extrémité droite avec une valeur d'appartenance de 0
     * 
     * @param min La valeur minimale de l'intervalle de l'ensemble flou
     * @param max La valeur maximale de l'intervalle de l'ensemble flou
     * @param debutBase La valeur x correspondant au début de la base gauche
     * @param debutPlateau La valeur x correspondant au début du plateau (côté gauche)
     * @param finPlateau La valeur x correspondant à la fin du plateau (côté droit)
     * @param finBase La valeur x correspondant à la fin de la base droite
     */
    public TrapeziusFuzzySet(double min, double max, double debutBase, double debutPlateau, double finPlateau, double finBase) {
        super(min, max);
        // Ajouter les points pour former un trapèze
        add(new Point(min, 0));            // Point de départ avec degré d'appartenance 0
        add(new Point(debutBase, 0));      // Point de début de la base gauche avec degré d'appartenance 0
        add(new Point(debutPlateau, 1));  // Point de début du plateau gauche avec degré d'appartenance 1
        add(new Point(finPlateau, 1));    // Point de fin du plateau droit avec degré d'appartenance 1
        add(new Point(finBase, 0));       // Point de fin de la base droite avec degré d'appartenance 0
        add(new Point(max, 0));           // Point de fin avec degré d'appartenance 0
    }
}
