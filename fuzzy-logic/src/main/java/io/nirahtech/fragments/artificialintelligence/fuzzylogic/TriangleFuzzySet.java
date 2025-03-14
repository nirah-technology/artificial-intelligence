package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * Classe représentant un ensemble flou particulier sous la forme d'un triangle.
 * Un ensemble flou en forme de triangle est défini par une base et un sommet, où la valeur d'appartenance
 * augmente linéairement jusqu'au sommet, puis redescend linéairement jusqu'à la fin de la base. La forme de l'ensemble flou est la suivante :
 * 
 * <pre>
 * *         
 * *        /\ 
 * *       /  \
 * *______/    \_________
 * ***********************
 * </pre>
 * 
 * Cette classe hérite de la classe {@link FuzzySet} et représente un ensemble flou en forme de triangle, 
 * où le sommet est à une valeur d'appartenance de 1 et les bases gauche et droite sont à une valeur d'appartenance de 0.
 * 
 * <p>Le constructeur de cette classe prend en paramètre les valeurs de l'intervalle flou et les positions des différentes
 * sections du triangle : les bases (début et fin) et le sommet. Ces valeurs permettent de créer un ensemble flou
 * qui est un triangle symétrique ou asymétrique, selon les valeurs fournies.</p>
 * 
 * @see FuzzySet
 */
public final class TriangleFuzzySet extends FuzzySet {
    
    /**
     * Constructeur pour créer un ensemble flou en forme de triangle.
     * Ce constructeur initialise l'ensemble flou en ajoutant les points nécessaires pour former la
     * représentation du triangle. Les coordonnées des points sont ajoutées dans l'ordre suivant :
     * - Un point à l'extrémité gauche avec une valeur d'appartenance de 0
     * - Un point au début de la base gauche avec une valeur d'appartenance de 0
     * - Un point au sommet du triangle avec une valeur d'appartenance de 1
     * - Un point à la fin de la base droite avec une valeur d'appartenance de 0
     * - Un point à l'extrémité droite avec une valeur d'appartenance de 0
     * 
     * @param min La valeur minimale de l'intervalle de l'ensemble flou
     * @param max La valeur maximale de l'intervalle de l'ensemble flou
     * @param debutBase La valeur x correspondant au début de la base gauche
     * @param sommet La valeur x correspondant au sommet du triangle (point à l'appartenance maximale)
     * @param finBase La valeur x correspondant à la fin de la base droite
     */
    public TriangleFuzzySet(double min, double max, double debutBase, double sommet, double finBase) {
        super(min, max);
        // Ajouter les points pour former un triangle
        add(new Point(min, 0));            // Point de départ avec degré d'appartenance 0
        add(new Point(debutBase, 0));      // Point de début de la base gauche avec degré d'appartenance 0
        add(new Point(sommet, 1));        // Point au sommet du triangle avec degré d'appartenance 1
        add(new Point(finBase, 0));       // Point de fin de la base droite avec degré d'appartenance 0
        add(new Point(max, 0));           // Point de fin avec degré d'appartenance 0
    }
}
