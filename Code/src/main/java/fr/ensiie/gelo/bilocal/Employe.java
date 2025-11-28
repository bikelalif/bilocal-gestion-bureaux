package fr.ensiie.gelo.bilocal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import fr.ensiie.gelo.bilocal.exception.OperationImpossible;
import fr.ensiie.gelo.bilocal.util.Datutil;

public class Employe {
	private final String id;

	private String nom;

	private String prenom;

	private LocalDate dateEmbauche;

	private LocalDate dateFinContrat;

	private Fonction fonction;
	
	/**
	 * Liste des affectations de l'employé aux différentes places.
	 * Ajouté pour le Sprint 1 - gestion des affectations de places.
	 */
	private List<Affectation> affectations;

	public Employe(final String id, final String nom, final String prenom, final LocalDate dateEmbauche,
			final Fonction fonction) {
		if (id == null || id.equals("")) {
			throw new IllegalArgumentException("l'identifiant ne peut pas être null ou vide");
		}
		if (nom == null || nom.equals("")) {
			throw new IllegalArgumentException("le nom ne peut pas être null ou vide");
		}
		if (prenom == null || prenom.equals("")) {
			throw new IllegalArgumentException("le prénom ne peut pas être null ou vide");
		}
		if (dateEmbauche == null) {
			throw new IllegalArgumentException("la date d'embauche ne peut pas être null");
		}
		if (fonction == null) {
			throw new IllegalArgumentException("la fonction ne peut pas être null");
		}
		if (!fonction.equals(Fonction.DIRECTION_DEPARTEMENT)
				&& !fonction.equals(Fonction.DIRECTION_ADJOINTE_DEPARTEMENT)
				&& !fonction.equals(Fonction.ASSISTANCE_GESTION) && !fonction.equals(Fonction.ENSEIGNEMENT_RECHERCHE)) {
			throw new IllegalArgumentException("erreur de fonction pour un permanent");
		}
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.dateEmbauche = dateEmbauche;
		this.fonction = fonction;
		this.affectations = new ArrayList<>();
		assert invariant();
	}

	public Employe(final String id, final String nom, final String prenom, final LocalDate dateEmbauche,
			final LocalDate dateFinContrat, final Fonction fonction) {
		if (id == null || id.equals("")) {
			throw new IllegalArgumentException("l'identifiant ne peut pas être null ou vide");
		}
		if (nom == null || nom.equals("")) {
			throw new IllegalArgumentException("le nom ne peut pas être null ou vide");
		}
		if (prenom == null || prenom.equals("")) {
			throw new IllegalArgumentException("le prénom ne peut pas être null ou vide");
		}
		if (dateEmbauche == null) {
			throw new IllegalArgumentException("la date d'embauche ne peut pas être null");
		}
		if (dateFinContrat == null) {
			throw new IllegalArgumentException("la date de fin de contrat ne peut pas être null");
		}
		if (fonction == null) {
			throw new IllegalArgumentException("la fonction ne peut pas être null");
		}
		if (!fonction.equals(Fonction.DOCTORAT) && !fonction.equals(Fonction.POST_DOCTORAT)
				&& !fonction.equals(Fonction.INGENIERIE_RECHERCHE) && !fonction.equals(Fonction.STAGE)) {
			throw new IllegalArgumentException("erreur de fonction pour un non-permanent");
		}
		if (Datutil.dateEstAvant(dateFinContrat, dateEmbauche)) {
			throw new IllegalArgumentException("la date de fin de contrat ne peut pas être avant la date d'embauche");
		}
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.dateEmbauche = dateEmbauche;
		this.fonction = fonction;
		this.dateFinContrat = dateFinContrat;
		this.affectations = new ArrayList<>();
		assert invariant();
	}

	public final boolean invariant() {
		return id != null && !id.equals("")
			&& nom != null && !nom.equals("")
			&& prenom != null && !prenom.equals("")
			&& dateEmbauche != null
			&& fonction != null
			&& affectations != null;
	}

	public String getId() {
		return id;
	}

