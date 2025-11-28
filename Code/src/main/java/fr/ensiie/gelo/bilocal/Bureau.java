package fr.ensiie.gelo.bilocal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import fr.ensiie.gelo.bilocal.exception.OperationImpossible;

/**
 * Représente un bureau dans le système BiLOCAL.
 * 
 * Un bureau contient plusieurs places (fixes et/ou de passage) et est situé sur un site.
 * Les bureaux sont de deux types : PERMANENTS ou NON_PERMANENTS, avec des contraintes différentes.
 * 
 * Contraintes :
 * - Bureau PERMANENTS : 1 ou 2 places dont exactement 1 place fixe
 * - Bureau NON_PERMANENTS : maximum 6 places (fixes ou passage au choix)
 */
public class Bureau {
	
	/**
	 * Identifiant unique du bureau.
	 */
	private final String id;
	
	/**
	 * Type du bureau : PERMANENTS ou NON_PERMANENTS.
	 * Détermine les contraintes sur le nombre et le type de places.
	 */
	private TypeBureau typeBureau;
	
	/**
	 * Nombre de places fixes dans le bureau.
	 * Places à affectation permanente (sans limite de temps).
	 */
	private int nbPlacesFixes;
	
	/**
	 * Nombre de places de passage dans le bureau.
	 * Places à affectation temporaire (avec période définie).
	 */
	private int nbPlacesPassage;
	
	/**
	 * Liste des places présentes dans ce bureau.
	 * Contient nbPlacesFixes places de type FIXE et nbPlacesPassage places de type PASSAGE.
	 */
	private List<Place> places;
	
	/**
	 * Site sur lequel se trouve ce bureau.
	 */
	private Site site;
	
	/**
	 * Constructeur d'un bureau.
	 * 
	 * @param id l'identifiant unique du bureau (non null, non vide)
	 * @param typeBureau le type de bureau (PERMANENTS ou NON_PERMANENTS, non null)
	 * @param nbPlacesFixes le nombre de places fixes (≥ 0)
	 * @param nbPlacesPassage le nombre de places de passage (≥ 0)
	 * @param site le site où se trouve le bureau (non null)
	 * @throws IllegalArgumentException si les paramètres sont invalides
	 * @throws OperationImpossible si les contraintes métier ne sont pas respectées
	 */
	public Bureau(final String id, final TypeBureau typeBureau, final int nbPlacesFixes, 
				  final int nbPlacesPassage, final Site site) throws OperationImpossible {
		// Validation de l'identifiant
		if (id == null || id.equals("")) {
			throw new IllegalArgumentException("l'identifiant du bureau ne peut pas être null ou vide");
		}
		// Validation du type de bureau
		if (typeBureau == null) {
			throw new IllegalArgumentException("le type de bureau ne peut pas être null");
		}
		// Validation du site
		if (site == null) {
			throw new IllegalArgumentException("le site ne peut pas être null");
		}
		// Validation des nombres de places
		if (nbPlacesFixes < 0) {
			throw new IllegalArgumentException("le nombre de places fixes ne peut pas être négatif");
		}
		if (nbPlacesPassage < 0) {
			throw new IllegalArgumentException("le nombre de places de passage ne peut pas être négatif");
		}
		
		this.id = id;
		this.typeBureau = typeBureau;
		this.nbPlacesFixes = nbPlacesFixes;
		this.nbPlacesPassage = nbPlacesPassage;
		this.site = site;
		this.places = new ArrayList<>();
		
		// Vérifier les contraintes métier selon le type de bureau
		verifierContraintes();
		
		// Créer les places selon les spécifications
		creerPlaces();
		
		// Vérification de l'invariant
		assert invariant();
	}
	
	/**
	 * Vérifie les contraintes métier selon le type de bureau.
	 * 
	 * Pour PERMANENTS :
	 * - Nombre total de places : 1 ou 2
	 * - Nombre de places fixes : exactement 1
	 * 
	 * Pour NON_PERMANENTS :
	 * - Nombre total de places : maximum 6
	 * 
	 * @throws OperationImpossible si les contraintes ne sont pas respectées
	 */
	public final void verifierContraintes() throws OperationImpossible {
		int nbPlacesTotales = nbPlacesFixes + nbPlacesPassage;
		
		if (typeBureau == TypeBureau.PERMANENTS) {
			// Contrainte 1 : un bureau de permanents contient 1 ou 2 places
			if (nbPlacesTotales < 1 || nbPlacesTotales > 2) {
				throw new OperationImpossible(
					"un bureau permanents doit contenir 1 ou 2 places (actuellement : " 
					+ nbPlacesTotales + ")");
			}
			// Contrainte 2 : exactement 1 place fixe
			if (nbPlacesFixes != 1) {
				throw new OperationImpossible(
					"un bureau permanents doit avoir exactement 1 place fixe (actuellement : " 
					+ nbPlacesFixes + ")");
			}
		} else if (typeBureau == TypeBureau.NON_PERMANENTS) {
			// Contrainte : maximum 6 places au total
			if (nbPlacesTotales > 6) {
				throw new OperationImpossible(
					"un bureau de non-permanents doit contenir au maximum 6 places (actuellement : " 
					+ nbPlacesTotales + ")");
			}
			// Vérifier qu'il y a au moins une place
			if (nbPlacesTotales < 1) {
				throw new OperationImpossible("un bureau doit contenir au moins 1 place");
			}
		}
	}
	
