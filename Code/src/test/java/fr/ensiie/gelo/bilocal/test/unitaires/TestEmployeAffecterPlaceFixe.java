package fr.ensiie.gelo.bilocal.test.unitaires;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.ensiie.gelo.bilocal.Affectation;
import fr.ensiie.gelo.bilocal.Bureau;
import fr.ensiie.gelo.bilocal.Employe;
import fr.ensiie.gelo.bilocal.Fonction;
import fr.ensiie.gelo.bilocal.Place;
import fr.ensiie.gelo.bilocal.Site;
import fr.ensiie.gelo.bilocal.TypeBureau;
import fr.ensiie.gelo.bilocal.exception.OperationImpossible;
import fr.ensiie.gelo.bilocal.util.Datutil;

/**
 * Tests unitaires pour la méthode affecterPlaceFixe de la classe Employe.
 * Cette méthode modifie l'état de l'objet Employe en ajoutant une affectation.
 */
public class TestEmployeAffecterPlaceFixe {

	private Employe employeNormal;
	private Employe employeManager;
	private Site site1;
	private Site site2;
	private Bureau bureau1;
	private Bureau bureau2;
	private Place placeFixe1;
	private Place placeFixe2;
	private Place placePassage1;

	@BeforeEach
	public void setUp() throws Exception {
		// Réinitialiser le compteur de sites pour les tests
		fr.ensiie.gelo.bilocal.Site.reinitialiserCompteur();
		
		// Créer deux sites
		site1 = new Site("S1", "Site Principal", "10 rue de Paris");
		site2 = new Site("S2", "Site Secondaire", "20 avenue Victor Hugo");
		
		// Créer des bureaux de permanents
		bureau1 = new Bureau("B1", TypeBureau.PERMANENTS, 1, 1, site1);
		bureau2 = new Bureau("B2", TypeBureau.PERMANENTS, 1, 0, site2);
		
		// Créer des places
		placeFixe1 = bureau1.getPlaces().get(0); // Place fixe du bureau 1
		placeFixe2 = bureau2.getPlaces().get(0); // Place fixe du bureau 2
		placePassage1 = bureau1.getPlaces().get(1); // Place de passage du bureau 1
		
		// Créer un employé normal et un manager
		employeNormal = new Employe("emp1", "Dupont", "Jean", Datutil.aujourdhui(), 
				Fonction.ENSEIGNEMENT_RECHERCHE);
		employeManager = new Employe("mgr1", "Martin", "Marie", Datutil.aujourdhui(), 
				Fonction.DIRECTION_DEPARTEMENT);
	}

	@AfterEach
	public void tearDown() {
		employeNormal = null;
		employeManager = null;
		site1 = null;
		site2 = null;
		bureau1 = null;
		bureau2 = null;
		placeFixe1 = null;
		placeFixe2 = null;
		placePassage1 = null;
	}

	
	// TESTS DES PRÉCONDITIONS
	

