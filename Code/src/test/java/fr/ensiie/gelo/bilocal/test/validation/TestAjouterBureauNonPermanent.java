package fr.ensiie.gelo.bilocal.test.validation;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.ensiie.gelo.bilocal.BiLOCAL;
import fr.ensiie.gelo.bilocal.Bureau;
import fr.ensiie.gelo.bilocal.exception.ChaineDeCaracteresNullOuVide;
import fr.ensiie.gelo.bilocal.exception.OperationImpossible;

/**
 * Tests de validation pour le cas d'utilisation "Ajouter un bureau pour non-permanents".
 * 
 * Contraintes pour un bureau de non-permanents :
 * - Maximum 6 places au total
 * - Répartition libre entre places fixes et places de passage
 */
public class TestAjouterBureauNonPermanent {

	private BiLOCAL systeme;

	@BeforeEach
	public void setUp() throws Exception {
		// Réinitialiser le compteur de sites pour les tests
		fr.ensiie.gelo.bilocal.Site.reinitialiserCompteur();
		
		systeme = new BiLOCAL();
		// Créer un site pour les tests
		systeme.ajouterSite("S1", "Site Principal");
	}

	@AfterEach
	public void tearDown() {
		systeme = null;
	}

	
	// TESTS DES PRÉCONDITIONS
	

