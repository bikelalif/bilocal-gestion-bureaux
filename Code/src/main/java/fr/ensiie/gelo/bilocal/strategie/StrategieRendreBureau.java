package fr.ensiie.gelo.bilocal.strategie;

import fr.ensiie.gelo.bilocal.Bureau;
import fr.ensiie.gelo.bilocal.exception.OperationImpossible;

/**
 * Interface pour le patron de conception Stratégie.
 * 
 * Définit le contrat pour les différentes stratégies de restitution d'un bureau.
 * Chaque stratégie implémente une façon différente de gérer les affectations
 * lors de la restitution d'un bureau.
 */
public interface StrategieRendreBureau {

    /**
     * Vérifie si le bureau peut être rendu selon cette stratégie.
     * 
     * @param bureau le bureau à rendre
     * @return true si le bureau peut être rendu, false sinon
     */
    boolean peutRendreBureau(Bureau bureau);

    /**
     * Rend le bureau en appliquant la stratégie spécifique.
     * 
     * @param bureau le bureau à rendre
     * @throws OperationImpossible si la restitution est impossible selon cette stratégie
     */
    void rendreBureau(Bureau bureau) throws OperationImpossible;

    /**
     * Retourne le nom de la stratégie pour affichage.
     * 
     * @return le nom de la stratégie
     */
    String getNom();

    /**
     * Retourne la description de la stratégie.
     * 
     * @return la description détaillée de la stratégie
     */
    String getDescription();
}
