package fr.ensiie.gelo.bilocal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Représente une place dans un bureau du système BiLOCAL.
 * 
 * Une place est l'unité d'affectation dans le système de bilocalisation.
 * Chaque place peut être de type FIXE (affectation permanente) ou PASSAGE (affectation temporaire).
 * 
 * Une place peut avoir plusieurs affectations successives dans le temps (pour les places de passage)
 * ou une seule affectation permanente (pour les places fixes).
 */
public class Place {
	
	/**
	 * Identifiant unique de la place.
	 */
	private final String id;
	
	/**
	 * Type de la place : FIXE ou PASSAGE.
	 * Détermine le mode d'affectation (permanente ou temporaire).
	 */
	private final TypePlace typePlace;
	
	/**
	 * Bureau auquel appartient cette place.
	 */
	private final Bureau bureau;
	
	/**
	 * Liste des affectations de cette place.
	 * Pour une place FIXE : au maximum 1 affectation active
	 * Pour une place PASSAGE : plusieurs affectations successives possibles
	 */
	private List<Affectation> affectations;
	
	/**
	 * Constructeur d'une place.
	 * 
	 * @param id l'identifiant unique de la place (non null, non vide)
	 * @param typePlace le type de place (FIXE ou PASSAGE, non null)
	 * @param bureau le bureau auquel appartient la place (non null)
	 * @throws IllegalArgumentException si les paramètres sont invalides
	 */
	public Place(final String id, final TypePlace typePlace, final Bureau bureau) {
		// Validation de l'identifiant
		if (id == null || id.equals("")) {
			throw new IllegalArgumentException("l'identifiant de la place ne peut pas être null ou vide");
		}
		// Validation du type de place
		if (typePlace == null) {
			throw new IllegalArgumentException("le type de place ne peut pas être null");
		}
		// Validation du bureau
		if (bureau == null) {
			throw new IllegalArgumentException("le bureau ne peut pas être null");
		}
		
		this.id = id;
		this.typePlace = typePlace;
		this.bureau = bureau;
		this.affectations = new ArrayList<>();
		
		// Vérification de l'invariant
		assert invariant();
	}
	
	/**
	 * Vérifie l'invariant de la classe Place.
	 * 
	 * @return true si l'invariant est respecté
	 */
	public final boolean invariant() {
		return id != null && !id.equals("") 
			&& typePlace != null 
			&& bureau != null
			&& affectations != null;
	}
	
	/**
	 * Obtient l'identifiant de la place.
	 * 
	 * @return l'identifiant unique de la place
	 */
	public String getId() {
		return id;
	}
	
	/**
	 * Obtient le type de la place.
	 * 
	 * @return le type de place (FIXE ou PASSAGE)
	 */
	public TypePlace getTypePlace() {
		return typePlace;
	}
	
	/**
	 * Obtient le bureau auquel appartient la place.
	 * 
	 * @return le bureau de la place
	 */
	public Bureau getBureau() {
		return bureau;
	}
	
	/**
	 * Obtient la liste des affectations de la place.
	 * 
	 * @return une copie de la liste des affectations
	 */
	public List<Affectation> getAffectations() {
		//Évite l'encapsulation
		return new ArrayList<>(affectations);
	}
	
	/**
	 * Vérifie si la place est disponible pour une date donnée.
	 * 
	 * Une place est disponible si :
	 * - Pour une place FIXE : aucune affectation active
	 * - Pour une place PASSAGE : aucune affectation active à cette date
	 * 
	 * @param date la date pour laquelle vérifier la disponibilité
	 * @return true si la place est disponible, false sinon
	 */
	public boolean estDisponible(final LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("la date ne peut pas être null");
		}
		
		// Vérifier qu'aucune affectation n'est active à cette date
		for (Affectation affectation : affectations) {
			if (affectation.estActive(date)) {
				return false; // Place occupée
			}
		}
		
		return true; // Place disponible
	}
	
	/**
	 * Vérifie si la place est disponible pour une période donnée.
	 * 
	 * Une place est disponible pour une période si elle est disponible
	 * pour toutes les dates de cette période.
	 * 
	 * @param dateDebut la date de début de la période
	 * @param dateFin la date de fin de la période (peut être null pour période ouverte)
	 * @return true si la place est disponible pour toute la période, false sinon
	 */
	public boolean estDisponible(final LocalDate dateDebut, final LocalDate dateFin) {
		if (dateDebut == null) {
			throw new IllegalArgumentException("la date de début ne peut pas être null");
		}
		
		// Pour une période ouverte (dateFin == null), vérifier seulement le début
		if (dateFin == null) {
			return estDisponible(dateDebut);
		}
		
		// Vérifier qu'aucune affectation ne chevauche la période demandée
		for (Affectation affectation : affectations) {
			// Vérifier s'il y a un chevauchement avec la période [dateDebut, dateFin]
			LocalDate affectationDebut = affectation.getDateDebut();
			LocalDate affectationFin = null;
			if (affectation.getDateFin() != null) {
				affectationFin = affectation.getDateFin().get(); //DateFin est un optionnal car il peut être null d'ou le .get()
			}
			
			// Cas 1 : l'affectation commence pendant la période demandée
			if ((affectationDebut.isAfter(dateDebut) || affectationDebut.equals(dateDebut)) && (affectationDebut.isBefore(dateFin) || affectationDebut.equals(dateFin))) {
				return false;
			}
			
			// Cas 2 : l'affectation se termine pendant la période demandée
			if (affectationFin != null && (affectationFin.isAfter(dateDebut) || affectationFin.equals(dateDebut)) && (affectationFin.isBefore(dateFin) || affectationFin.equals(dateFin))) {
				return false;
			}
			
			// Cas 3 : l'affectation englobe toute la période demandée
			if (affectationDebut.isBefore(dateDebut) || affectationDebut.equals(dateDebut)) {
				if (affectationFin == null || affectationFin.isAfter(dateFin) || affectationFin.equals(dateFin)) {
					return false;
				}
			}
		}
		
		return true; // Aucun chevauchement détecté
	}
	
	/**
	 * Ajoute une affectation à cette place.
	 * 
	 * @param affectation l'affectation à ajouter (non null)
	 * @throws IllegalArgumentException si l'affectation est null
	 */
	public void ajouterAffectation(final Affectation affectation) {
		if (affectation == null) {
			throw new IllegalArgumentException("l'affectation ne peut pas être null");
		}
		
		// Vérifier que l'affectation concerne bien cette place
		if (!affectation.getPlace().equals(this)) {
			throw new IllegalArgumentException("l'affectation ne concerne pas cette place");
		}
		
		// Ajouter l'affectation si elle n'existe pas déjà
		if (!affectations.contains(affectation)) {
			affectations.add(affectation);
		}
		
		assert invariant();
	}
	
	/**
	 * Retire une affectation de cette place.
	 * 
	 * @param affectation l'affectation à retirer (non null)
	 * @throws IllegalArgumentException si l'affectation est null
	 */
	public void retirerAffectation(final Affectation affectation) {
		if (affectation == null) {
			throw new IllegalArgumentException("l'affectation ne peut pas être null");
		}
		
		affectations.remove(affectation);
		
		assert invariant();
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
		if (!(obj instanceof Place)) {
			return false;
		}
		Place other = (Place) obj;
		return Objects.equals(id, other.id);
	}
	
	@Override
	public String toString() {
		return "Place [id=" + id + ", type=" + typePlace 
				+ ", bureau=" + bureau.getId() 
				+ ", affectations=" + affectations.size() + "]";
	}
}
