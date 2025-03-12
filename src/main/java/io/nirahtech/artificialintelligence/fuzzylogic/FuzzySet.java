package io.nirahtech.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Représente un ensemble flou.
 * 
 * Cette classe permet de créer et de manipuler des ensembles flous, qui sont
 * des ensembles où chaque élément possède un degré d'appartenance entre 0 et 1.
 * Elle permet de définir des opérations classiques sur les ensembles flous telles
 * que l'union, l'intersection, la négation et la multiplication par un facteur.
 * 
 * L'ensemble est représenté par une liste de points (x, y), où x est la valeur
 * et y est le degré d'appartenance associé.
 * 
 * Chaque ensemble flou est défini par un intervalle [min, max] qui détermine les
 * bornes de l'ensemble flou.
 */
public class FuzzySet {
    
    /**
     * Liste des points qui composent l'ensemble flou.
     */
    private final List<Point> points;
    
    /**
     * Valeur minimale de l'ensemble flou.
     */
    private final double min;
    
    /**
     * Valeur maximale de l'ensemble flou.
     */
    private final double max;

    /**
     * Constructeur de la classe FuzzySet.
     * 
     * @param min La valeur minimale de l'ensemble flou.
     * @param max La valeur maximale de l'ensemble flou.
     */
    public FuzzySet(final double min, final double max) {
        this.min = min;
        this.max = max;
        this.points = new ArrayList<>();
    }

    /**
     * Ajoute un point à l'ensemble flou.
     * 
     * @param point Le point à ajouter.
     * @return true si le point a été ajouté, false sinon.
     */
    public boolean add(Point point) {
        boolean isAdded = this.points.add(point);
        if (isAdded) {
            Collections.sort(this.points);
        }
        return isAdded;
    }

    /**
     * Multiplie l'ensemble flou par un facteur donné.
     * 
     * @param multiplier Le facteur de multiplication.
     * @return Un nouvel ensemble flou multiplié.
     */
    public FuzzySet multiply(double multiplier) {
        final FuzzySet newSet = new FuzzySet(this.min, this.max);
        this.points.forEach(point -> newSet.add(point.getX(), point.getY() * multiplier));
        return newSet;
    }

    /**
     * Effectue l'opération d'intersection entre cet ensemble flou et un autre.
     * 
     * @param set L'autre ensemble flou.
     * @return Un nouvel ensemble flou représentant l'intersection.
     */
    public FuzzySet and(FuzzySet set) {
        return merge(this, set, OptimumMethod.MIN);
    }

    /**
     * Effectue l'opération d'union entre cet ensemble flou et un autre.
     * 
     * @param set L'autre ensemble flou.
     * @return Un nouvel ensemble flou représentant l'union.
     */
    public FuzzySet or(FuzzySet set) {
        return merge(this, set, OptimumMethod.MAX);
    }

    /**
     * Effectue l'opération de négation de l'ensemble flou.
     * 
     * @return Un nouvel ensemble flou représentant la négation.
     */
    public FuzzySet not() {
        final FuzzySet newSet = new FuzzySet(this.min, this.max);
        this.points.forEach(point -> newSet.add(point.getX(), 1 - point.getY()));
        return newSet;
    }

    /**
     * Calcule la valeur d'appartenance à l'ensemble flou pour une valeur donnée.
     * 
     * @param value La valeur pour laquelle calculer le degré d'appartenance.
     * @return Le degré d'appartenance à l'ensemble flou.
     */
    public double computeMembershipValue(double value) {
        if (value < this.min || value > this.max || this.points.size() < 2) {
            return 0;
        }
        Point before = this.points.get(0);
        Point after = this.points.get(1);
        int index = 0;
        while (value >= after.getX()) {
            index++;
            before = after;
            after = this.points.get(index);
        }

        if (before.getX() == after.getX()) {
            return before.getY();
        }
        return ((before.getY() - after.getY()) * (after.getX() - value) / (after.getX() - before.getX())
                + after.getY());
    }

    /**
     * Ajoute un point avec des coordonnées x et y à l'ensemble flou.
     * 
     * @param x La coordonnée x du point.
     * @param y La coordonnée y du point.
     * @return true si le point a été ajouté, false sinon.
     */
    public boolean add(double x, double y) {
        return this.points.add(new Point(x, y));
    }

    /**
     * Calcule le barycentre (centre de masse) de l'ensemble flou.
     * 
     * @return Le barycentre de l'ensemble flou.
     */
    public double computeBaryCenter() {
        if (this.points.size() <= 2) {
            return 0;
        } else {
            double weightedArea = 0;
            double totalArea = 0;
            double localArea = 0;

            Point oldPoint = null;
            for (Point point : this.points) {
                if (oldPoint != null) {
                    localArea = point.getY() * (point.getX() - oldPoint.getX());
                    totalArea += localArea;
                    weightedArea += localArea * ((point.getX() - oldPoint.getX()) / 2 + oldPoint.getX());
                } else {
                    // Rectangle
                    localArea = Math.min(point.getY(), oldPoint.getY()) * (point.getX() - oldPoint.getX());
                    totalArea += localArea;
                    weightedArea += localArea * ((point.getX() - oldPoint.getX()) / 2 + oldPoint.getX());

                    // Triangle rectangle
                    localArea = (point.getX() - oldPoint.getX()) * Math.abs(point.getY() - oldPoint.getY()) / 2;
                    totalArea += localArea;

                    if (point.getY() > oldPoint.getY()) {
                        // Barycentre à 1/3 coté point
                        weightedArea += localArea * (2.0 / 3.0 * (point.getX() - oldPoint.getX()) + oldPoint.getX());
                    } else {
                        // Barycentre à 1/3 coté old point
                        weightedArea += localArea * (1.0 / 3.0 * (point.getX() - oldPoint.getX()) + oldPoint.getX());
                    }
                }
                oldPoint = point;
            }
            return weightedArea / totalArea;
        }
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((points == null) ? 0 : points.hashCode());
        long temp;
        temp = Double.doubleToLongBits(min);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(max);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;
        FuzzySet other = (FuzzySet) obj;
        if (points == null) {
            if (other.points != null)
                return false;
        } else if (!points.equals(other.points))
            return false;
        if (Double.doubleToLongBits(min) != Double.doubleToLongBits(other.min))
            return false;
        if (Double.doubleToLongBits(max) != Double.doubleToLongBits(other.max))
            return false;
        return true;
    }

