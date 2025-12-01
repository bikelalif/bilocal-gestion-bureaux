package fr.ensiie.gelo.bilocal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Représente un des sites l'école dans le contexte de la bilocalisation.
 * L'école possède deux sites et les personnels se déplacent entre ces sites.
 * 
 * Chaque site contient plusieurs bureaux (pour permanents et non-permanents).
 */
public class Site {
	
	/**
	 * Nombre maximum de sites autorisés (bilocalisation = 2 sites).
	 */
	private static final int NB_SITES_MAX = 2;
	
	/**
	 * Compteur du nombre de sites créés.
	 * Variable de classe partagée par toutes les instances.
	 */
	private static int nbSitesCrees = 0;
	
	/**
	 * Identifiant unique du site.
	 */
	private final String id;
	
	/**
	 * Nom du site pour affichage.
	 * Par exemple : "Campus Principal", "Campus Annexe"
	 */
	private String nom;
	
	/**
	 * Adresse complète du site.
	 */
	private String adresse;
	
	/**
	 * Liste des bureaux présents sur ce site.
	 * Un site peut contenir plusieurs bureaux de permanents et non-permanents.
	 */
	private List<Bureau> bureaux;
	
	/**
	 * Constructeur d'un site.
	 * 
	 * @param id l'identifiant unique du site (non null, non vide)
	 * @param nom le nom du site (non null, non vide)
	 * @param adresse l'adresse du site (non null, non vide)
	 * @throws IllegalArgumentException si un paramètre est null ou vide
	 */
	public Site(final String id, final String nom, final String adresse) {
		// Vérification qu'on ne dépasse pas le nombre max de sites
		if (nbSitesCrees >= NB_SITES_MAX) {
			throw new IllegalStateException("Impossible de créer plus de " + NB_SITES_MAX + " sites");
		}
		
		// Validation de l'identifiant
		if (id == null || id.equals("")) {
			throw new IllegalArgumentException("l'identifiant du site ne peut pas être null ou vide");
		}
		// Validation du nom
		if (nom == null || nom.equals("")) {
			throw new IllegalArgumentException("le nom du site ne peut pas être null ou vide");
		}
		// Validation de l'adresse
		if (adresse == null || adresse.equals("")) {
			throw new IllegalArgumentException("l'adresse du site ne peut pas être null ou vide");
		}
		
		this.id = id;
		this.nom = nom;
		this.adresse = adresse;
		this.bureaux = new ArrayList<>();
		
		// Incrémenter le compteur de sites créés
		nbSitesCrees++;
		
		// Vérification de l'invariant
		assert invariant();
	}
	
	/**
	 * Vérifie l'invariant de la classe Site.
	 * 
	 * @return true si l'invariant est respecté
	 */
	public final boolean invariant() {
		return id != null && !id.equals("") 
			&& nom != null && !nom.equals("") 
			&& adresse != null && !adresse.equals("")
			&& bureaux != null;
	}
	
	/**
	 * Réinitialise le compteur de sites créés.
	 * Méthode utilitaire pour les tests uniquement.
	 */
	public static void reinitialiserCompteur() {
		nbSitesCrees = 0;
	}
	
	/**
	 * Obtient l'identifiant du site.
	 * 
	 * @return l'identifiant unique du site
	 */
	public String getId() {
		return id;
	}
	
	/**
	 * Obtient le nom du site.
	 * 
	 * @return le nom du site
	 */
	public String getNom() {
		return nom;
	}
	
	/**
	 * Obtient l'adresse du site.
	 * 
	 * @return l'adresse complète du site
	 */
	public String getAdresse() {
		return adresse;
	}
	
	/**
	 * Obtient la liste des bureaux du site.
	 * 
	 * @return une copie de la liste des bureaux
	 */
	public List<Bureau> getBureaux() {
		return new ArrayList<>(bureaux); //évite l'encapsulation
	}
	
	/**
	 * Ajoute un bureau à ce site.
	 * 
	 * @param bureau le bureau à ajouter (non null)
	 * @throws IllegalArgumentException si le bureau est null
	 */
	public void ajouterBureau(final Bureau bureau) {
		if (bureau == null) {
			throw new IllegalArgumentException("le bureau ne peut pas être null");
		}
		// Vérifier que le bureau n'existe pas déjà
		if (!bureaux.contains(bureau)) {
			bureaux.add(bureau);
		}
		assert invariant();
	}
	
	/**
	 * Obtient les bureaux disponibles pour une date donnée.
	 * Un bureau est considéré disponible s'il possède au moins une place disponible.
	 * 
	 * @param date la date pour laquelle vérifier la disponibilité
	 * @return la liste des bureaux ayant au moins une place disponible à cette date
	 */
	public List<Bureau> getBureauxDisponibles(final LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("la date ne peut pas être null");
		}
		
		// Filtrer les bureaux ayant au moins une place disponible à cette date
		List<Bureau> bureauxDisponibles = new ArrayList<>();
		for (Bureau bureau : bureaux) {
			if (!bureau.getPlacesDisponibles(date, null).isEmpty()) {
				bureauxDisponibles.add(bureau);
			}
		}
		return bureauxDisponibles;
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
		if (!(obj instanceof Site)) {
			return false;
		}
		Site other = (Site) obj;
		return Objects.equals(id, other.id);
	}
	
	@Override
	public String toString() {
		return "Site [id=" + id + ", nom=" + nom + ", adresse=" + adresse 
				+ ", nombre de bureaux=" + bureaux.size() + "]";
	}
}
