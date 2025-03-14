package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;

/**
 * Classe représentant un ensemble flou, constitué de points avec des valeurs d'appartenance.
 * Elle permet de gérer, manipuler et effectuer des opérations sur des ensembles flous
 * tels que la négation, l'AND, l'OR, ainsi que le calcul du barycentre et du degré d'appartenance.
 * 
 * Les ensembles flous sont caractérisés par une gamme de valeurs de x et leurs 
 * valeurs d'appartenance associées (y), et peuvent être utilisés dans des systèmes 
 * de logique floue pour la prise de décision ou la représentation de l'incertitude.
 */
class FuzzySet {

    /**
     * Liste des points représentant les éléments de l'ensemble flou.
     * Chaque point a une valeur x (abscisse) et une valeur y (degré d'appartenance).
     */
    protected final List<Point> points;

    /**
     * Valeur minimale de l'intervalle de l'ensemble flou.
     */
    protected final double min;

    /**
     * Valeur maximale de l'intervalle de l'ensemble flou.
     */
    protected final double max;
    
    /**
     * Constructeur de l'ensemble flou.
     * 
     * @param min La valeur minimale de l'intervalle de l'ensemble flou.
     * @param max La valeur maximale de l'intervalle de l'ensemble flou.
     */
    FuzzySet(double min, double max) {
        this.points = new ArrayList<>();
        this.min = min;
        this.max = max;
    }
    
    /**
     * Ajoute un point à l'ensemble flou. Le point est trié automatiquement.
     * 
     * @param point Le point à ajouter à l'ensemble flou.
     */
    void add(Point point) {
        points.add(point);
        Collections.sort(points);
    }

