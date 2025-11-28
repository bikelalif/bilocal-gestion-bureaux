package fr.ensiie.gelo.bilocal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import fr.ensiie.gelo.bilocal.exception.ChaineDeCaracteresNullOuVide;
import fr.ensiie.gelo.bilocal.exception.OperationImpossible;
import fr.ensiie.gelo.bilocal.util.Datutil;

/**
 * Cette classe définit la façade du système BiLOCAL.
 * 
 * BiLOCAL est un logiciel de gestion de bureaux en situation de bilocalisation
 * pour un département d'une école d'ingénieur possédant deux sites.
 */
public class BiLOCAL {

	/**
	 * Maximum de places dans un bureau de permanents.
	 */
	public static final int MAX_PERMANENTS_PAR_BUREAU = 2;
	
	/**
	 * Maximum de places dans un bureau de non-permanents.
	 */
	public static final int MAX_NON_PERMANENTS_PAR_BUREAU = 6;
	
	/**
	 * La collection des sites.
	 */
	private final Map<String, Site> sites;
	
	/**
	 * La collection des employés.
	 */
	private final Map<String, Employe> employes;
	
	/**
	 * La collection des affectations.
	 */
	private final Map<String, Affectation> affectations;

	/**
	 * Construit la façade BiLOCAL.
	 */
	public BiLOCAL() {
		//On préfère des dictionnaires car cela simplifie les recherchesmi
		sites = new HashMap<>();
		employes = new HashMap<>();
		affectations = new HashMap<>();
		assert invariant();
	}

	/**
	 * Teste si l'invariant est vérifié.
	 * 
	 * @return true si l'invariant est vérifié.
	 */
	public final boolean invariant() {
		return sites != null 
			&& employes != null 
			&& affectations != null;
	}
	
