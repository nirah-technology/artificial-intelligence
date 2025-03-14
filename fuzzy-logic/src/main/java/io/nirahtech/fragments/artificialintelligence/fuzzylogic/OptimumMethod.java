package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * L'énumération <code>OptimumMethod</code> définit les méthodes possibles pour calculer l'optimum
 * dans le cadre de l'évaluation d'un système flou.
 * <p>
 * Cette énumération offre deux méthodes pour déterminer l'optimum :
 * - <code>MIN</code> : La méthode qui sélectionne la value minimale comme optimum.
 * - <code>MAX</code> : La méthode qui sélectionne la value maximale comme optimum.
 * </p>
 * 
 * Ces méthodes sont couramment utilisées dans les systèmes flous pour combiner des values
 * ou effectuer des calculs d'agrégation en fonction des règles définies dans le système.
 * 
 * @author Nicolas
 * @version 1.0
 * @since 2025-03-12
 */
public enum OptimumMethod {
    /**
     * Méthode qui sélectionne la value minimale comme optimum.
     * Cette méthode est souvent utilisée dans des contextes où l'on souhaite obtenir
     * le minimum de toutes les values prises en compte dans un système flou.
     */
    MIN,

    /**
     * Méthode qui sélectionne la value maximale comme optimum.
     * Cette méthode est souvent utilisée dans des contextes où l'on souhaite obtenir
     * le maximum de toutes les values prises en compte dans un système flou.
     */
    MAX;
}
