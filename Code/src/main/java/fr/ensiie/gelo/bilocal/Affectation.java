package fr.ensiie.gelo.bilocal;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

import fr.ensiie.gelo.bilocal.exception.OperationImpossible;
import fr.ensiie.gelo.bilocal.util.Datutil;

/**
 * Représente une affectation d'un employé à une place dans le système BiLOCAL.
 * 
 * Une affectation lie un employé à une place pour une période donnée.
 * 
 * Types d'affectation :
 * - Place FIXE : affectation permanente (pas de date de fin)
 * - Place PASSAGE : affectation temporaire (période avec date début/fin)
 * 
 * Contraintes :
 * - La date de début doit être >= date d'affectation (pas de rétro-affectation)
 * - La date de fin doit être >= date de début (si définie)
 * - Granularité : la journée
 * - Un employé ne peut avoir qu'une place fixe (sur un seul site)
 * - Un employé peut avoir plusieurs places de passage (périodes non chevauchantes)
 */
public class Affectation {
	
	/**
	 * Identifiant unique de l'affectation.
	 * Par exemple : "AFF001", "AFF002"
	 */
	private final String id;
	
	/**
	 * L'employé concerné par cette affectation.
	 */
	private final Employe employe;
	
	/**
	 * La place occupée dans cette affectation.
	 */
	private final Place place;
	
	/**
	 * Date de début de l'occupation.
	 * Pour une place fixe : date de début de l'occupation permanente
	 * Pour une place de passage : premier jour de la période
	 */
	private LocalDate dateDebut;
	
	/**
	 * Date de fin de l'occupation (optionnelle).
	 * Pour une place fixe : toujours null (occupation permanente)
	 * Pour une place de passage : dernier jour de la période (peut être null pour période ouverte)
	 */
	private LocalDate dateFin;
	
	/**
	 * Date à laquelle l'affectation a été créée dans le système.
	 * Pour vérifier qu'on ne fait pas de rétro-affectation.
	 */
	private final LocalDate dateAffectation;
	
	/**
	 * Constructeur d'une affectation pour une place fixe (sans date de fin).
	 * 
	 * @param id l'identifiant unique de l'affectation (non null, non vide)
	 * @param employe l'employé concerné (non null)
	 * @param place la place occupée (non null, doit être de type FIXE)
	 * @param dateDebut la date de début d'occupation (non null)
	 * @throws IllegalArgumentException si les paramètres sont invalides
	 * @throws OperationImpossible si les contraintes métier ne sont pas respectées
	 */
	public Affectation(final String id, final Employe employe, final Place place, 
					   final LocalDate dateDebut) throws OperationImpossible {
		//Appelle directement le deuxième constructeur
		this(id, employe, place, dateDebut, null);
		
		// Vérifier que c'est bien une place fixe (après avoir appeller le deuxième constructeur car place peut être null)
		if (place.getTypePlace() != TypePlace.FIXE) {
			throw new OperationImpossible(
				"ce constructeur est réservé aux places fixes (utilisez le constructeur avec dateFin pour les places de passage)");
		}
	}
	
	/**
	 * Constructeur d'une affectation pour une place de passage (avec période).
	 * 
	 * @param id l'identifiant unique de l'affectation (non null, non vide)
	 * @param employe l'employé concerné (non null)
	 * @param place la place occupée (non null, doit être de type PASSAGE)
	 * @param dateDebut la date de début de la période (non null)
	 * @param dateFin la date de fin de la période (peut être null pour période ouverte)
	 * @throws IllegalArgumentException si les paramètres sont invalides
	 * @throws OperationImpossible si les contraintes métier ne sont pas respectées
	 */
	public Affectation(final String id, final Employe employe, final Place place, 
					   final LocalDate dateDebut, final LocalDate dateFin) throws OperationImpossible {
		// Validation de l'identifiant
		if (id == null || id.equals("")) {
			throw new IllegalArgumentException("l'identifiant de l'affectation ne peut pas être null ou vide");
		}
		// Validation de l'employé
		if (employe == null) {
			throw new IllegalArgumentException("l'employé ne peut pas être null");
		}
		// Validation de la place
		if (place == null) {
			throw new IllegalArgumentException("la place ne peut pas être null");
		}
		// Validation de la date de début
		if (dateDebut == null) {
			throw new IllegalArgumentException("la date de début ne peut pas être null");
		}
		
		this.id = id;
		this.employe = employe;
		this.place = place;
		this.dateDebut = dateDebut;
		this.dateFin = dateFin;
		this.dateAffectation = LocalDate.now();
		
		// Vérifier les contraintes temporelles
		verifierContraintesTemporelles();
		
		// Vérification de l'invariant
		assert invariant();
	}
	
