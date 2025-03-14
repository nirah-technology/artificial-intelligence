package io.nirahtech.fragments.artificialintelligence.multiagents;

/**
 * Interface représentant l'environnement dans lequel les agents évoluent.
 * L'environnement est un composant central qui gère les interactions entre les agents et permet leur évolution.
 * 
 * Dans un cadre générique, cette interface définit les comportements de l'environnement, 
 * qui peut inclure des ressources, des règles logiques ou physiques, ainsi que des mécanismes de communication
 * et de coordination entre les agents. L'environnement est responsable de la gestion des changements d'état
 * des agents et de l'actualisation de leur statut en fonction de l'évolution de l'environnement.
 *
 * L'environnement doit être suffisamment flexible pour pouvoir s'adapter à divers types d'applications.
 * Par exemple, il peut s'agir d'un environnement :
 * <ul>
 *     <li>De jeu vidéo, où des agents interagissent pour atteindre des objectifs</li>
 *     <li>Physique, pour la simulation de robots ou d'entités physiques</li>
 *     <li>Economique, pour un modèle basé sur des acteurs économiques interagissant selon des règles de marché</li>
 * </ul>
 *
 * Cette interface définit les méthodes essentielles que l'environnement doit offrir pour interagir avec les agents.
 * Elle peut être étendue pour des cas d'utilisation spécifiques dans différents contextes de simulation multi-agent.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface Environment {

    /**
     * Met à jour l'état de l'environnement. 
     * Cette méthode est utilisée pour gérer l'évolution de l'environnement à chaque itération du cycle de simulation.
     * Elle peut inclure des changements d'état des ressources, des règles, des conditions de l'environnement, etc.
     * Elle peut aussi entraîner des mises à jour des agents en fonction des changements dans l'environnement.
     */
    void update();

    /**
     * Ajoute un agent à l'environnement.
     * Cette méthode permet d'enregistrer un nouvel agent dans l'environnement, le rendant ainsi capable d'interagir
     * avec l'environnement et avec les autres agents.
     *
     * @param agent L'agent à ajouter à l'environnement. L'agent doit être une instance de la classe qui implémente 
     *              l'interface {@link Agent}.
     */
    void addAgent(Agent agent);

    /**
     * Supprime un agent de l'environnement.
     * Cette méthode permet de retirer un agent de l'environnement, ce qui signifie que l'agent n'a plus la capacité
     * d'interagir avec l'environnement ni avec les autres agents.
     *
     * @param agent L'agent à supprimer de l'environnement. Cette méthode supprimera l'agent passé en paramètre 
     *              de la liste des agents actifs dans l'environnement.
     */
    void removeAgent(Agent agent);

    /**
     * Notifie tous les agents présents dans l'environnement des changements qui ont eu lieu.
     * Cette méthode est utilisée pour propager des informations ou des mises à jour de l'environnement à tous les agents.
     * Elle peut être utilisée pour notifier les agents d'une modification dans l'état des ressources, des règles,
     * ou tout autre facteur influençant leur comportement.
     */
    void notifyAgents();
}
