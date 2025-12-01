package fr.ensiie.gelo.bilocal.test.validation;

import java.time.LocalDate;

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
 * Tests de validation pour le cas d'utilisation "Affecter une place de passage à un employé".
 * 
 * Contraintes :
 * - La place doit être de type PASSAGE
 * - La date de début ne peut pas être antérieure à aujourd'hui
 * - La date de fin doit être >= date de début (si définie)
 * - La place doit être disponible pour la période
 * - Compatibilité permanent/non-permanent avec type de bureau
 */
public class TestAffecterPlacePassage {

	private BiLOCAL systeme;

	@BeforeEach
	public void setUp() throws Exception {
		// Réinitialiser le compteur de sites pour les tests
		fr.ensiie.gelo.bilocal.Site.reinitialiserCompteur();
		
		systeme = new BiLOCAL();
		
		// Créer un site
		systeme.ajouterSite("S1", "Site Principal");
		
		// Créer des bureaux avec des places de passage
		systeme.ajouterBureauPermanent("S1", "B1", 1, 1); // 1 fixe + 1 passage
		systeme.ajouterBureauNonPermanent("S1", "BNP1", 2, 3); // 2 fixes + 3 passages
		
		// Créer des employés
		systeme.ajouterPermanent("emp1", "Dupont", "Jean", Datutil.aujourdhui(), 
				Fonction.ENSEIGNEMENT_RECHERCHE.getNom());
		systeme.ajouterNonPermanent("doc1", "Bernard", "Luc", Datutil.aujourdhui(), 
				Datutil.aujourdhui().plusMonths(36), Fonction.DOCTORAT.getNom());
	}

	@AfterEach
	public void tearDown() {
		systeme = null;
	}

	
	// TESTS DES PRÉCONDITIONS
	