	/**
	 * Vérifie les contraintes temporelles de l'affectation.
	 * 
	 * Contraintes :
	 * 1. Date de début >= date d'affectation (pas de rétro-affectation)
	 * 2. Date de fin >= date de début (si définie)
	 * 3. Pour place PASSAGE : date de fin recommandée (sauf période ouverte)
	 * 
	 * @throws OperationImpossible si les contraintes ne sont pas respectées
	 */
	public final void verifierContraintesTemporelles() throws OperationImpossible {
		// Contrainte 1 : pas de rétro-affectation (utilise Datutil)
		// La date de début ne peut pas être antérieure à la date d'affectation
		if (Datutil.dateEstAvant(dateDebut, dateAffectation)) {
			throw new OperationImpossible(
				"la date de début (" + dateDebut + ") ne peut pas être antérieure " +
				"à la date d'affectation (" + dateAffectation + ") : " +
				"pas de rétro-affectation");
		}
		
		// Contrainte 2 : cohérence des dates début/fin (utilise Datutil)
		if (dateFin != null && Datutil.dateEstAvant(dateFin, dateDebut)) {
			throw new OperationImpossible(
				"la date de fin (" + dateFin + ") ne peut pas être antérieure " +
				"à la date de début (" + dateDebut + ")");
		}
		
		// Contrainte 3 : pour une place fixe, pas de date de fin
		if (place.getTypePlace() == TypePlace.FIXE && dateFin != null) {
			throw new OperationImpossible(
				"une place fixe ne peut pas avoir de date de fin (occupation permanente)");
		}
	}
	
	/**
	 * Vérifie l'invariant de la classe Affectation.
	 * 
	 * @return true si l'invariant est respecté
	 */
	public final boolean invariant() {
		return id != null && !id.equals("") 
			&& employe != null 
			&& place != null 
			&& dateDebut != null
			&& dateAffectation != null;
	}
	
	/**
	 * Obtient l'identifiant de l'affectation.
	 * 
	 * @return l'identifiant unique de l'affectation
	 */
	public String getId() {
		return id;
	}
	
	/**
	 * Obtient l'employé concerné par l'affectation.
	 * 
	 * @return l'employé
	 */
	public Employe getEmploye() {
		return employe;
	}
	
	/**
	 * Obtient la place occupée.
	 * 
	 * @return la place
	 */
	public Place getPlace() {
		return place;
	}
	
	/**
	 * Obtient la date de début de l'occupation.
	 * 
	 * @return la date de début
	 */
	public LocalDate getDateDebut() {
		return dateDebut;
	}
	
	/**
	 * Obtient la date de fin de l'occupation.
	 * 
	 * @return un Optional contenant la date de fin (empty si occupation permanente ou période ouverte)
	 */
	public Optional<LocalDate> getDateFin() {
		return Optional.ofNullable(dateFin); //renvoie Optional.empty() si null.
	}
	
	/**
	 * Obtient la date de création de l'affectation dans le système.
	 * 
	 * @return la date d'affectation
	 */
	public LocalDate getDateAffectation() {
		return dateAffectation;
	}
	
	/**
	 * Vérifie si l'affectation est active pour une date donnée.
	 * 
	 * Une affectation est active si la date se trouve dans la période [dateDebut, dateFin].
	 * Si dateFin est null (période ouverte), l'affectation est active si date >= dateDebut.
	 * 
	 * @param date la date à vérifier
	 * @return true si l'affectation est active à cette date, false sinon
	 */
	public boolean estActive(final LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("la date ne peut pas être null");
		}
		
		// Vérifier que la date est >= dateDebut (utilise Datutil)
		if (Datutil.dateEstAvant(date, dateDebut)) {
			return false;
		}
		
		// Si pas de date de fin (occupation permanente ou période ouverte)
		if (dateFin == null) {
			return true;
		}
		
