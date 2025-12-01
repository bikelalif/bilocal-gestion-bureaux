package fr.ensiie.gelo.bilocal.test.validation;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.ensiie.gelo.bilocal.Affectation;
import fr.ensiie.gelo.bilocal.BiLOCAL;
import fr.ensiie.gelo.bilocal.Fonction;
import fr.ensiie.gelo.bilocal.exception.ChaineDeCaracteresNullOuVide;
import fr.ensiie.gelo.bilocal.exception.OperationImpossible;
import fr.ensiie.gelo.bilocal.util.Datutil;

/**
 * Tests de validation pour le cas d'utilisation "Affecter une place fixe à un employé".
 * 
 * Contraintes :
 * - Un employé normal ne peut avoir qu'une seule place fixe
 * - Un manager peut avoir une place fixe par site (max 2)
 * - La place doit être de type FIXE
 * - La place doit être disponible
 * - Compatibilité permanent/non-permanent avec type de bureau
 */
public class TestAffecterPlaceFixe {

	private BiLOCAL systeme;

	@BeforeEach
	public void setUp() throws Exception {
		// Réinitialiser le compteur de sites pour les tests
		fr.ensiie.gelo.bilocal.Site.reinitialiserCompteur();
		
		systeme = new BiLOCAL();
		
		// Créer deux sites
		systeme.ajouterSite("S1", "Site Principal");
		systeme.ajouterSite("S2", "Site Secondaire");
		
		// Créer des bureaux de permanents avec des places fixes
		systeme.ajouterBureauPermanent("S1", "B1", 1, 1); // 1 fixe + 1 passage
		systeme.ajouterBureauPermanent("S2", "B2", 1, 0); // 1 fixe
		
		// Créer des bureaux de non-permanents
		systeme.ajouterBureauNonPermanent("S1", "BNP1", 2, 2);
		
		// Créer des employés
		systeme.ajouterPermanent("emp1", "Dupont", "Jean", Datutil.aujourdhui(), 
				Fonction.ENSEIGNEMENT_RECHERCHE.getNom());
		systeme.ajouterPermanent("mgr1", "Martin", "Marie", Datutil.aujourdhui(), 
				Fonction.DIRECTION_DEPARTEMENT.getNom());
		systeme.ajouterNonPermanent("doc1", "Bernard", "Luc", Datutil.aujourdhui(), 
				Datutil.aujourdhui().plusMonths(36), Fonction.DOCTORAT.getNom());
	}

	@AfterEach
	public void tearDown() {
		systeme = null;
	}

	
	// TESTS DES PRÉCONDITIONS
	

