package fr.ensiie.gelo.bilocal.observer;

/**
 * Interface pour le sujet (Publisher) du patron Publier/Souscrire.
 * 
 * Permet de gérer les abonnements et les notifications
 * pour les annulations d'affectations.
 */
public interface SujetAffectation {

    /**
     * Ajoute un observateur pour recevoir les notifications d'annulation.
     * 
     * @param observateur l'observateur à ajouter
     */
    void ajouterObservateur(ObservateurAffectation observateur);

    /**
     * Retire un observateur de la liste des notifications.
     * 
     * @param observateur l'observateur à retirer
     */
    void retirerObservateur(ObservateurAffectation observateur);

    /**
     * Notifie tous les observateurs inscrits d'une annulation.
     * 
     * @param raison la raison de l'annulation
     */
    void notifierObservateurs(String raison);
}