		// Vérifier que la date est dans l'intervalle [dateDebut, dateFin] (utilise Datutil)
		return Datutil.dateEstDansIntervalle(date, dateDebut, dateFin);
	}
	
	/**
	 * Clôture une période d'affectation en définissant sa date de fin.
	 * Utilisé pour fermer une période ouverte (place de passage).
	 * 
	 * @param nouvelleDateFin la nouvelle date de fin (non null)
	 * @throws OperationImpossible si la clôture viole les contraintes
	 */
	public void cloturerPeriode(final LocalDate nouvelleDateFin) throws OperationImpossible {
		if (nouvelleDateFin == null) {
			throw new IllegalArgumentException("la nouvelle date de fin ne peut pas être null");
		}
		
		// Vérifier que c'est une place de passage
		if (place.getTypePlace() != TypePlace.PASSAGE) {
			throw new OperationImpossible("seules les places de passage peuvent avoir leur période clôturée");
		}
		
		// Vérifier que la période n'est pas déjà clôturée
		if (dateFin != null) {
			throw new OperationImpossible("la période est déjà clôturée (date fin = " + dateFin + ")");
		}
		
		// Vérifier que la nouvelle date de fin est cohérente (utilise Datutil)
		if (Datutil.dateEstAvant(nouvelleDateFin, dateDebut)) {
			throw new OperationImpossible(
				"la date de fin (" + nouvelleDateFin + ") ne peut pas être antérieure " +
				"à la date de début (" + dateDebut + ")");
		}
		
		this.dateFin = nouvelleDateFin;
		
		assert invariant();
	}
	
	/**
	 * Modifie la date de début de l'affectation.
	 * La nouvelle date doit respecter la contrainte de non rétro-affectation.
	 * 
	 * @param nouvelleDateDebut la nouvelle date de début (non null)
	 * @throws OperationImpossible si la modification viole les contraintes
	 */
	public void modifierDateDebut(final LocalDate nouvelleDateDebut) throws OperationImpossible {
		if (nouvelleDateDebut == null) {
			throw new IllegalArgumentException("la nouvelle date de début ne peut pas être null");
		}
		
		// Vérifier la contrainte de non rétro-affectation (utilise Datutil)
		if (Datutil.dateEstAvant(nouvelleDateDebut, dateAffectation)) {
			throw new OperationImpossible(
				"la date de début (" + nouvelleDateDebut + ") ne peut pas être antérieure " +
				"à la date d'affectation (" + dateAffectation + ") : pas de rétro-affectation");
		}
		
		// Vérifier la cohérence avec la date de fin si elle existe (utilise Datutil)
		if (dateFin != null && Datutil.dateEstAvant(dateFin, nouvelleDateDebut)) {
			throw new OperationImpossible(
				"la date de début (" + nouvelleDateDebut + ") ne peut pas être postérieure " +
				"à la date de fin (" + dateFin + ")");
		}
		
		this.dateDebut = nouvelleDateDebut;
		
		assert invariant();
	}
	
	/**
	 * Modifie la date de fin de l'affectation.
	 * 
	 * @param nouvelleDateFin la nouvelle date de fin (peut être null pour rouvrir la période)
	 * @throws OperationImpossible si la modification viole les contraintes
	 */
	public void modifierDateFin(final LocalDate nouvelleDateFin) throws OperationImpossible {
		// Vérifier que c'est une place de passage
		if (place.getTypePlace() != TypePlace.PASSAGE) {
			throw new OperationImpossible("seules les places de passage peuvent avoir leur date de fin modifiée");
		}
		
		// Vérifier la cohérence avec la date de début si nouvelleDateFin n'est pas null (utilise Datutil)
		if (nouvelleDateFin != null && Datutil.dateEstAvant(nouvelleDateFin, dateDebut)) {
			throw new OperationImpossible(
				"la date de fin (" + nouvelleDateFin + ") ne peut pas être antérieure " +
				"à la date de début (" + dateDebut + ")");
		}
		
		this.dateFin = nouvelleDateFin;
		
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
		if (!(obj instanceof Affectation)) {
			return false;
		}
		Affectation other = (Affectation) obj;
		return Objects.equals(id, other.id);
	}
	
	@Override
	public String toString() {
		String date_fin_ou_ouverte;
		if (dateFin != null) {
			date_fin_ou_ouverte = dateFin.toString();
		} else {
			date_fin_ou_ouverte = "période ouverte";
		}
		return "Affectation [id=" + id 
				+ ", employé=" + employe.getId() 
				+ ", place=" + place.getId() 
				+ ", type=" + place.getTypePlace()
				+ ", du=" + dateDebut 
				+ ", au=" + date_fin_ou_ouverte + "]";
	}
}
