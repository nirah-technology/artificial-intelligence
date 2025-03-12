package io.nirahtech.artificialintelligence.fuzzylogic;

/**
 * La classe <code>Point</code> représente un point dans un espace à deux dimensions (plan XY).
 * Cette classe permet de manipuler des points à travers leurs coordonnées <code>x</code> et <code>y</code>,
 * d'effectuer des calculs de distance entre deux points et d'assurer une gestion correcte des comparaisons,
 * de l'égalité et du hachage.
 * <p>
 * La classe implémente l'interface <code>Comparable</code> pour permettre la comparaison de points,
 * notamment en fonction de leur coordonnée <code>x</code> et, en cas d'égalité, de leur coordonnée <code>y</code>.
 * </p>
 * 
 * <h2>Propriétés</h2>
 * <ul>
 *     <li><code>x</code> : La coordonnée horizontale du point.</li>
 *     <li><code>y</code> : La coordonnée verticale du point.</li>
 * </ul>
 * 
 * <h2>Fonctionnalités</h2>
 * <ul>
 *     <li>Calcul de la distance euclidienne entre deux points.</li>
 *     <li>Comparaison de points en fonction de leurs coordonnées.</li>
 *     <li>Calcul du code de hachage et vérification de l'égalité entre deux points.</li>
 * </ul>
 * 
 * @author [Votre Nom]
 * @version 1.0
 * @since 2025-03-12
 */
public class Point implements Comparable<Point> {
    
    /** La coordonnée horizontale du point. */
    private final double x;
    
    /** La coordonnée verticale du point. */
    private final double y;

    /**
     * Constructeur pour créer un point avec des coordonnées spécifiées.
     * 
     * @param x La coordonnée horizontale du point.
     * @param y La coordonnée verticale du point.
     */
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Calcule la distance euclidienne entre ce point et un autre point.
     * 
     * @param p Le point avec lequel calculer la distance.
     * @return La distance euclidienne entre les deux points.
     */
    public double distance(Point p) {
        return Math.sqrt(Math.pow(this.x - p.x, 2) + Math.pow(this.y - p.y, 2));
    }

    /**
     * Récupère la coordonnée horizontale du point.
     * 
     * @return La coordonnée <code>x</code> du point.
     */
    public double getX() {
        return x;
    }

    /**
     * Récupère la coordonnée verticale du point.
     * 
     * @return La coordonnée <code>y</code> du point.
     */
    public double getY() {
        return y;
    }

    /**
     * Compare ce point avec un autre point. La comparaison se fait d'abord
     * sur la coordonnée <code>x</code>, et si elles sont égales, elle se fait
     * sur la coordonnée <code>y</code>.
     * 
     * @param p Le point avec lequel comparer ce point.
     * @return Un entier négatif, zéro, ou un entier positif selon que ce point
     *         soit respectivement plus petit, égal ou plus grand que le point <code>p</code>.
     */
    @Override
    public int compareTo(Point p) {
        int cmp = Double.compare(this.x, p.x);
        return (cmp != 0) ? cmp : Double.compare(this.y, p.y);
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(x);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(y);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Point other = (Point) obj;
        if (Double.doubleToLongBits(x) != Double.doubleToLongBits(other.x))
            return false;
        if (Double.doubleToLongBits(y) != Double.doubleToLongBits(other.y))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Point [x=" + x + ", y=" + y + "]";
    }
}
