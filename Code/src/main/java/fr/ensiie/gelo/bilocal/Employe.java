package fr.ensiie.gelo.bilocal;

import java.time.LocalDate;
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
		assert invariant();
	}

	public boolean invariant() {
		return true;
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
}
