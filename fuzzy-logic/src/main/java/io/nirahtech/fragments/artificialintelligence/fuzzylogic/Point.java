package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * Enregistrement représentant un point dans un système de coordonnées cartésiennes.
 * 
 * Cette classe est utilisée pour modéliser un point ayant une abscisse (x) et une ordonnée (y) dans un espace de coordonnées.
 * Elle est principalement utilisée dans le cadre des fonctions d'appartenance en logique floue, où chaque point représente
 * une valeur d'appartenance à un ensemble flou.
 * 
 * @param x X
 * @param y Y
 * 
 * @see FuzzySet
 */
public record Point(double x, double y) implements Comparable<Point> {

    /**
     * Méthode permettant de comparer deux points en fonction de leur abscisse (x).
     * 
     * Cette méthode est utilisée pour organiser les points par ordre croissant de leur valeur d'abscisse.
     * Elle permet de trier ou de rechercher des points dans des structures de données triées.
     * 
     * @param t Le point à comparer avec l'instance courante.
     * @return Un entier négatif si l'abscisse de l'instance courante est inférieure à celle du point donné,
     *         zéro si elles sont égales, et un entier positif si elle est supérieure.
     */
    @Override
    public int compareTo(Point t) {
        return Double.compare(x, t.x);
    }
}
