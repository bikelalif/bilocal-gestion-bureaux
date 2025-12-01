package fr.ensiie.gelo.bilocal.test.validation;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import fr.ensiie.gelo.bilocal.BiLOCAL;
import fr.ensiie.gelo.bilocal.Fonction;
import fr.ensiie.gelo.bilocal.exception.ChaineDeCaracteresNullOuVide;
import fr.ensiie.gelo.bilocal.exception.FonctionInconnue;
import fr.ensiie.gelo.bilocal.exception.OperationImpossible;
import fr.ensiie.gelo.bilocal.util.Datutil;
public class TestAjouterPermanent {
    private BiLOCAL systeme;
    @BeforeEach
    public void setUp() {
    systeme = new BiLOCAL();
   }

	@AfterEach
	public void tearDown() {
		systeme = null;
	}

	@Test
	public void constructeurPermanentTest1Jeu1() throws Exception {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.ajouterPermanent(null, "nom1", "prenom1", Datutil.aujourdhui(),
						Fonction.ENSEIGNEMENT_RECHERCHE.getNom()) ) ;
				
	}

	@Test
	public void constructeurPermanentTest1Jeu2() throws Exception {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.ajouterPermanent("", "nom1", "prenom1", Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE.getNom()) ) ;
	}

	@Test
	public void constructeurPermanentTest2Jeu1() throws Exception {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.ajouterPermanent("id1", null, "prenom1", Datutil.aujourdhui(),
						Fonction.ENSEIGNEMENT_RECHERCHE.getNom()) ) ;
	}

	@Test
	public void constructeurPermanentTest2Jeu2() throws Exception {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> systeme.ajouterPermanent("id1", "", "prenom1", Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE.getNom()) ) ;
	}

	@Test
	public void constructeurPermanentTest3Jeu1() throws Exception {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", null, Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE.getNom()) ) ;
	}

	@Test
	public void constructeurPermanentTest3Jeu2() throws Exception {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "", Datutil.aujourdhui(), 
						Fonction.ENSEIGNEMENT_RECHERCHE.getNom()) ) ;
	}

	@Test
	public void constructeurPermanentTest4() throws Exception {
		Assertions.assertThrows(OperationImpossible.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", null, 
						Fonction.ENSEIGNEMENT_RECHERCHE.getNom())  ) ;
	}

	@Test
	public void constructeurPermanentTest5Jeu1() throws Exception {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", 
						Datutil.aujourdhui(), null) ) ;
	}

	@Test
	public void constructeurPermanentTest5Jeu2() throws Exception {
		Assertions.assertThrows(ChaineDeCaracteresNullOuVide.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", 
						Datutil.aujourdhui(), "") ) ;
	}

	@Test
	public void constructeurPermanentTest6Jeu1() throws Exception {
		Assertions.assertThrows(OperationImpossible.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", 
						Datutil.aujourdhui(), Fonction.DOCTORAT.getNom()) ) ;
	}

	@Test
	public void constructeurPermanentTest6Jeu2() throws Exception {
		Assertions.assertThrows(OperationImpossible.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", 
						Datutil.aujourdhui(), Fonction.POST_DOCTORAT.getNom())  ) ;
	}

	@Test
	public void constructeurPermanentTest6Jeu3() throws Exception {
		Assertions.assertThrows(OperationImpossible.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", 
						Datutil.aujourdhui(), Fonction.INGENIERIE_RECHERCHE.getNom()) ) ;
	}

	@Test
	public void constructeurPermanentTest6Jeu4() throws Exception {
		Assertions.assertThrows(OperationImpossible.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", 
						Datutil.aujourdhui(), Fonction.STAGE.getNom()) ) ;
	}

	@Test
	public void constructeurPermanentTest6Jeu5() throws Exception {
		Assertions.assertThrows(FonctionInconnue.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", 
						Datutil.aujourdhui(), "inconnue") ) ;
	}

	@Test
	public void constructeurPermanentTest8Puis7() throws Exception {
		try {
			systeme.ajouterPermanent("id1", "nom1", "prenom1", Datutil.aujourdhui(),
					Fonction.ENSEIGNEMENT_RECHERCHE.getNom());
		} catch (OperationImpossible e) {
			Assertions.fail();
		}
		Assertions.assertThrows(OperationImpossible.class,
				() -> 	systeme.ajouterPermanent("id1", "nom1", "prenom1", Datutil.aujourdhui(),
						Fonction.ENSEIGNEMENT_RECHERCHE.getNom())) ;
		
	}

}