	@Test
	public void testAffecterPlaceFixe_IdEmployeNull() {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.affecterPlaceFixe(null, "B1_FIXE_1"));
	}

	@Test
	public void testAffecterPlaceFixe_IdEmployeVide() {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.affecterPlaceFixe("", "B1_FIXE_1"));
	}

	@Test
	public void testAffecterPlaceFixe_IdPlaceNull() {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.affecterPlaceFixe("emp1", null));
	}

	@Test
	public void testAffecterPlaceFixe_IdPlaceVide() {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.affecterPlaceFixe("emp1", ""));
	}

	@Test
	public void testAffecterPlaceFixe_EmployeInexistant() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlaceFixe("emp999", "B1_FIXE_1"));
	}

	@Test
	public void testAffecterPlaceFixe_PlaceInexistante() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlaceFixe("emp1", "PLACE999"));
	}

	// TESTS COMPATIBILITÉ TYPE EMPLOYÉ / TYPE BUREAU
	@Test
	public void testAffecterPlaceFixe_PermanentDansBureauNonPermanent() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlaceFixe("emp1", "BNP1_FIXE_1"));
	}

	@Test
	public void testAffecterPlaceFixe_NonPermanentDansBureauPermanent() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlaceFixe("doc1", "B1_FIXE_1"));
	}

	
	// TESTS TYPE DE PLACE
	

	@Test
	public void testAffecterPlaceFixe_PlaceDePassage() {
		// B1_P2 est une place de passage
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlaceFixe("emp1", "B1_P2"));
	}

	
	// TESTS QUOTA - EMPLOYÉ NORMAL
	

	@Test
	public void testAffecterPlaceFixe_EmployeNormal_PremierePlaceFixe_Valide() throws Exception {
		Affectation affectation = systeme.affecterPlaceFixe("emp1", "B1_FIXE_1");
		
		Assertions.assertNotNull(affectation);
		Assertions.assertEquals("emp1", affectation.getEmploye().getId());
		Assertions.assertEquals("B1_FIXE_1", affectation.getPlace().getId());
	}

	@Test
	public void testAffecterPlaceFixe_EmployeNormal_DeuxiemePlaceFixe_Invalide() throws Exception {
		// Affecter une première place fixe
		systeme.affecterPlaceFixe("emp1", "B1_FIXE_1");
		
		// Tenter d'affecter une deuxième place fixe devrait échouer
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlaceFixe("emp1", "B2_FIXE_1"));
	}

	
	// TESTS QUOTA - MANAGER
	

	@Test
	public void testAffecterPlaceFixe_Manager_PremierePlaceFixe_Valide() throws Exception {
		Affectation affectation = systeme.affecterPlaceFixe("mgr1", "B1_FIXE_1");
		
		Assertions.assertNotNull(affectation);
		Assertions.assertEquals("mgr1", affectation.getEmploye().getId());
	}

	@Test
	public void testAffecterPlaceFixe_Manager_DeuxPlacesFixesSurSitesDifferents_Valide() throws Exception {
		// Affecter une place fixe sur le site 1
		Affectation aff1 = systeme.affecterPlaceFixe("mgr1", "B1_FIXE_1");
		Assertions.assertNotNull(aff1);
		
		// Affecter une place fixe sur le site 2 devrait fonctionner
		Affectation aff2 = systeme.affecterPlaceFixe("mgr1", "B2_FIXE_1");
		Assertions.assertNotNull(aff2);
		
		// Vérifier que le manager a bien 2 affectations
		Assertions.assertEquals(2, systeme.consulterAffectations("mgr1").size());
	}

	@Test
	public void testAffecterPlaceFixe_Manager_DeuxPlacesFixesSurMemeSite_Invalide() throws Exception {
		// Affecter une place fixe sur le site 1
		systeme.affecterPlaceFixe("mgr1", "B1_FIXE_1");
		
		// Créer un autre bureau sur le même site
		systeme.ajouterBureauPermanent("S1", "B1bis", 1, 0);
		
		// Tenter d'affecter une deuxième place fixe sur le même site devrait échouer
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlaceFixe("mgr1", "B1bis_P1"));
	}

	
	// TESTS DISPONIBILITÉ DE LA PLACE
	

	@Test
	public void testAffecterPlaceFixe_PlaceDejaOccupee() throws Exception {
		// Affecter la place à un premier employé
		systeme.ajouterPermanent("emp2", "Durand", "Paul", Datutil.aujourdhui(), 
				Fonction.ENSEIGNEMENT_RECHERCHE.getNom());
		systeme.affecterPlaceFixe("emp2", "B1_FIXE_1");
		
		// Tenter d'affecter la même place à un autre employé devrait échouer
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlaceFixe("emp1", "B1_FIXE_1"));
	}

	
	// TESTS POSTCONDITIONS
	

	@Test
	public void testAffecterPlaceFixe_AffectationDansListeEmploye() throws Exception {
		Affectation affectation = systeme.affecterPlaceFixe("emp1", "B1_FIXE_1");
		
		// Vérifier que l'affectation est dans la liste des affectations de l'employé
		Assertions.assertEquals(1, systeme.consulterAffectations("emp1").size());
		Assertions.assertTrue(systeme.consulterAffectations("emp1").get(0).contains("B1_FIXE_1"));
	}

	@Test
	public void testAffecterPlaceFixe_DateDebut() throws Exception {
		Affectation affectation = systeme.affecterPlaceFixe("emp1", "B1_FIXE_1");
		
		// Vérifier que la date de début est aujourd'hui
		Assertions.assertEquals(Datutil.aujourdhui(), affectation.getDateDebut());
	}

	@Test
	public void testAffecterPlaceFixe_PasDeDateFin() throws Exception {
		Affectation affectation = systeme.affecterPlaceFixe("emp1", "B1_FIXE_1");
		
		// Une place fixe n'a pas de date de fin
		Assertions.assertTrue(affectation.getDateFin().isEmpty());
	}
}