	@Test
	public void testAjouterBureauNonPermanent_IdSiteNull() {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.ajouterBureauNonPermanent(null, "B1", 2, 3));
	}

	@Test
	public void testAjouterBureauNonPermanent_IdSiteVide() {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.ajouterBureauNonPermanent("", "B1", 2, 3));
	}

	@Test
	public void testAjouterBureauNonPermanent_IdBureauNull() {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.ajouterBureauNonPermanent("S1", null, 2, 3));
	}

	@Test
	public void testAjouterBureauNonPermanent_IdBureauVide() {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.ajouterBureauNonPermanent("S1", "", 2, 3));
	}

	@Test
	public void testAjouterBureauNonPermanent_SiteInexistant() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.ajouterBureauNonPermanent("S99", "B1", 2, 3));
	}

	@Test
	public void testAjouterBureauNonPermanent_BureauDejaExistant() throws Exception {
		systeme.ajouterBureauNonPermanent("S1", "B1", 2, 3);
		
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.ajouterBureauNonPermanent("S1", "B1", 3, 2));
	}

	
	// TESTS DES CONTRAINTES MÉTIER - NOMBRE DE PLACES
	

	@Test
	public void testAjouterBureauNonPermanent_NbPlacesNegatif_PlacesFixes() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> systeme.ajouterBureauNonPermanent("S1", "B1", -1, 3));
	}

	@Test
	public void testAjouterBureauNonPermanent_NbPlacesNegatif_PlacesPassage() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> systeme.ajouterBureauNonPermanent("S1", "B1", 2, -1));
	}

	@Test
	public void testAjouterBureauNonPermanent_TotalPlacesZero() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.ajouterBureauNonPermanent("S1", "B1", 0, 0));
	}

	@Test
	public void testAjouterBureauNonPermanent_TotalPlacesDepasse6_Cas1() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.ajouterBureauNonPermanent("S1", "B1", 4, 3));
	}

	@Test
	public void testAjouterBureauNonPermanent_TotalPlacesDepasse6_Cas2() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.ajouterBureauNonPermanent("S1", "B1", 7, 0));
	}

	@Test
	public void testAjouterBureauNonPermanent_TotalPlacesDepasse6_Cas3() {
		Assertions.assertThrows(OperationImpossible.class,
				() -> systeme.ajouterBureauNonPermanent("S1", "B1", 0, 7));
	}

	
	// TESTS DES CAS VALIDES - RÉPARTITION LIBRE
	

	@Test
	public void testAjouterBureauNonPermanent_1PlaceFixe_0PlacePassage() throws Exception {
		Bureau bureau = systeme.ajouterBureauNonPermanent("S1", "B1", 1, 0);
		
		Assertions.assertNotNull(bureau);
		Assertions.assertEquals("B1", bureau.getId());
		Assertions.assertEquals(1, bureau.getPlaces().size());
	}

	@Test
	public void testAjouterBureauNonPermanent_0PlaceFixe_1PlacePassage() throws Exception {
		Bureau bureau = systeme.ajouterBureauNonPermanent("S1", "B1", 0, 1);
		
		Assertions.assertNotNull(bureau);
		Assertions.assertEquals("B1", bureau.getId());
		Assertions.assertEquals(1, bureau.getPlaces().size());
	}

	@Test
	public void testAjouterBureauNonPermanent_2PlacesFixes_3PlacesPassage() throws Exception {
		Bureau bureau = systeme.ajouterBureauNonPermanent("S1", "B1", 2, 3);
		
		Assertions.assertNotNull(bureau);
		Assertions.assertEquals("B1", bureau.getId());
		Assertions.assertEquals(5, bureau.getPlaces().size());
	}

	@Test
	public void testAjouterBureauNonPermanent_3PlacesFixes_3PlacesPassage() throws Exception {
		Bureau bureau = systeme.ajouterBureauNonPermanent("S1", "B1", 3, 3);
		
		Assertions.assertNotNull(bureau);
		Assertions.assertEquals("B1", bureau.getId());
		Assertions.assertEquals(6, bureau.getPlaces().size());
	}

	@Test
	public void testAjouterBureauNonPermanent_6PlacesFixes_0PlacePassage() throws Exception {
		Bureau bureau = systeme.ajouterBureauNonPermanent("S1", "B1", 6, 0);
		
		Assertions.assertNotNull(bureau);
		Assertions.assertEquals("B1", bureau.getId());
		Assertions.assertEquals(6, bureau.getPlaces().size());
	}

	@Test
	public void testAjouterBureauNonPermanent_0PlaceFixe_6PlacesPassage() throws Exception {
		Bureau bureau = systeme.ajouterBureauNonPermanent("S1", "B1", 0, 6);
		
		Assertions.assertNotNull(bureau);
		Assertions.assertEquals("B1", bureau.getId());
		Assertions.assertEquals(6, bureau.getPlaces().size());
	}

	@Test
	public void testAjouterBureauNonPermanent_4PlacesFixes_2PlacesPassage() throws Exception {
		Bureau bureau = systeme.ajouterBureauNonPermanent("S1", "B1", 4, 2);
		
		Assertions.assertNotNull(bureau);
		Assertions.assertEquals("B1", bureau.getId());
		Assertions.assertEquals(6, bureau.getPlaces().size());
	}

	
	// TESTS POSTCONDITIONS
	

	@Test
	public void testAjouterBureauNonPermanent_BureauDansSite() throws Exception {
		Bureau bureau = systeme.ajouterBureauNonPermanent("S1", "B1", 2, 3);
		
		// Vérifier que le bureau est bien dans le site
		Assertions.assertEquals(1, systeme.listerBureaux("S1").size());
		Assertions.assertTrue(systeme.listerBureaux("S1").get(0).contains("B1"));
	}

	@Test
	public void testAjouterBureauNonPermanent_PlusieursBureauxSurMemeSite() throws Exception {
		Bureau bureau1 = systeme.ajouterBureauNonPermanent("S1", "B1", 2, 3);
		Bureau bureau2 = systeme.ajouterBureauNonPermanent("S1", "B2", 3, 2);
		Bureau bureau3 = systeme.ajouterBureauNonPermanent("S1", "B3", 1, 5);
		
		Assertions.assertNotNull(bureau1);
		Assertions.assertNotNull(bureau2);
		Assertions.assertNotNull(bureau3);
		Assertions.assertEquals(3, systeme.listerBureaux("S1").size());
	}
}