	/**
	 * Crée les places du bureau selon les spécifications.
	 * Génère nbPlacesFixes places de type FIXE et nbPlacesPassage places de type PASSAGE.
	 */
	private void creerPlaces() {
		// Créer les places fixes
		for (int i = 1; i <= nbPlacesFixes; i++) {
			//Avec ce système, chaque id est unique.
			String placeId = id + "_FIXE_" + i;
			Place place = new Place(placeId, TypePlace.FIXE, this);
			places.add(place);
		}
		// Créer les places de passage
		for (int i = 1; i <= nbPlacesPassage; i++) {
			String placeId = id + "_PASSAGE_" + i;
			Place place = new Place(placeId, TypePlace.PASSAGE, this);
			places.add(place);
		}
	}
	
	/**
	 * Vérifie l'invariant de la classe Bureau.
	 * 
	 * @return true si l'invariant est respecté
	 */
	public final boolean invariant() {
		return id != null && !id.equals("") 
			&& typeBureau != null 
			&& nbPlacesFixes >= 0 
			&& nbPlacesPassage >= 0
			&& site != null
			&& places != null
			&& places.size() == (nbPlacesFixes + nbPlacesPassage);
	}
	
	/**
	 * Obtient l'identifiant du bureau.
	 * 
	 * @return l'identifiant unique du bureau
	 */
	public String getId() {
		return id;
	}
	
	/**
	 * Obtient le type du bureau.
	 * 
	 * @return le type de bureau (PERMANENTS ou NON_PERMANENTS)
	 */
	public TypeBureau getTypeBureau() {
		return typeBureau;
	}
	
	/**
	 * Obtient le nombre de places fixes.
	 * 
	 * @return le nombre de places fixes
	 */
	public int getNbPlacesFixes() {
		return nbPlacesFixes;
	}
	
	/**
	 * Obtient le nombre de places de passage.
	 * 
	 * @return le nombre de places de passage
	 */
	public int getNbPlacesPassage() {
		return nbPlacesPassage;
	}
	
	/**
	 * Obtient la liste des places du bureau.
	 * 
	 * @return une copie de la liste des places
	 */
	public List<Place> getPlaces() {
		//on évite l'encapsulation.
		return new ArrayList<>(places);
	}
	
	/**
	 * Obtient le site où se trouve le bureau.
	 * 
	 * @return le site du bureau
	 */
	public Site getSite() {
		return site;
	}
	
	/**
	 * Modifie le nombre de places du bureau.
	 * Cette méthode permet les évolutions futures du logiciel.
	 * 
	 * @param nbFixes le nouveau nombre de places fixes
	 * @param nbPassage le nouveau nombre de places de passage
	 * @throws OperationImpossible si les nouvelles valeurs ne respectent pas les contraintes
	 */
	public void modifierNombrePlaces(final int nbFixes, final int nbPassage) throws OperationImpossible {
		// Sauvegarder les anciennes valeurs au cas où
		int ancienNbFixes = this.nbPlacesFixes;
		int ancienNbPassage = this.nbPlacesPassage;
		
		// Appliquer les nouvelles valeurs temporairement
		this.nbPlacesFixes = nbFixes;
		this.nbPlacesPassage = nbPassage;
		
		try {
			// Vérifier que les contraintes sont toujours respectées
			verifierContraintes();
			
			// Recréer les places avec les nouvelles valeurs
			places.clear();
			creerPlaces();
			
		} catch (OperationImpossible e) {
			// Restaurer les anciennes valeurs en cas d'échec
			this.nbPlacesFixes = ancienNbFixes;
			this.nbPlacesPassage = ancienNbPassage;
			throw e;
		}
		
		assert invariant();
	}
	
	/**
	 * Change le type d'occupant du bureau.
	 * Cette méthode permet les évolutions futures du logiciel.
	 * 
	 * @param nouveauType le nouveau type de bureau
	 * @throws OperationImpossible si le changement viole les contraintes du nouveau type
	 */
	public void changerTypeBureau(final TypeBureau nouveauType) throws OperationImpossible {
		if (nouveauType == null) {
			throw new IllegalArgumentException("le nouveau type ne peut pas être null");
		}
		
		// Sauvegarder l'ancien type
		TypeBureau ancienType = this.typeBureau;
		
		// Appliquer le nouveau type temporairement
		this.typeBureau = nouveauType;
		
		try {
			// Vérifier que les contraintes du nouveau type sont respectées
			verifierContraintes();
		} catch (OperationImpossible e) {
			// Restaurer l'ancien type en cas d'échec
			this.typeBureau = ancienType;
			throw new OperationImpossible(
				"impossible de changer le type de bureau");
		}
		
		assert invariant();
	}
	
	/**
	 * Obtient les places disponibles pour une date donnée et un type de place.
	 * 
	 * @param date la date pour laquelle vérifier la disponibilité
	 * @param typePlace le type de place recherché (FIXE ou PASSAGE), null pour tous types
	 * @return la liste des places disponibles
	 */
	public List<Place> getPlacesDisponibles(final LocalDate date, final TypePlace typePlace) {
		if (date == null) {
			throw new IllegalArgumentException("la date ne peut pas être null");
		}
		
		List<Place> placesDisponibles = new ArrayList<>();
		
		for (Place place : places) {
			// Vérifier le type de place si spécifié
			if (typePlace != null && place.getTypePlace() != typePlace) {
				continue; // Cette place n'est pas du bon type
			}
			
			// Vérifier si la place est disponible à cette date
			if (place.estDisponible(date)) {
				placesDisponibles.add(place);
			}
		}
		
		return placesDisponibles;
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
		if (!(obj instanceof Bureau)) {
			return false;
		}
		Bureau other = (Bureau) obj;
		return Objects.equals(id, other.id);
	}
	
	@Override
	public String toString() {
		return "Bureau [id=" + id + ", type=" + typeBureau 
				+ ", places fixes=" + nbPlacesFixes 
				+ ", places passage=" + nbPlacesPassage 
				+ ", site=" + site.getId() + "]";
	}
}
