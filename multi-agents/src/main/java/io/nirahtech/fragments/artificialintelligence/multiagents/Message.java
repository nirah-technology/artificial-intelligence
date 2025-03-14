package io.nirahtech.fragments.artificialintelligence.multiagents;

/**
 * Interface représentant un message échangé entre deux agents dans un système multi-agent.
 * Un message est un moyen de communication entre les agents, permettant l'échange d'informations ou l'exécution
 * d'actions spécifiques dans l'environnement. Cette interface définit les composants de base nécessaires pour
 * la communication entre agents, incluant l'expéditeur, le récepteur et le contenu du message.
 * 
 * Les agents peuvent utiliser cette interface pour envoyer des messages via différents mécanismes :
 * <ul>
 *     <li><strong>Message passing</strong> : Les agents envoient des messages à d'autres agents pour échanger des informations, 
 *         poser des questions, ou demander de l'aide.</li>
 *     <li><strong>Partage de ressources</strong> : Les agents peuvent coordonner et partager des ressources en fonction des besoins 
 *         et des capacités définis dans l'environnement.</li>
 *     <li><strong>Protocoles de communication</strong> : Des règles peuvent être définies pour organiser comment les agents communiquent 
 *         (par exemple, une négociation, coopération ou compétition).</li>
 * </ul>
 * 
 * Cette interface peut être étendue pour inclure des mécanismes spécifiques, tels que des priorités de message, des 
 * confirmations de réception, ou des délais de réponse, en fonction des besoins du système multi-agent.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface Message {

    /**
     * Récupère l'agent qui a envoyé le message.
     * 
     * @return L'agent qui a émis le message.
     */
    Agent getSender();

    /**
     * Récupère l'agent destinataire du message.
     * 
     * @return L'agent qui doit recevoir le message.
     */
    Agent getReceiver();

    /**
     * Récupère le contenu du message.
     * 
     * @return Le contenu du message sous forme de chaîne de caractères.
     *         Le contenu peut contenir des informations à transmettre entre agents.
     */
    String getContent();
}
