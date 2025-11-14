package fr.ensiie.gelo.bilocal;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import fr.ensiie.gelo.bilocal.exception.ChaineDeCaracteresNullOuVide;
import fr.ensiie.gelo.bilocal.exception.OperationImpossible;
import fr.ensiie.gelo.bilocal.util.Datutil;

/**
 * Cette classe définit la façade du système.
 * 
 */
public class BiLOCAL {

	/**
	 * maximum de permanents dans un bureau de permanents.
	 */
	public static final int MAX_PERMANENTS_PAR_BUREAU = 2;
	/**
	 * maximum de non-permanents dans un bureau de non-permanents.
	 */
	public static final int MAX_NON_PERMANENTS_PAR_BUREAU = 6;
	/**
	 * la collection des employés.
	 */
	private Map<String, Employe> employes;

	/**
	 * construit la façade.
	 */
	public BiLOCAL() {
		employes = new HashMap<>();
		assert invariant();
	}

	/**
	 * teste si l'invariant est vérifié.
	 * 
	 * @return true si l'invariant est vérifié.
	 */
	public boolean invariant() {
		return true;
	}

	/**
	 * ajouter un employé permanent.
	 * 
	 * @param id           l'identifiant.
	 * @param nom          le nom.
	 * @param prenom       le prénom.
	 * @param dateEmbauche la date d'embauche.
	 * @param fonction     la fonction de permanent.
	 * @throws ChaineDeCaracteresNullOuVide l'identifiant du bureau ou le nom de la
	 *                                      fonction est null ou vide.
	 * @throws DateEmbaucheNull             la date d'embauche est null.
	 * @throws FonctionInconnue             la fonction est null.
	 * @throws EmployeDejaExistant          l'employé avec cet identifiant existe
	 *                                      déjà.
	 * @throws FonctionNonAdaptee           la fonction n'est pas une fonction de
	 *                                      permanent.
	 */
	public void ajouterPermanent(final String id, final String nom, final String prenom, final LocalDate dateEmbauche,
			final String fonction) throws OperationImpossible, ChaineDeCaracteresNullOuVide {
		if (id == null || id.equals("")) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du permanent ne peut pas être null ou vide");
		}
		if (nom == null || nom.equals("")) {
			throw new ChaineDeCaracteresNullOuVide("le nom ne peut pas être null ou vide");
		}
		if (prenom == null || prenom.equals("")) {
			throw new ChaineDeCaracteresNullOuVide("le prénom ne peut pas être null ou vide");
		}
		if (dateEmbauche == null) {
			throw new OperationImpossible("la date d'embauche ne peut pas être null");
		}
		if (fonction == null || fonction.equals("")) {
			throw new ChaineDeCaracteresNullOuVide("la fonction du permanent ne peut pas être null ou vide");
		}
		Fonction f = Fonction.getFonction(fonction);
		if (!f.equals(Fonction.DIRECTION_DEPARTEMENT) && !f.equals(Fonction.DIRECTION_ADJOINTE_DEPARTEMENT)
				&& !f.equals(Fonction.ASSISTANCE_GESTION) && !f.equals(Fonction.ENSEIGNEMENT_RECHERCHE)) {
			throw new OperationImpossible("erreur de fonction pour un permanent");
		}
		if (employes.containsKey(id)) {
			throw new OperationImpossible("employé avec identifiant '" + id + "'");
		}
		Employe nouveau = null;
		nouveau = new Employe(id, nom, prenom, dateEmbauche, f);
		employes.put(id, nouveau);
		assert invariant();
	}

	/**
	 * ajouter un employé non-permanent.
	 * 
	 * @param id             l'identifiant.
	 * @param nom            le nom.
	 * @param prenom         le prénom.
	 * @param dateEmbauche   la date d'embauche.
	 * @param dateFinContrat la date de fin de contrat.
	 * @param fonction       la fonction de permanent.
	 * @throws ChaineDeCaracteresNullOuVide       l'identifiant du bureau ou le nom
	 *                                            de la fonction est null ou vide.
	 * @throws DateEmbaucheNull                   la date d'embauche est null.
	 * @throws DateFinContratNull                 la date de fin de contrat est
	 *                                            null.
	 * @throws DateFinContratNonApresDateEmbauche la date de fin de contrat n'est
	 *                                            pas après la date d'embauche.
	 * @throws FonctionInconnue                   la fonction est null.
	 * @throws EmployeDejaExistant                l'employé avec cet identifiant
	 *                                            existe déjà.
	 * @throws FonctionNonAdaptee                 la fonction n'est pas adaptée à un
	 *                                            non-permanent.
	 */
	public void ajouterNonPermanent(final String id, final String nom, final String prenom,
			final LocalDate dateEmbauche, final LocalDate dateFinContrat, final String fonction)
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (id == null || id.equals("")) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du non-permanent ne peut pas être null ou vide");
		}
		if (nom == null || nom.equals("")) {
			throw new ChaineDeCaracteresNullOuVide("le nom ne peut pas être null ou vide");
		}
		if (prenom == null || prenom.equals("")) {
			throw new ChaineDeCaracteresNullOuVide("le prénom ne peut pas être null ou vide");
		}
		if (dateEmbauche == null) {
			throw new OperationImpossible("la date d'embauche ne peut pas être null");
		}
		if (dateFinContrat == null) {
			throw new OperationImpossible("la date de fin de contrat ne peut pas être null");
		}
		if (Datutil.dateEstAvant(dateFinContrat, dateEmbauche)) {
			throw new OperationImpossible(
					"la date de fin de contrat doit être après la date d'embauche");
		}
		if (fonction == null || fonction.equals("")) {
			throw new ChaineDeCaracteresNullOuVide("la fonction du permanent ne peut pas être null ou vide");
		}
		Fonction f = Fonction.getFonction(fonction);
		if (!f.equals(Fonction.DOCTORAT) && !f.equals(Fonction.POST_DOCTORAT)
				&& !f.equals(Fonction.INGENIERIE_RECHERCHE) && !f.equals(Fonction.STAGE)) {
			throw new OperationImpossible("erreur de fonction pour un non-permanent");
		}
		if (employes.containsKey(id)) {
			throw new OperationImpossible("employé déjà existants avec identifiant '" + id + "'");
		}
		Employe nouveau = null;
		nouveau = new Employe(id, nom, prenom, dateEmbauche, dateFinContrat, f);
		employes.put(id, nouveau);
		assert invariant();
	}

	/**
	 * liste les employés dans une liste de chaînes de caractères.
	 * 
	 * @return la liste de chaînes de caractères.
	 */
	public List<String> listerEmployes() {
		return employes.values().stream().map(Employe::toString).collect(Collectors.toList());
	}

	/**
	 * liste les employés permanents dans une liste de chaînes de caractères.
	 * 
	 * @return la liste de chaînes de caractères à afficher.
	 */
	public List<String> listerEmployesPermanents() {
		return employes.values().stream().filter(e -> e.getFonction().getTypeFonction().equals(TypeFonction.PERMANENT))
				.map(Employe::toString).collect(Collectors.toList());
	}

	/**
	 * liste les employés non-permanents dans une liste de chaînes de caractères.
	 * 
	 * @return la chaîne de caractères à afficher.
	 */
	public List<String> listerEmployesNonPermanents() {
		return employes.values().stream()
				.filter(e -> e.getFonction().getTypeFonction().equals(TypeFonction.NON_PERMANENT))
				.map(Employe::toString).collect(Collectors.toList());
	}
	
	/**
	 * liste les employés dans une chaîne de caractères.
	 * 
	 * @return la chaîne de caractères à afficher.
	 */
	public String listerEmploye() {
		return employes.values().stream()
				.map(Employe::toString)
				.collect(Collectors.joining("\n", "Liste des bureaux: [", "]"));
	}
	
	/**
	 * chercherEmploye cherche un Employe dans la liste des employés
	 * 
	 * @param identifiant de l'employé à chercher
	 * @return l'employé correspondant au nom dans la collection
	 */
	private Optional<Employe> chercherEmploye(final String identifiant){
		return employes.values().stream()
				.filter(g -> g.getId().equals(identifiant))
				.findFirst();
	}
}
