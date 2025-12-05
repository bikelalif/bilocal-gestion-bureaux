package fr.ensiie.gelo.bilocal.observer;

import fr.ensiie.gelo.bilocal.Affectation;

/**
 * Interface pour le patron Publier/Souscrire (Observer).
 * 
 * Les employés implémentent cette interface pour être notifiés
 * des annulations d'affectations lors de la restitution d'un bureau.
 */
public interface ObservateurAffectation {

    /**
     * Méthode appelée lorsqu'une affectation est annulée.
     * 
     * @param affectation l'affectation qui a été annulée
     * @param raison la raison de l'annulation (ex: "restitution du bureau X")
     */
    void notifierAnnulationAffectation(Affectation affectation, String raison);
}