	public String getNom() {
		return nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public LocalDate getDateEmbauche() {
		return dateEmbauche;
	}

	public Optional<LocalDate> getDateFinContrat() {
		return Optional.ofNullable(dateFinContrat);
	}

	public Fonction getFonction() {
		return fonction;
	}


	public TypeFonction getTypeFonction() {
		return fonction.getTypeFonction();
	}
	
	/**
	 * Vérifie si l'employé est un manager (direction ou direction adjointe).
	 * Les managers ont des droits spéciaux : ils peuvent avoir une place fixe sur chaque site.
	 * 
	 * @return true si l'employé est un manager, false sinon
	 */
	public boolean estManager() {
		return fonction == Fonction.DIRECTION_DEPARTEMENT 
			|| fonction == Fonction.DIRECTION_ADJOINTE_DEPARTEMENT;
	}


	public void changerNonPermanentVersPermanent(final LocalDate dateEmbauche, final Fonction fonction)
			throws OperationImpossible {
		if (id == null || id.equals("")) {
			throw new IllegalArgumentException("l'identifiant ne peut pas être null ou vide");
		}
		if (dateEmbauche == null) {
			throw new IllegalArgumentException("la date d'embauche ne peut pas être null");
		}
		if (fonction == null) {
			throw new IllegalArgumentException("la fonction ne peut pas être null");
		}
		if (!fonction.equals(Fonction.DIRECTION_DEPARTEMENT)
				&& !fonction.equals(Fonction.DIRECTION_ADJOINTE_DEPARTEMENT)
				&& !fonction.equals(Fonction.ASSISTANCE_GESTION) && !fonction.equals(Fonction.ENSEIGNEMENT_RECHERCHE)) {
			throw new OperationImpossible("la nouvelle fonction n'est pas une fonction de permanent");
		}
		if (!this.fonction.equals(Fonction.DOCTORAT) && !this.fonction.equals(Fonction.POST_DOCTORAT)
				&& !this.fonction.equals(Fonction.INGENIERIE_RECHERCHE) && !this.fonction.equals(Fonction.STAGE)) {
			throw new OperationImpossible("l'ancienne fonction n'est pas une fonction de non-permanent");
		}
		this.dateEmbauche = dateEmbauche;
		this.dateFinContrat = null;
		this.fonction = fonction;
	}


	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Employe)) {
			return false;
		}
		Employe other = (Employe) obj;
		return Objects.equals(id, other.id);
	}

	@Override
	public String toString() {
		return "Employe [id=" + id + ", nom=" + nom + ", prenom=" + prenom + ", dateEmbauche=" + dateEmbauche
				+ ", dateFinContrat=" + dateFinContrat + ", fonction=" + fonction + "]";
	}
	
	/**
	 * Obtient la liste des affectations de l'employé.
	 * 
	 * @return une copie de la liste des affectations
	 */
	public List<Affectation> getAffectations() {
		return new ArrayList<>(affectations); //évite l'encapsulation
	}
	
	/**
	 * Affecte une place fixe à cet employé.
	 * 
	 * - Un employé normal ne peut avoir qu'une seule place fixe (sur un seul site)
	 * - Les managers (direction et direction adjointe) peuvent avoir une place fixe sur chaque site (max 2)
	 * 
	 * @param place la place fixe à affecter (doit être de type FIXE)
	 * @param dateDebut la date de début d'occupation
	 * @return l'affectation créée
	 * @throws OperationImpossible si la place n'est pas FIXE, si l'employé a déjà atteint son quota de places fixes,
	 *                             ou si la place n'est pas disponible
	 */
	public Affectation affecterPlaceFixe(final Place place, final LocalDate dateDebut) 
			throws OperationImpossible {
		if (place == null) {
			throw new IllegalArgumentException("la place ne peut pas être null");
		}
		if (dateDebut == null) {
			throw new IllegalArgumentException("la date de début ne peut pas être null");
		}
		
		// Vérifier que c'est bien une place fixe
		if (place.getTypePlace() != TypePlace.FIXE) {
			throw new OperationImpossible("seules les places fixes peuvent être affectées avec cette méthode");
		}
		
		// Vérifier le quota de places fixes selon la fonction
		int nbPlacesFixes = 0;
		for (Affectation a : affectations) {
			if (a.getPlace().getTypePlace() == TypePlace.FIXE) {
				nbPlacesFixes++;
			}
		}
		
		if (estManager() && nbPlacesFixes >= 2) {
			throw new OperationImpossible(
				"l'employé manager " + id + " possède déjà 2 places fixes (maximum autorisé pour un manager)");
		} else if (!estManager() && nbPlacesFixes >= 1) {
			throw new OperationImpossible(
				"l'employé " + id + " possède déjà une place fixe (maximum 1 autorisé pour un non-manager)");
		}
		
		// Vérifier qu'on n'affecte pas deux places fixes sur le même site
		if (estManager() && nbPlacesFixes == 1) {
			// Récupère le site où la place fixe existante est déja.
			Site siteExistant = null;
			for (Affectation a : affectations) {
				if (a.getPlace().getTypePlace() == TypePlace.FIXE) {
					siteExistant = a.getPlace().getBureau().getSite();
					break;
				}
			}
			// Vérifier que la nouvelle place est sur un site différent.
			if (siteExistant != null && siteExistant.equals(place.getBureau().getSite())) {
				throw new OperationImpossible(
					"l'employé manager " + id + " a déjà une place fixe sur le site " 
					+ siteExistant.getId() + " (un manager peut avoir max 1 place fixe par site)");
			}
		}
		
		// Vérifier que la place est disponible
		if (!place.estDisponible(dateDebut)) {
			throw new OperationImpossible("la place " + place.getId() + " n'est pas disponible");
		}
		
		// Créer l'affectation (sans date de fin pour une place fixe)
		String affectationId = "AFF_" + id + "_" + place.getId(); //créer l'id unique de l'affectation
		Affectation affectation = new Affectation(affectationId, this, place, dateDebut);
		
		// Ajouter l'affectation
		affectations.add(affectation);
		place.ajouterAffectation(affectation);
		
		return affectation;
	}
	
	/**
	 * Affecte une place de passage à cet employé pour une période donnée.
	 * 
	 * @param place la place de passage à affecter (doit être de type PASSAGE)
	 * @param dateDebut la date de début de la période
	 * @param dateFin la date de fin de la période (peut être null pour période ouverte)
	 * @return l'affectation créée
	 * @throws OperationImpossible si la place n'est pas de type PASSAGE,
	 *                             ou si la place n'est pas disponible pour cette période
	 */
	public Affectation affecterPlacePassage(final Place place, final LocalDate dateDebut, 
											final LocalDate dateFin) throws OperationImpossible {
		if (place == null) {
			throw new IllegalArgumentException("la place ne peut pas être null");
		}
		if (dateDebut == null) {
			throw new IllegalArgumentException("la date de début ne peut pas être null");
		}
		
		// Vérifier que c'est bien une place de passage
		if (place.getTypePlace() != TypePlace.PASSAGE) {
			throw new OperationImpossible("seules les places de passage peuvent être affectées avec cette méthode");
		}
		
		// Vérifier que la place est disponible pour la période
		if (!place.estDisponible(dateDebut, dateFin)) {
			throw new OperationImpossible(
				"la place " + place.getId() + " n'est pas disponible pour la période demandée");
		}
		
		// Créer l'affectation avec période
		String affectationId = "AFF_" + id + "_" + place.getId() + "_" + System.currentTimeMillis();
		Affectation affectation = new Affectation(affectationId, this, place, dateDebut, dateFin);
		
		// Ajouter l'affectation
		affectations.add(affectation);
		place.ajouterAffectation(affectation);
		
		return affectation;
	}
	
	/**
	 * Libère une place de passage en retirant l'affectation.
	 * Cette méthode ne peut être utilisée que pour les places de passage.
	 * 
	 * @param affectation l'affectation à libérer
	 * @throws OperationImpossible si l'affectation ne concerne pas cet employé
	 *                             ou si c'est une place fixe
	 */
	public void libererPlacePassage(final Affectation affectation) throws OperationImpossible {
		if (affectation == null) {
			throw new IllegalArgumentException("l'affectation ne peut pas être null");
		}
		
		// Vérifier que l'affectation concerne bien cet employé
		if (!affectation.getEmploye().equals(this)) {
			throw new OperationImpossible("l'affectation ne concerne pas cet employé");
		}
		
		// Vérifier que c'est une place de passage
		if (affectation.getPlace().getTypePlace() != TypePlace.PASSAGE) {
			throw new OperationImpossible("seules les places de passage peuvent être libérées (les places fixes sont permanentes)");
		}
		
		// Retirer l'affectation
		affectations.remove(affectation); //Cette méthode est héritée d'ArrayList
		affectation.getPlace().retirerAffectation(affectation);
	}
	
	/**
	 * Consulte toutes les affectations de l'employé.
	 * 
	 * @return la liste des affectations sous forme de chaînes de caractères
	 */
	public List<String> consulterMesAffectations() {
		List<String> affect_string = new ArrayList<>();
		for (Affectation affect : affectations) {
			affect_string.add(affect.toString()); //ajoute dans la liste les affectations lisible par l'utilisateur
		}
		return affect_string;
	}
	
	/**
	 * Consulte les bureaux où l'employé a des places affectées.
	 * 
	 * @return la liste des bureaux sous forme de chaînes de caractères
	 */
	public List<String> consulterMesBureaux() {
		List<Bureau> bureauxVus = new ArrayList<>();
		List<String> bureaux_string = new ArrayList<>();
		for (Affectation a : affectations) {
			Bureau bureau = a.getPlace().getBureau();
			if (!bureauxVus.contains(bureau)) {
				bureauxVus.add(bureau);
				bureaux_string.add(bureau.toString());
			}
		}
		return bureaux_string;
	}
	
	/**
	 * Vérifie la disponibilité des places sur un site pour une date donnée.
	 * 
	 * @param site le site à consulter
	 * @param date la date pour laquelle vérifier la disponibilité
	 * @return la liste des places disponibles
	 */
	public List<Place> verifierDisponibilite(final Site site, final LocalDate date) {
		if (site == null) {
			throw new IllegalArgumentException("le site ne peut pas être null");
		}
		if (date == null) {
			throw new IllegalArgumentException("la date ne peut pas être null");
		}
		
		List<Place> placesDisponibles = new ArrayList<>();
		
		// Parcourir tous les bureaux du site
		for (Bureau bureau : site.getBureaux()) {
			// Ajouter les places disponibles de ce bureau
			placesDisponibles.addAll(bureau.getPlacesDisponibles(date, null));
		}
		
		return placesDisponibles;
	}
}
