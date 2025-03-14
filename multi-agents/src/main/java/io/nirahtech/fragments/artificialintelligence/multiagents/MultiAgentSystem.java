package io.nirahtech.fragments.artificialintelligence.multiagents;

import java.util.ArrayList;
import java.util.List;

/**
 * Représente un système multi-agent dans lequel plusieurs agents interagissent avec un environnement commun.
 * Cette classe gère l'ajout des agents, leur cycle de vie et la mise à jour de l'environnement.
 * Un système multi-agent est une architecture où des agents autonomes interagissent entre eux, avec l'environnement, 
 * et éventuellement entre eux pour accomplir des tâches complexes de manière collective.
 * 
 * Le système exécute en boucle les actions suivantes pour chaque agent :
 * <ul>
 *     <li><strong>Perception</strong> : L'agent perçoit son environnement.</li>
 *     <li><strong>Réflexion</strong> : L'agent réfléchit sur son état et sur les actions qu'il doit entreprendre.</li>
 *     <li><strong>Action</strong> : L'agent agit sur l'environnement selon la réflexion.</li>
 *     <li><strong>Communication</strong> : L'agent échange des informations avec les autres agents.</li>
 * </ul>
 * L'environnement est mis à jour à chaque itération pour refléter les changements induits par les actions des agents.
 * 
 * Cette classe sert de base pour simuler et gérer les interactions complexes entre plusieurs agents autonomes
 * dans différents types d'applications, comme des jeux vidéo, des simulations économiques, ou des systèmes de robots
 * autonomes.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class MultiAgentSystem {

    // Liste des agents présents dans le système multi-agent
    private final List<Agent> agents;

    // Environnement commun dans lequel les agents évoluent et interagissent
    private final Environment environment;

    /**
     * Constructeur du système multi-agent.
     * 
     * @param environment L'environnement dans lequel les agents vont évoluer et interagir.
     *                    Cet environnement est partagé par tous les agents du système.
     */
    public MultiAgentSystem(Environment environment) {
        this.environment = environment;
        this.agents = new ArrayList<>();
    }

    /**
     * Ajoute un agent au système multi-agent.
     * L'agent sera ajouté à la liste des agents du système et sera enregistré dans l'environnement.
     * 
     * @param agent L'agent à ajouter au système.
     */
    public void addAgent(Agent agent) {
        this.agents.add(agent);
        this.environment.addAgent(agent);
    }

    /**
     * Démarre le cycle de vie du système multi-agent.
     * À chaque itération, pour chaque agent :
     * <ul>
     *     <li>L'agent perçoit son environnement.</li>
     *     <li>L'agent réfléchit sur ses actions.</li>
     *     <li>L'agent agit sur l'environnement.</li>
     *     <li>L'agent communique avec les autres agents du système.</li>
     * </ul>
     * Ensuite, l'environnement est mis à jour pour refléter les changements issus des actions des agents.
     * Ce processus se répète indéfiniment (ou jusqu'à ce que le système soit arrêté).
     */
    public void run() {
        while (true) {
            // Pour chaque agent du système
            for (Agent agent : agents) {
                // L'agent perçoit son environnement
                agent.perceive(environment);
                // L'agent réfléchit sur les actions qu'il doit entreprendre
                agent.think();
                // L'agent agit sur l'environnement en fonction de sa réflexion
                agent.act(environment);
                // L'agent communique avec tous les autres agents
                this.agents.stream()
                        .filter(other -> !agent.equals(other)) // On filtre l'agent lui-même
                        .forEach(agent::communicate); // L'agent communique avec les autres agents
            }
            // Mise à jour de l'environnement après chaque itération
            environment.update();
        }
    }
}