    /**
     * Effectue une opération d'optimum entre deux valeurs selon le type spécifié.
     * 
     * @param value1 La première valeur.
     * @param value2 La deuxième valeur.
     * @param method La méthode d'optimum (MIN ou MAX).
     * @return La valeur optimale.
     */
    private static double optimum(double value1, double value2, OptimumMethod method) {
        switch (method) {
            case MIN:
                return Math.min(value1, value2);
            case MAX:
                return Math.max(value1, value2);
            default:
                return 0;
        }
    }

    /**
     * Fusionne deux ensembles flous selon une méthode d'optimum (MIN ou MAX).
     * 
     * @param set1 Le premier ensemble flou.
     * @param set2 Le deuxième ensemble flou.
     * @param method La méthode d'optimum (MIN ou MAX).
     * @return Un nouvel ensemble flou représentant la fusion des deux ensembles.
     */
    private static FuzzySet merge(FuzzySet set1, FuzzySet set2, OptimumMethod method) {
        final FuzzySet newSet = new FuzzySet(Math.min(set1.min, set2.min), Math.max(set1.max, set2.max));

        final Iterator<Point> iterator1 = set1.points.iterator();
        Point pointInSet1 = iterator1.next();
        Point oldPointInSet1 = pointInSet1;

        final Iterator<Point> iterator2 = set2.points.iterator();
        Point pointInSet2 = iterator2.next();

        int oldRelativePostion = 0;
        int newRelativePostion = (int) (Math.signum(pointInSet1.getY() - pointInSet2.getY()));

        boolean isSet1Finiched = false;
        boolean isSet2Finiched = false;

        while ((!isSet1Finiched) && (!isSet2Finiched)) {
            double x1 = pointInSet1.getX();
            double y1 = pointInSet1.getY();
            double x2 = pointInSet2.getX();
            double y2 = pointInSet2.getY();

            oldRelativePostion = newRelativePostion;
            newRelativePostion = (int) (Math.signum(y1 - y2));

            if ((oldRelativePostion != newRelativePostion) && (oldRelativePostion != 0) && (newRelativePostion != 0)) {
                double x = (x1 == x2 ? oldPointInSet1.getX() : Math.min(x1, x2));
                double xPrime = Math.max(x1, x2);

                double slope1 = set1.computeMembershipValue(xPrime) - set1.computeMembershipValue(x) / (xPrime - x);
                double slope2 = set2.computeMembershipValue(xPrime) - set2.computeMembershipValue(x) / (xPrime - x);

                double delta = 0;
                if ((slope2 - slope1) != 0) {
                    delta = set2.computeMembershipValue(x) - set1.computeMembershipValue(x) / (slope1 - slope2);
                }

                double newX = x + delta;
                newSet.add(newX, set1.computeMembershipValue(newX));

                if (x1 < x2) {
                    oldPointInSet1 = pointInSet1;
                    if (iterator1.hasNext()) {
                        pointInSet1 = iterator1.next();
                    } else {
                        isSet1Finiched = true;
                        pointInSet1 = null;
                    }
                } else if (x1 > x2) {
                    if (iterator2.hasNext()) {
                        pointInSet2 = iterator2.next();
                    } else {
                        isSet2Finiched = true;
                        pointInSet2 = null;
                    }
                }
            } else if (x1 == x2) {
                newSet.add(x1, optimum(y1, y2, method));
                if (iterator1.hasNext()) {
                    oldPointInSet1 = pointInSet1;
                    pointInSet1 = iterator1.next();
                } else {
                    isSet1Finiched = true;
                    pointInSet1 = null;
                }
                if (iterator2.hasNext()) {
                    pointInSet2 = iterator2.next();
                } else {
                    isSet2Finiched = true;
                    pointInSet2 = null;
                }
            } else if (x1 < x2) {
                newSet.add(x1, optimum(y1, set2.computeMembershipValue(x1), method));
                if (iterator1.hasNext()) {
                    oldPointInSet1 = pointInSet1;
                    pointInSet1 = iterator1.next();
                } else {
                    isSet1Finiched = true;
                    pointInSet1 = null;
                }
            } else {
                newSet.add(x2, optimum(set1.computeMembershipValue(x2), y2, method));
                if (iterator2.hasNext()) {
                    pointInSet2 = iterator2.next();
                } else {
                    isSet2Finiched = true;
                    pointInSet2 = null;
                }
            }
        }
        if (!isSet1Finiched) {
            while (iterator1.hasNext()) {
                pointInSet1 = iterator1.next();
                newSet.add(pointInSet1.getX(), pointInSet1.getY());
            }
        }
        if (!isSet2Finiched) {
            while (iterator2.hasNext()) {
                pointInSet2 = iterator2.next();
                newSet.add(pointInSet2.getX(), pointInSet2.getY());
            }
        }
        return newSet;
    }
}