	/**
	 * Ajoute un site au système.
	 * 
	 * @param id l'identifiant unique du site
	 * @param nom le nom du site
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant ou le nom est null ou vide
	 * @throws OperationImpossible si un site avec cet identifiant existe déjà
	 *                             ou si le nombre maximum de sites est atteint
	 */
	public void ajouterSite(final String id, final String nom) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (id == null || id.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du site ne peut pas être null ou vide");
		}
		if (nom == null || nom.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("le nom du site ne peut pas être null ou vide");
		}
		if (sites.containsKey(id)) {
			throw new OperationImpossible("un site avec l'identifiant '" + id + "' existe déjà");
		}
		// La vérification du nombre max de sites est faite dans le constructeur de Site
		Site site = new Site(id, nom, "Adresse à définir");
		sites.put(id, site);
		assert invariant();
	}
	
	/**
	 * Récupère un site par son identifiant.
	 * 
	 * @param id l'identifiant du site
	 * @return le site correspondant
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si le site n'existe pas
	 */
	public Site getSite(final String id) throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (id == null || id.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du site ne peut pas être null ou vide");
		}
		if (!sites.containsKey(id)) {
			throw new OperationImpossible("le site avec l'identifiant '" + id + "' n'existe pas");
		}
		return sites.get(id);
	}
	
	/**
	 * Liste tous les sites du système.
	 * 
	 * @return la liste des sites sous forme de chaînes de caractères
	 */
	public List<String> listerSites() {
		List<String> resultat = new ArrayList<>();
		for (Site site : sites.values()) {
			resultat.add(site.toString());
		}
		return resultat;
	}
	
	/**
	 * Ajoute un bureau pour permanents sur un site.
	 * 
	 * Contraintes pour un bureau de permanents :
	 * - 1 ou 2 places au total
	 * - Exactement 1 place fixe
	 * - Si 2 places : 1 fixe + 1 de passage
	 * 
	 * @param idSite l'identifiant du site
	 * @param idBureau l'identifiant du bureau
	 * @param nbPlacesFixes le nombre de places fixes (doit être 1)
	 * @param nbPlacesPassage le nombre de places de passage (0 ou 1)
	 * @return le bureau créé
	 * @throws ChaineDeCaracteresNullOuVide si un identifiant est null ou vide
	 * @throws OperationImpossible si le site n'existe pas ou si les contraintes ne sont pas respectées
	 */
	public Bureau ajouterBureauPermanent(final String idSite, final String idBureau, 
			final int nbPlacesFixes, final int nbPlacesPassage) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (idSite == null || idSite.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du site ne peut pas être null ou vide");
		}
		if (idBureau == null || idBureau.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du bureau ne peut pas être null ou vide");
		}
		
		Site site = getSite(idSite);
		
		// Vérifier que le bureau n'existe pas déjà
		for (Bureau b : site.getBureaux()) {
			if (b.getId().equals(idBureau)) {
				throw new OperationImpossible("un bureau avec l'identifiant '" + idBureau + "' existe déjà sur ce site");
			}
		}
		
		// Créer le bureau (les contraintes sont vérifiées dans le constructeur de Bureau)
		Bureau bureau = new Bureau(idBureau, TypeBureau.PERMANENTS, nbPlacesFixes, nbPlacesPassage, site);
		site.ajouterBureau(bureau);
		
		assert invariant();
		return bureau;
	}
	
	/**
	 * Ajoute un bureau pour non-permanents sur un site.
	 * 
	 * Contraintes pour un bureau de non-permanents :
	 * - Maximum 6 places au total
	 * - Répartition libre entre places fixes et places de passage
	 * 
	 * @param idSite l'identifiant du site
	 * @param idBureau l'identifiant du bureau
	 * @param nbPlacesFixes le nombre de places fixes
	 * @param nbPlacesPassage le nombre de places de passage
	 * @return le bureau créé
	 * @throws ChaineDeCaracteresNullOuVide si un identifiant est null ou vide
	 * @throws OperationImpossible si le site n'existe pas ou si les contraintes ne sont pas respectées
	 */
	public Bureau ajouterBureauNonPermanent(final String idSite, final String idBureau, 
			final int nbPlacesFixes, final int nbPlacesPassage) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (idSite == null || idSite.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du site ne peut pas être null ou vide");
		}
		if (idBureau == null || idBureau.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du bureau ne peut pas être null ou vide");
		}
		
		Site site = getSite(idSite);
		
		// Vérifier que le bureau n'existe pas déjà
		for (Bureau b : site.getBureaux()) {
			if (b.getId().equals(idBureau)) {
				throw new OperationImpossible("un bureau avec l'identifiant '" + idBureau + "' existe déjà sur ce site");
			}
		}
		
		// Créer le bureau (les contraintes sont vérifiées dans le constructeur de Bureau)
		Bureau bureau = new Bureau(idBureau, TypeBureau.NON_PERMANENTS, nbPlacesFixes, nbPlacesPassage, site);
		site.ajouterBureau(bureau);
		
		assert invariant();
		return bureau;
	}
	
	/**
	 * Liste les bureaux d'un site.
	 * 
	 * @param idSite l'identifiant du site
	 * @return la liste des bureaux sous forme de chaînes de caractères
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si le site n'existe pas
	 */
	public List<String> listerBureaux(final String idSite) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		Site site = getSite(idSite);
		List<String> resultat = new ArrayList<>();
		for (Bureau bureau : site.getBureaux()) {
			resultat.add(bureau.toString());
		}
		return resultat;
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
		switch (f) {
			case DIRECTION_DEPARTEMENT:
			case DIRECTION_ADJOINTE_DEPARTEMENT:
			case ASSISTANCE_GESTION:
			case ENSEIGNEMENT_RECHERCHE:
				// Fonctions valides pour un permanent
				break;
			default:
				throw new OperationImpossible("erreur de fonction pour un permanent");
		}
		if (employes.containsKey(id)) {
			throw new OperationImpossible("employé avec identifiant '" + id + "'");
		}
		Employe nouveau;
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
		switch (f) {
			case DOCTORAT:
			case POST_DOCTORAT:
			case INGENIERIE_RECHERCHE:
			case STAGE:
				// Fonctions valides pour un non-permanent
				break;
			default:
				throw new OperationImpossible("erreur de fonction pour un non-permanent");
		}
		if (employes.containsKey(id)) {
			throw new OperationImpossible("employé déjà existants avec identifiant '" + id + "'");
		}
		Employe nouveau;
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
		List<String> resultat = new ArrayList<>();
		for (Employe employe : employes.values()) {
			resultat.add(employe.toString());
		}
		return resultat;
	}

	/**
	 * liste les employés permanents dans une liste de chaînes de caractères.
	 * 
	 * @return la liste de chaînes de caractères à afficher.
	 */
	public List<String> listerEmployesPermanents() {
		List<String> resultat = new ArrayList<>();
		for (Employe employe : employes.values()) {
			if (employe.getFonction().getTypeFonction().equals(TypeFonction.PERMANENT)) {
				resultat.add(employe.toString());
			}
		}
		return resultat;
	}

	/**
	 * liste les employés non-permanents dans une liste de chaînes de caractères.
	 * 
	 * @return la chaîne de caractères à afficher.
	 */
	public List<String> listerEmployesNonPermanents() {
		List<String> resultat = new ArrayList<>();
		for (Employe employe : employes.values()) {
			if (employe.getFonction().getTypeFonction().equals(TypeFonction.NON_PERMANENT)) {
				resultat.add(employe.toString());
			}
		}
		return resultat;
	}
	
	/**
	 * liste les employés dans une chaîne de caractères.
	 * 
	 * @return la chaîne de caractères à afficher.
	 */
	public String listerEmploye() {
		StringBuilder sb = new StringBuilder("Liste des employés: [");
		boolean premier = true;
		for (Employe employe : employes.values()) {
			if (!premier) {
				sb.append("\n");
			}
			sb.append(employe.toString());
			premier = false;
		}
		sb.append("]");
		return sb.toString();
	}
	
	// ========================================================================
	// GESTION DES AFFECTATIONS
	// ========================================================================
	
	/**
	 * Recherche une place par son identifiant dans tous les sites.
	 * 
	 * @param idPlace l'identifiant de la place
	 * @return la place trouvée
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si la place n'existe pas
	 */
	private Place chercherPlace(final String idPlace) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (idPlace == null || idPlace.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant de la place ne peut pas être null ou vide");
		}
		
		for (Site site : sites.values()) {
			for (Bureau bureau : site.getBureaux()) {
				for (Place place : bureau.getPlaces()) {
					if (place.getId().equals(idPlace)) {
						return place;
					}
				}
			}
		}
		throw new OperationImpossible("la place avec l'identifiant '" + idPlace + "' n'existe pas");
	}
	
	/**
	 * Recherche un bureau par son identifiant dans tous les sites.
	 * 
	 * @param idBureau l'identifiant du bureau
	 * @return le bureau trouvé
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si le bureau n'existe pas
	 */
	private Bureau chercherBureau(final String idBureau) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (idBureau == null || idBureau.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du bureau ne peut pas être null ou vide");
		}
		
		for (Site site : sites.values()) {
			for (Bureau bureau : site.getBureaux()) {
				if (bureau.getId().equals(idBureau)) {
					return bureau;
				}
			}
		}
		throw new OperationImpossible("le bureau avec l'identifiant '" + idBureau + "' n'existe pas");
	}
	
	/**
	 * Recherche un employé par son identifiant.
	 * 
	 * @param idEmploye l'identifiant de l'employé
	 * @return l'employé trouvé
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si l'employé n'existe pas
	 */
	private Employe chercherEmploye(final String idEmploye) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (idEmploye == null || idEmploye.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant de l'employé ne peut pas être null ou vide");
		}
		if (!employes.containsKey(idEmploye)) {
			throw new OperationImpossible("l'employé avec l'identifiant '" + idEmploye + "' n'existe pas");
		}
		return employes.get(idEmploye);
	}
	
	/**
	 * Valide les contraintes de compatibilité type employé / type bureau.
	 * Les autres contraintes (quota, disponibilité) sont vérifiées par Employe.
	 * 
	 * @param employe l'employé concerné
	 * @param place la place à affecter
	 * @throws OperationImpossible si la compatibilité n'est pas respectée
	 */
	private void validerCompatibiliteTypeBureauEmploye(final Employe employe, final Place place) 
			throws OperationImpossible {
		
		// Vérifier la compatibilité type employé / type bureau
		TypeFonction typeFonction = employe.getFonction().getTypeFonction();
		TypeBureau typeBureau = place.getBureau().getTypeBureau();
		
		if (typeFonction == TypeFonction.PERMANENT && typeBureau != TypeBureau.PERMANENTS) {
			throw new OperationImpossible(
				"un employé permanent ne peut être affecté qu'à un bureau de permanents");
		}
		if (typeFonction == TypeFonction.NON_PERMANENT && typeBureau != TypeBureau.NON_PERMANENTS) {
			throw new OperationImpossible(
				"un employé non-permanent ne peut être affecté qu'à un bureau de non-permanents");
		}
	}
	
	/**
	 * Affecte une place fixe à un employé.
	 * 
	 * Contraintes :
	 * - Les managers peuvent avoir 1 place fixe par site (max 2)
	 * - Les autres employés peuvent avoir 1 seule place fixe
	 * - Un permanent doit être dans un bureau de permanents
	 * - Un non-permanent doit être dans un bureau de non-permanents
	 * 
	 * @param idEmploye l'identifiant de l'employé
	 * @param idPlace l'identifiant de la place fixe
	 * @return l'affectation créée
	 * @throws ChaineDeCaracteresNullOuVide si un identifiant est null ou vide
	 * @throws OperationImpossible si les contraintes ne sont pas respectées
	 */
	public Affectation affecterPlaceFixe(final String idEmploye, final String idPlace) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		Employe employe = chercherEmploye(idEmploye);
		Place place = chercherPlace(idPlace);
		
		// Vérifier la compatibilité type employé / type bureau
		validerCompatibiliteTypeBureauEmploye(employe, place);
		
		// Déléguer à Employe qui vérifie toutes les contraintes (quota, disponibilité, etc.)
		Affectation affectation = employe.affecterPlaceFixe(place, Datutil.aujourdhui());
		
		// Enregistrer l'affectation dans la façade
		affectations.put(affectation.getId(), affectation);
		
		assert invariant();
		return affectation;
	}
	
	/**
	 * Affecte une place de passage à un employé pour une période donnée.
	 * 
	 * Contraintes :
	 * - La date de début ne peut pas être antérieure à aujourd'hui
	 * - La date de fin doit être >= date de début (si définie)
	 * - La place doit être disponible pour la période
	 * 
	 * @param idEmploye l'identifiant de l'employé
	 * @param idPlace l'identifiant de la place de passage
	 * @param dateDebut la date de début de la période
	 * @param dateFin la date de fin de la période (peut être null pour période ouverte)
	 * @return l'affectation créée
	 * @throws ChaineDeCaracteresNullOuVide si un identifiant est null ou vide
	 * @throws OperationImpossible si les contraintes ne sont pas respectées
	 */
	public Affectation affecterPlacePassage(final String idEmploye, final String idPlace,
			final LocalDate dateDebut, final LocalDate dateFin) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (dateDebut == null) {
			throw new OperationImpossible("la date de début ne peut pas être null");
		}
		
		Employe employe = chercherEmploye(idEmploye);
		Place place = chercherPlace(idPlace);
		
		// Vérifier la compatibilité type employé / type bureau
		validerCompatibiliteTypeBureauEmploye(employe, place);
		
		// Déléguer à Employe qui vérifie toutes les contraintes (type place, disponibilité, etc.)
		Affectation affectation = employe.affecterPlacePassage(place, dateDebut, dateFin);
		
		// Enregistrer l'affectation dans la façade
		affectations.put(affectation.getId(), affectation);
		
		assert invariant();
		return affectation;
	}
	
	/**
	 * Libère une place en terminant l'affectation.
	 * 
	 * Pour une place de passage : retire l'affectation
	 * Pour une place fixe : termine l'affectation (non implémenté dans ce sprint)
	 * 
	 * @param idAffectation l'identifiant de l'affectation à libérer
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si l'affectation n'existe pas ou si c'est une place fixe
	 */
	public void libererPlace(final String idAffectation) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (idAffectation == null || idAffectation.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant de l'affectation ne peut pas être null ou vide");
		}
		if (!affectations.containsKey(idAffectation)) {
			throw new OperationImpossible("l'affectation '" + idAffectation + "' n'existe pas");
		}
		
		Affectation affectation = affectations.get(idAffectation);
		Employe employe = affectation.getEmploye();
		
		// Déléguer à Employe qui vérifie les contraintes (type place, etc.)
		employe.libererPlacePassage(affectation);
		
		// Retirer l'affectation de la façade
		affectations.remove(idAffectation);
		
		assert invariant();
	}
	
	/**
	 * Consulte les affectations d'un employé.
	 * 
	 * @param idEmploye l'identifiant de l'employé
	 * @return la liste des affectations sous forme de chaînes de caractères
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si l'employé n'existe pas
	 */
	public List<String> consulterAffectations(final String idEmploye) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		Employe employe = chercherEmploye(idEmploye);
		// Déléguer à Employe.consulterMesAffectations()
		return employe.consulterMesAffectations();
	}
	
	/**
	 * Consulte les places disponibles d'un bureau pour une date donnée.
	 * 
	 * @param idBureau l'identifiant du bureau
	 * @param date la date pour laquelle vérifier la disponibilité
	 * @return la liste des places disponibles
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si le bureau n'existe pas ou si la date est null
	 */
	public List<Place> consulterDisponibilites(final String idBureau, final LocalDate date) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		if (idBureau == null || idBureau.isEmpty()) {
			throw new ChaineDeCaracteresNullOuVide("l'identifiant du bureau ne peut pas être null ou vide");
		}
		if (date == null) {
			throw new OperationImpossible("la date ne peut pas être null");
		}
		
		// Utiliser chercherBureau pour trouver le bureau
		Bureau bureau = chercherBureau(idBureau);
		
		// Déléguer à Bureau.getPlacesDisponibles()
		return bureau.getPlacesDisponibles(date, null);
	}
	
	/**
	 * Liste les disponibilités d'un bureau sous forme de chaînes de caractères.
	 * 
	 * @param idBureau l'identifiant du bureau
	 * @param date la date pour laquelle vérifier la disponibilité
	 * @return la liste des places disponibles sous forme de chaînes
	 * @throws ChaineDeCaracteresNullOuVide si l'identifiant est null ou vide
	 * @throws OperationImpossible si le bureau n'existe pas
	 */
	public List<String> listerDisponibilites(final String idBureau, final LocalDate date) 
			throws ChaineDeCaracteresNullOuVide, OperationImpossible {
		List<String> resultat = new ArrayList<>();
		for (Place place : consulterDisponibilites(idBureau, date)) {
			resultat.add(place.toString());
		}
		return resultat;
	}
	
}
