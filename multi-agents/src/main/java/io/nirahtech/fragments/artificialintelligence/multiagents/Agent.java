package io.nirahtech.fragments.artificialintelligence.multiagents;

/**
 * Interface représentant un agent autonome dans un système multi-agent.
 * Un agent est une entité qui prend des décisions en fonction de son environnement et de ses objectifs. 
 * L'agent perçoit son environnement, prend des décisions basées sur cette perception, 
 * agit sur son environnement, et peut communiquer avec d'autres agents.
 *
 * Dans ce cadre générique, les agents possèdent des propriétés telles que :
 * <ul>
 *     <li>Un identifiant unique pour les différencier</li>
 *     <li>Un état interne, par exemple, des croyances, des désirs et des intentions</li>
 *     <li>Des capteurs qui lui permettent de percevoir l'état de son environnement</li>
 *     <li>Des effecteurs qui lui permettent d'agir sur son environnement</li>
 * </ul>
 *
 * Les comportements de l'agent incluent les actions suivantes :
 * <ul>
 *     <li>Percevoir son environnement pour recueillir des informations</li>
 *     <li>Raisonnement ou prise de décision pour définir quelle action entreprendre</li>
 *     <li>Agir sur l'environnement pour réaliser les actions décidées</li>
 *     <li>Communiquer avec d'autres agents pour échanger des informations ou coordonner des actions</li>
 * </ul>
 *
 * Cette interface fournit les méthodes de base que tout agent devrait implémenter. 
 * Elle peut être étendue pour définir des comportements plus spécifiques ou complexes.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface Agent {

    /**
     * Permet à l'agent de percevoir son environnement. 
     * Cette méthode doit être implémentée de manière à ce que l'agent collecte des informations 
     * pertinentes sur son environnement, ce qui influencera ses actions futures.
     *
     * @param environment L'environnement dans lequel l'agent évolue. L'agent utilise cet environnement
     * pour recueillir des informations à travers ses capteurs.
     */
    void perceive(Environment environment);

    /**
     * Permet à l'agent d'agir sur son environnement en fonction de sa perception et de son raisonnement. 
     * Cette méthode définit l'action que l'agent va entreprendre, que ce soit une modification de son état interne,
     * une interaction avec d'autres agents, ou une modification de l'environnement.
     *
     * @param environment L'environnement dans lequel l'agent agit. Cette méthode peut entraîner des changements
     * dans l'environnement ou dans l'état de l'agent lui-même.
     */
    void act(Environment environment);

    /**
     * Permet à l'agent de communiquer avec un autre agent. 
     * Cette méthode définit la façon dont l'agent échange des informations avec d'autres agents dans le système multi-agent. 
     * Cela peut inclure l'envoi de messages, la négociation ou la coopération.
     *
     * @param otherAgent L'autre agent avec lequel la communication doit avoir lieu. L'agent peut envoyer 
     * des messages ou partager des informations pertinentes avec cet agent.
     */
    void communicate(Agent otherAgent);

    /**
     * Permet à l'agent de réfléchir ou de raisonner sur ses actions à entreprendre. 
     * Cette méthode est utilisée pour prendre des décisions basées sur la perception de l'environnement et les objectifs
     * internes de l'agent (croyances, désirs, intentions, etc.). L'agent peut par exemple déterminer quel objectif
     * atteindre en fonction des données disponibles.
     */
    void think();
}