    /**
     * Ajoute un point à l'ensemble flou en spécifiant directement les valeurs x et y.
     * 
     * @param x La valeur x (abscisse) du point à ajouter.
     * @param y La valeur y (degré d'appartenance) du point à ajouter.
     */
    void add(double x, double y) {
        Point point = new Point(x,y);
        add(point);
    }
    
    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(" ");
        sj.add("[" + min + "-" + max + "]:");
        for (Point point : points) {
            sj.add(point.toString());
        }
        return sj.toString();
    }
    
    // Opérateur de comparaison (on compare les chaines résultantes)
    @Override
    public boolean equals(Object pt2) {
        return toString().equals(((Point)pt2).toString());
    }
    
    /**
     * Multiplie chaque valeur d'appartenance (y) de l'ensemble flou par une constante.
     * 
     * @param value La constante par laquelle multiplier les valeurs d'appartenance.
     * @return Un nouvel ensemble flou contenant les points multipliés.
     */
    final FuzzySet multiplay(double value) {
        FuzzySet ens = new FuzzySet(min, max);
        for(Point point : points) {
            ens.add(point.x(), point.y() * value);
        }
        return ens;
    }
    
    /**
     * Effectue l'opération de négation (NOT) sur l'ensemble flou.
     * Cela inverse le degré d'appartenance de chaque point (1 - y).
     * 
     * @return Un nouvel ensemble flou avec les valeurs d'appartenance négatives.
     */
    final FuzzySet not() {
        FuzzySet ens = new FuzzySet(min, max);
        for (Point point : points) {
            ens.add(point.x(), 1 - point.y());
        }
        return ens;
    }
    
    /**
     * Calcule le degré d'appartenance d'une valeur x dans l'ensemble flou.
     * Si la valeur est en dehors de l'intervalle, le degré d'appartenance est 0.
     * Si la valeur correspond à un point, le degré d'appartenance est directement celui du point.
     * Sinon, l'interpolation entre les points est effectuée.
     * 
     * @param value La valeur pour laquelle calculer le degré d'appartenance.
     * @return Le degré d'appartenance de la valeur.
     */
    final double computeMembershipValue(double value) {
        // Cas 1 : à l'extérieur de l'intervalle de l'set flou
        if (value < min || value > max || points.size() < 2) {
            return 0;
        }
        Point beforePoint = points.get(0);
        Point afterPoint = points.get(1);
        int index = 0;
        while(value >= afterPoint.x()) {
            index++;
            beforePoint = afterPoint;
            afterPoint = points.get(index);
        }
        
        if (beforePoint.x() == value) {
            // Cas 2 : on a un point sur cette value
            return beforePoint.y();
        }
        else {
            // Cas 3 : on applique l'interpolation
            return ((beforePoint.y() - afterPoint.y()) * (afterPoint.x() - value) / (afterPoint.x() - beforePoint.x()) + afterPoint.y());
        }
    }
    
    /**
     * Effectue l'opération logique AND entre deux ensembles flous.
     * Le résultat de chaque point est le minimum des deux valeurs d'appartenance.
     * 
     * @param e2 L'autre ensemble flou à utiliser dans l'opération AND.
     * @return Un nouvel ensemble flou résultant de l'opération AND.
     */
    final FuzzySet and(FuzzySet e2) {
        return merge(this, e2, "Min");
    }
    
    /**
     * Effectue l'opération logique OR entre deux ensembles flous.
     * Le résultat de chaque point est le maximum des deux valeurs d'appartenance.
     * 
     * @param e2 L'autre ensemble flou à utiliser dans l'opération OR.
     * @return Un nouvel ensemble flou résultant de l'opération OR.
     */
    final FuzzySet or(FuzzySet e2) {
        return merge(this, e2, "Max");
    }
    
    /**
     * Calcule le minimum ou le maximum de deux valeurs en fonction de la méthode spécifiée.
     * 
     * @param valeur1 La première valeur à comparer.
     * @param valeur2 La deuxième valeur à comparer.
     * @param methode La méthode à utiliser ("Min" ou "Max").
     * @return Le minimum ou le maximum des deux valeurs.
     */
    private static double optimum(double valeur1, double valeur2, String methode) {
        if (methode.equals("Min")) {
            return Math.min(valeur1, valeur2);
        }
        else {
            return Math.max(valeur1, valeur2);
        }
    }
    
    /**
     * Fusionne deux ensembles flous en fonction de la méthode spécifiée (Min ou Max).
     * 
     * @param e1 Le premier ensemble flou à fusionner.
     * @param e2 Le second ensemble flou à fusionner.
     * @param methode La méthode à utiliser pour la fusion ("Min" ou "Max").
     * @return Un nouvel ensemble flou résultant de la fusion des deux ensembles flous.
     */
    private static FuzzySet merge(FuzzySet e1, FuzzySet e2, String methode) {
        // Création du résultat
        FuzzySet resultat = new FuzzySet(Math.min(e1.min, e2.min), Math.max(e1.max, e2.max));
        
        // On va parcourir les listes via les itérateurs
        Iterator<Point> iterateur1 = e1.points.iterator();
        Point ptEnsemble1 = iterateur1.next();
        Point ancienPtEnsemble1 = ptEnsemble1;
        Iterator<Point> iterateur2 = e2.points.iterator();
        Point ptEnsemble2 = iterateur2.next();
        
        // On calcule la position relative des deux courbes
        int anciennePositionRelative;
        int nouvellePositionRelative = (int) Math.signum(ptEnsemble1.y() - ptEnsemble2.y());
                
        boolean liste1finie = false;
        boolean liste2finie = false;
        // Boucle sur tous les points des deux collections
        while(!liste1finie && !liste2finie) {
            // On récupère les abscisses des points en cours
            double x1 = ptEnsemble1.x();
            double x2 = ptEnsemble2.x();
            
            // Calcul des positions relatives
            anciennePositionRelative = nouvellePositionRelative;
            nouvellePositionRelative = (int) Math.signum(ptEnsemble1.y() - ptEnsemble2.y());
            
            // Les courbes se sont-elles inversées ?
            // Sinon, a-t-on deux ou un seul point à prendre en compte ?
            if (anciennePositionRelative != nouvellePositionRelative && anciennePositionRelative != 0 && nouvellePositionRelative !=0) {
                // On doit calculer le point d'intersection
                double x = (x1 == x2 ? ancienPtEnsemble1.x() : Math.min(x1,x2));
                double xPrime = Math.max(x1, x2);
                
                // Calcul des pentes
                double p1 = e1.computeMembershipValue(xPrime) - e1.computeMembershipValue(x) / (xPrime - x);
                double p2 = e2.computeMembershipValue(xPrime) - e2.computeMembershipValue(x) / (xPrime - x);
                // Calcul du delta
                double delta = 0;
                if ((p2-p1) != 0) {
                    delta = (e2.computeMembershipValue(x) - e1.computeMembershipValue(x)) / (p1 - p2);
                }
                
                // Ajout du point d'intersection au résultat
                resultat.add(x + delta, e1.computeMembershipValue(x + delta));
                
                // On passe au point suivant
                if (x1 < x2) {
                    ancienPtEnsemble1 = ptEnsemble1;
                    if (iterateur1.hasNext()) {
                        ptEnsemble1 = iterateur1.next();
                    }
                    else {
                        liste1finie = true;
                        ptEnsemble1 = null;
                    }
                }
                else if (x1 > x2) {
                    if (iterateur2.hasNext()) {
                        ptEnsemble2 = iterateur2.next();
                    }
                    else {
                        ptEnsemble2 = null;
                        liste2finie = true;
                    }
                }
            }
            else if (x1 == x2) {
                // Deux points à la même abscisse, il suffit de garder le bon
                resultat.add(x1, optimum(ptEnsemble1.y(), ptEnsemble2.y(), methode));
                
                // On passe au point suivant
                if (iterateur1.hasNext()) {
                    ancienPtEnsemble1 = ptEnsemble1;
                    ptEnsemble1 = iterateur1.next();
                }
                else {
                    ptEnsemble1 = null;
                    liste1finie = true;
                }
                if (iterateur2.hasNext()) {
                    ptEnsemble2 = iterateur2.next();
                }
                else {
                    ptEnsemble2 = null;
                    liste2finie = true;
                }
            }
            else if (x1 < x2) {
                // La courbe 1 a un point avant
                // On calcule le degré pour la deuxième et on garde le bon
                resultat.add(x1, optimum(ptEnsemble1.y(), e2.computeMembershipValue(x1), methode));
                // On se décale
                if (iterateur1.hasNext()) {
                    ancienPtEnsemble1 = ptEnsemble1;
                    ptEnsemble1 = iterateur1.next();
                }
                else {
                    ptEnsemble1 = null;
                    liste1finie = true;
                }
            }
            else {
                // Dernier cas, c'est la courbe 2 qui a un point avant
                // On calcule le degré pour la première et on garde le bon
                resultat.add(x2, optimum(e1.computeMembershipValue(x2), ptEnsemble2.y(), methode));
                // On se décale
                if (iterateur2.hasNext()) {
                    ptEnsemble2 = iterateur2.next();
                }
                else {
                    ptEnsemble2 = null;
                    liste2finie = true;
                }
            }
        }
        
        // Ici, au moins une des listes est finie
        // On ajoute les points restants
        if (!liste1finie) {
            while(iterateur1.hasNext()) {
                ptEnsemble1 = iterateur1.next();
                resultat.add(ptEnsemble1.x(), optimum(ptEnsemble1.y(), 0, methode));
            }
        }
        else if (!liste2finie) {
            while(iterateur2.hasNext()) {
                ptEnsemble2 = iterateur2.next();
                resultat.add(ptEnsemble2.x(), optimum(ptEnsemble2.y(), 0, methode));
            }
        }
        
        return resultat;
    }
    
    /**
     * Calcule le barycentre (centre de gravité) de l'ensemble flou.
     * Le barycentre est calculé en tenant compte des aires sous les courbes formées par les points.
     * 
     * @return La position du barycentre de l'ensemble flou.
     */
    final double computeBarycenter() {
        // Si moins de deux points, pas de barycentre
        if (points.size() <= 2) {
            return 0;
        }
        else {
            // Initialisation des aires
            double airePonderee = 0;
            double aireTotale = 0;
            double aireLocale;
            // Parcours de la liste en conservant 2 points
            Point ancienPt = null;
            for(Point point : points) {
                if (ancienPt != null) {
                    // Calcul du barycentre local
                    if (ancienPt.y() == point.y()) {
                        // C'est un rectangle, barycentre au centre
                        aireLocale = point.y() * (point.x() - ancienPt.x());
                        aireTotale += aireLocale;
                        airePonderee += aireLocale * ((point.x() - ancienPt.x()) / 2.0 + ancienPt.x());
                    }
                    else {
                        // C'est un trapèze, qu'on peut décomposer
                        // comme un rectangle avec un triangle rectangle dessus
                        // On sépare les deux formes
                        // Temps 1 : rectangle
                        aireLocale = Math.min(point.y(), ancienPt.y()) * (point.x() - ancienPt.x());
                        aireTotale += aireLocale;
                        airePonderee += aireLocale * ((point.x() - ancienPt.x()) / 2.0 + ancienPt.x());
                        // Temps 2 : triangle rectangle
                        aireLocale = (point.x() - ancienPt.x()) * Math.abs(point.y() - ancienPt.y()) / 2.0;
                        aireTotale += aireLocale;
                        if (point.y() > ancienPt.y()) {
                            // computeBarycenter à 1/3 coté point
                            airePonderee += aireLocale * (2.0/3.0 * (point.x() - ancienPt.x()) + ancienPt.x());
                        }
                        else {
                            // computeBarycenter à 1/3 coté ancienPt
                            airePonderee += aireLocale * (1.0/3.0 * (point.x() - ancienPt.x()) + ancienPt.x());
                        }
                    }
                }
                ancienPt = point;
            }
            // On renvoie la coordonnée du barycentre
            return airePonderee / aireTotale;
        }
    }
}