	@Test
	public void testAffecterPlaceFixe_PlaceNull() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> employeNormal.affecterPlaceFixe(null, Datutil.aujourdhui()));
	}

	@Test
	public void testAffecterPlaceFixe_DateDebutNull() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> employeNormal.affecterPlaceFixe(placeFixe1, null));
	}

	@Test
	public void testAffecterPlaceFixe_PlaceDePassage() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> employeNormal.affecterPlaceFixe(placePassage1, Datutil.aujourdhui()));
	}

	
	// TESTS DES CONTRAINTES MÉTIER - EMPLOYÉ NORMAL
	

	@Test
	public void testAffecterPlaceFixe_EmployeNormal_PremierePlaceFixe_Valide() throws OperationImpossible {
		Affectation affectation = employeNormal.affecterPlaceFixe(placeFixe1, Datutil.aujourdhui());
		
		Assertions.assertNotNull(affectation);
		Assertions.assertEquals(employeNormal, affectation.getEmploye());
		Assertions.assertEquals(placeFixe1, affectation.getPlace());
		Assertions.assertEquals(1, employeNormal.getAffectations().size());
	}

	@Test
	public void testAffecterPlaceFixe_EmployeNormal_DeuxiemePlaceFixe_Invalide() throws OperationImpossible {
		// Affecter la première place fixe
		employeNormal.affecterPlaceFixe(placeFixe1, Datutil.aujourdhui());
		
		// Tenter d'affecter une deuxième place fixe devrait échouer
		Assertions.assertThrows(OperationImpossible.class,
				() -> employeNormal.affecterPlaceFixe(placeFixe2, Datutil.aujourdhui()));
	}

	
	// TESTS DES CONTRAINTES MÉTIER - MANAGER
	

	@Test
	public void testAffecterPlaceFixe_Manager_PremierePlaceFixe_Valide() throws OperationImpossible {
		Affectation affectation = employeManager.affecterPlaceFixe(placeFixe1, Datutil.aujourdhui());
		
		Assertions.assertNotNull(affectation);
		Assertions.assertEquals(employeManager, affectation.getEmploye());
		Assertions.assertEquals(placeFixe1, affectation.getPlace());
		Assertions.assertEquals(1, employeManager.getAffectations().size());
	}

	@Test
	public void testAffecterPlaceFixe_Manager_DeuxiemePlaceFixe_SiteDifferent_Valide() throws OperationImpossible {
		// Affecter la première place fixe sur le site 1
		employeManager.affecterPlaceFixe(placeFixe1, Datutil.aujourdhui());
		
		// Affecter une deuxième place fixe sur le site 2 devrait fonctionner
		Affectation affectation2 = employeManager.affecterPlaceFixe(placeFixe2, Datutil.aujourdhui());
		
		Assertions.assertNotNull(affectation2);
		Assertions.assertEquals(2, employeManager.getAffectations().size());
	}

	@Test
	public void testAffecterPlaceFixe_Manager_DeuxiemePlaceFixe_MemeSite_Invalide() throws OperationImpossible {
		// Affecter la première place fixe sur le site 1
		employeManager.affecterPlaceFixe(placeFixe1, Datutil.aujourdhui());
		
		// Créer une autre place fixe sur le même site
		Bureau bureau1bis = new Bureau("B1bis", TypeBureau.PERMANENTS, 1, 0, site1);
		Place placeFixe1bis = bureau1bis.getPlaces().get(0);
		
		// Tenter d'affecter une deuxième place fixe sur le même site devrait échouer
		Assertions.assertThrows(OperationImpossible.class,
				() -> employeManager.affecterPlaceFixe(placeFixe1bis, Datutil.aujourdhui()));
	}

	@Test
	public void testAffecterPlaceFixe_Manager_TroisiemePlaceFixe_Invalide() throws OperationImpossible {
		// Affecter deux places fixes (une par site)
		employeManager.affecterPlaceFixe(placeFixe1, Datutil.aujourdhui());
		employeManager.affecterPlaceFixe(placeFixe2, Datutil.aujourdhui());
		
		// Créer un troisième site (impossible normalement, mais pour le test)
		// On va plutôt réutiliser une place déjà affectée pour simuler le dépassement
		Bureau bureau1ter = new Bureau("B1ter", TypeBureau.PERMANENTS, 1, 0, site1);
		Place placeFixe1ter = bureau1ter.getPlaces().get(0);
		
		// Le manager a déjà 2 places fixes, il ne peut pas en avoir une 3ème
		Assertions.assertThrows(OperationImpossible.class,
				() -> employeManager.affecterPlaceFixe(placeFixe1ter, Datutil.aujourdhui()));
	}

	
	// TESTS VÉRIFICATION INVARIANT
	

	@Test
	public void testAffecterPlaceFixe_InvariantPreserve() throws OperationImpossible {
		// Vérifier que l'invariant est préservé après l'affectation
		Assertions.assertTrue(employeNormal.invariant());
		
		employeNormal.affecterPlaceFixe(placeFixe1, Datutil.aujourdhui());
		
		Assertions.assertTrue(employeNormal.invariant());
	}
}