	@Test
	public void testAffecterPlacePassage_IdEmployeNull() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.affecterPlacePassage(null, "B1_PASSAGE_1", debut, fin));
	}

	@Test
	public void testAffecterPlacePassage_IdEmployeVide() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.affecterPlacePassage("", "B1_PASSAGE_1", debut, fin));
	}

	@Test
	public void testAffecterPlacePassage_IdPlaceNull() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.affecterPlacePassage("emp1", null, debut, fin));
	}

	@Test
	public void testAffecterPlacePassage_IdPlaceVide() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.affecterPlacePassage("emp1", "", debut, fin));
	}

	@Test
	public void testAffecterPlacePassage_DateDebutNull() {
		LocalDate fin = Datutil.aujourdhui().plusDays(7);
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", null, fin));
	}

	@Test
	public void testAffecterPlacePassage_EmployeInexistant() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("emp999", "B1_PASSAGE_1", debut, fin));
	}

	@Test
	public void testAffecterPlacePassage_PlaceInexistante() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("emp1", "PLACE999", debut, fin));
	}

	
	// TESTS COMPATIBILITÉ TYPE EMPLOYÉ / TYPE BUREAU
	

	@Test
	public void testAffecterPlacePassage_PermanentDansBureauNonPermanent() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("emp1", "BNP1_PASSAGE_1", debut, fin));
	}

	@Test
	public void testAffecterPlacePassage_NonPermanentDansBureauPermanent() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("doc1", "B1_PASSAGE_1", debut, fin));
	}

	
	// TESTS TYPE DE PLACE
	

	@Test
	public void testAffecterPlacePassage_PlaceFixe() {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		// B1_P1 est une place fixe
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("emp1", "B1_FIXE_1", debut, fin));
	}

	
	// TESTS DATES
	

	@Test
	public void testAffecterPlacePassage_DateDebutDansLePasse() {
		LocalDate debut = Datutil.aujourdhui().minusDays(1);
		LocalDate fin = Datutil.aujourdhui().plusDays(7);
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut, fin));
	}

	@Test
	public void testAffecterPlacePassage_DateFinAvantDateDebut() {
		LocalDate debut = Datutil.aujourdhui().plusDays(7);
		LocalDate fin = Datutil.aujourdhui();
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut, fin));
	}

	@Test
	public void testAffecterPlacePassage_DateFinEgaleDateDebut_Valide() throws Exception {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut; // Même date
		
		Affectation affectation = systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut, fin);
		
		Assertions.assertNotNull(affectation);
	}

	
	// TESTS CAS VALIDES
	

	@Test
	public void testAffecterPlacePassage_AvecDateFin_Valide() throws Exception {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		Affectation affectation = systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut, fin);
		
		Assertions.assertNotNull(affectation);
		Assertions.assertEquals("emp1", affectation.getEmploye().getId());
		Assertions.assertEquals("B1_PASSAGE_1", affectation.getPlace().getId());
		Assertions.assertEquals(debut, affectation.getDateDebut());
		Assertions.assertEquals(fin, affectation.getDateFin().get());
	}

	@Test
	public void testAffecterPlacePassage_SansDateFin_Valide() throws Exception {
		LocalDate debut = Datutil.aujourdhui();
		
		Affectation affectation = systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut, null);
		
		Assertions.assertNotNull(affectation);
		Assertions.assertEquals("emp1", affectation.getEmploye().getId());
		Assertions.assertEquals(debut, affectation.getDateDebut());
		Assertions.assertTrue(affectation.getDateFin().isEmpty()); // Période ouverte
	}

	@Test
	public void testAffecterPlacePassage_PeriodeLongue_Valide() throws Exception {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusMonths(6);
		
		Affectation affectation = systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut, fin);
		
		Assertions.assertNotNull(affectation);
		Assertions.assertEquals(fin, affectation.getDateFin().get());
	}

	
	// TESTS DISPONIBILITÉ
	

	@Test
	public void testAffecterPlacePassage_PlaceDejaOccupee_PeriodeChevauchante() throws Exception {
		LocalDate debut1 = Datutil.aujourdhui();
		LocalDate fin1 = debut1.plusDays(10);
		
		// Affecter la place à un premier employé
		systeme.ajouterPermanent("emp2", "Durand", "Paul", Datutil.aujourdhui(), 
				Fonction.ENSEIGNEMENT_RECHERCHE.getNom());
		systeme.affecterPlacePassage("emp2", "B1_PASSAGE_1", debut1, fin1);
		
		// Tenter d'affecter la même place à un autre employé sur une période chevauchante
		LocalDate debut2 = debut1.plusDays(5);
		LocalDate fin2 = debut2.plusDays(10);
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut2, fin2));
	}

	@Test
	public void testAffecterPlacePassage_PlaceLibre_PeriodesNonChevauchantes_Valide() throws Exception {
		LocalDate debut1 = Datutil.aujourdhui();
		LocalDate fin1 = debut1.plusDays(7);
		
		// Affecter la place à un premier employé
		systeme.ajouterPermanent("emp2", "Durand", "Paul", Datutil.aujourdhui(), 
				Fonction.ENSEIGNEMENT_RECHERCHE.getNom());
		systeme.affecterPlacePassage("emp2", "B1_PASSAGE_1", debut1, fin1);
		
		// Affecter la même place à un autre employé après la première période
		LocalDate debut2 = fin1.plusDays(1);
		LocalDate fin2 = debut2.plusDays(7);
		
		Affectation affectation = systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut2, fin2);
		
		Assertions.assertNotNull(affectation);
	}

	
	// TESTS POSTCONDITIONS
	

	@Test
	public void testAffecterPlacePassage_AffectationDansListeEmploye() throws Exception {
		LocalDate debut = Datutil.aujourdhui();
		LocalDate fin = debut.plusDays(7);
		
		systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut, fin);
		
		// Vérifier que l'affectation est dans la liste des affectations de l'employé
		Assertions.assertEquals(1, systeme.consulterAffectations("emp1").size());
		Assertions.assertTrue(systeme.consulterAffectations("emp1").get(0).contains("B1_PASSAGE_1"));
	}

	@Test
	public void testAffecterPlacePassage_PlusieursAffectationsPourUnEmploye() throws Exception {
		LocalDate debut1 = Datutil.aujourdhui();
		LocalDate fin1 = debut1.plusDays(7);
		
		// Créer un autre bureau avec une place de passage
		systeme.ajouterBureauPermanent("S1", "B2", 1, 1);
		
		// Affecter deux places de passage
		systeme.affecterPlacePassage("emp1", "B1_PASSAGE_1", debut1, fin1);
		
		LocalDate debut2 = debut1.plusDays(14);
		LocalDate fin2 = debut2.plusDays(7);
		systeme.affecterPlacePassage("emp1", "B2_PASSAGE_1", debut2, fin2);
		
		// Vérifier que l'employé a bien 2 affectations
		Assertions.assertEquals(2, systeme.consulterAffectations("emp1").size());
	}
}
