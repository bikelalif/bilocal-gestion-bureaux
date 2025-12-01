package fr.ensiie.gelo.bilocal.test.unitaires;

import java.time.LocalDate;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.ensiie.gelo.bilocal.Employe;
import fr.ensiie.gelo.bilocal.Fonction;
import fr.ensiie.gelo.bilocal.util.Datutil;

/**
 * Tests unitaires pour les constructeurs de la classe Employe.
 * Table de décision pour le constructeur permanent et non-permanent.
 */
public class TestEmployeConstructeur {

	@BeforeEach
	public void setUp() {
		// Pas besoin de setup particulier
	}

	@AfterEach
	public void tearDown() {
		// Pas besoin de cleanup
	}

	
	// TESTS CONSTRUCTEUR PERMANENT
	

	@Test
	public void testConstructeurPermanent_IdNull() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe(null, "Dupont", "Jean", Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE));
	}

	@Test
	public void testConstructeurPermanent_IdVide() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("", "Dupont", "Jean", Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE));
	}

	@Test
	public void testConstructeurPermanent_NomNull() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", null, "Jean", Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE));
	}

	@Test
	public void testConstructeurPermanent_NomVide() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "", "Jean", Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE));
	}

	@Test
	public void testConstructeurPermanent_PrenomNull() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", null, Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE));
	}

	@Test
	public void testConstructeurPermanent_PrenomVide() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "", Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE));
	}

	@Test
	public void testConstructeurPermanent_DateEmbaucheNull() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", null, 
						Fonction.ENSEIGNEMENT_RECHERCHE));
	}

	@Test
	public void testConstructeurPermanent_FonctionNull() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", Datutil.aujourdhui(), null));
	}

	@Test
	public void testConstructeurPermanent_FonctionNonPermanent_Doctorat() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", Datutil.aujourdhui(), 
						Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurPermanent_FonctionNonPermanent_PostDoctorat() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", Datutil.aujourdhui(), 
						Fonction.POST_DOCTORAT));
	}

	@Test
	public void testConstructeurPermanent_FonctionNonPermanent_IngenierieRecherche() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", Datutil.aujourdhui(), 
						Fonction.INGENIERIE_RECHERCHE));
	}

	@Test
	public void testConstructeurPermanent_FonctionNonPermanent_Stage() {
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", Datutil.aujourdhui(), 
						Fonction.STAGE));
	}

	@Test
	public void testConstructeurPermanent_Valide_DirectionDepartement() {
		Employe emp = new Employe("emp1", "Dupont", "Jean", Datutil.aujourdhui(), 
				Fonction.DIRECTION_DEPARTEMENT);
		Assertions.assertNotNull(emp);
		Assertions.assertEquals("emp1", emp.getId());
		Assertions.assertEquals("Dupont", emp.getNom());
		Assertions.assertEquals("Jean", emp.getPrenom());
		Assertions.assertEquals(Fonction.DIRECTION_DEPARTEMENT, emp.getFonction());
	}

	@Test
	public void testConstructeurPermanent_Valide_DirectionAdjointeDepartement() {
		Employe emp = new Employe("emp2", "Martin", "Marie", Datutil.aujourdhui(), 
				Fonction.DIRECTION_ADJOINTE_DEPARTEMENT);
		Assertions.assertNotNull(emp);
		Assertions.assertEquals(Fonction.DIRECTION_ADJOINTE_DEPARTEMENT, emp.getFonction());
	}

	@Test
	public void testConstructeurPermanent_Valide_AssistanceGestion() {
		Employe emp = new Employe("emp3", "Durand", "Paul", Datutil.aujourdhui(), 
				Fonction.ASSISTANCE_GESTION);
		Assertions.assertNotNull(emp);
		Assertions.assertEquals(Fonction.ASSISTANCE_GESTION, emp.getFonction());
	}

	@Test
	public void testConstructeurPermanent_Valide_EnseignementRecherche() {
		Employe emp = new Employe("emp4", "Leroy", "Sophie", Datutil.aujourdhui(), 
				Fonction.ENSEIGNEMENT_RECHERCHE);
		Assertions.assertNotNull(emp);
		Assertions.assertEquals(Fonction.ENSEIGNEMENT_RECHERCHE, emp.getFonction());
	}

	
	// TESTS CONSTRUCTEUR NON-PERMANENT
	

	@Test
	public void testConstructeurNonPermanent_IdNull() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe(null, "Dupont", "Jean", dateDebut, dateFin, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_IdVide() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("", "Dupont", "Jean", dateDebut, dateFin, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_NomNull() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", null, "Jean", dateDebut, dateFin, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_NomVide() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "", "Jean", dateDebut, dateFin, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_PrenomNull() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", null, dateDebut, dateFin, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_PrenomVide() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "", dateDebut, dateFin, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_DateEmbaucheNull() {
		LocalDate dateFin = Datutil.aujourdhui().plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", null, dateFin, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_DateFinContratNull() {
		LocalDate dateDebut = Datutil.aujourdhui();
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", dateDebut, null, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_DateFinAvantDateDebut() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.minusDays(1);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", dateDebut, dateFin, Fonction.DOCTORAT));
	}

	@Test
	public void testConstructeurNonPermanent_FonctionNull() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", dateDebut, dateFin, null));
	}

	@Test
	public void testConstructeurNonPermanent_FonctionPermanent_DirectionDepartement() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", dateDebut, dateFin, 
						Fonction.DIRECTION_DEPARTEMENT));
	}

	@Test
	public void testConstructeurNonPermanent_FonctionPermanent_DirectionAdjointeDepartement() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", dateDebut, dateFin, 
						Fonction.DIRECTION_ADJOINTE_DEPARTEMENT));
	}

	@Test
	public void testConstructeurNonPermanent_FonctionPermanent_AssistanceGestion() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", dateDebut, dateFin, 
						Fonction.ASSISTANCE_GESTION));
	}

	@Test
	public void testConstructeurNonPermanent_FonctionPermanent_EnseignementRecherche() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Assertions.assertThrows(IllegalArgumentException.class,
				() -> new Employe("emp1", "Dupont", "Jean", dateDebut, dateFin, 
						Fonction.ENSEIGNEMENT_RECHERCHE));
	}

	@Test
	public void testConstructeurNonPermanent_Valide_Doctorat() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(36);
		Employe emp = new Employe("emp5", "Bernard", "Luc", dateDebut, dateFin, 
				Fonction.DOCTORAT);
		Assertions.assertNotNull(emp);
		Assertions.assertEquals("emp5", emp.getId());
		Assertions.assertEquals(Fonction.DOCTORAT, emp.getFonction());
		Assertions.assertEquals(dateFin, emp.getDateFinContrat().get());
	}

	@Test
	public void testConstructeurNonPermanent_Valide_PostDoctorat() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(24);
		Employe emp = new Employe("emp6", "Petit", "Anne", dateDebut, dateFin, 
				Fonction.POST_DOCTORAT);
		Assertions.assertNotNull(emp);
		Assertions.assertEquals(Fonction.POST_DOCTORAT, emp.getFonction());
	}

	@Test
	public void testConstructeurNonPermanent_Valide_IngenierieRecherche() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(12);
		Employe emp = new Employe("emp7", "Robert", "Pierre", dateDebut, dateFin, 
				Fonction.INGENIERIE_RECHERCHE);
		Assertions.assertNotNull(emp);
		Assertions.assertEquals(Fonction.INGENIERIE_RECHERCHE, emp.getFonction());
	}

	@Test
	public void testConstructeurNonPermanent_Valide_Stage() {
		LocalDate dateDebut = Datutil.aujourdhui();
		LocalDate dateFin = dateDebut.plusMonths(6);
		Employe emp = new Employe("emp8", "Richard", "Julie", dateDebut, dateFin, 
				Fonction.STAGE);
		Assertions.assertNotNull(emp);
		Assertions.assertEquals(Fonction.STAGE, emp.getFonction());
	}
}
