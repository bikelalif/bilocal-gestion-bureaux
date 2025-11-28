package fr.ensiie.gelo.bilocal;

import fr.ensiie.gelo.bilocal.exception.FonctionInconnue;

/**
 * Énumération définissant les fonctions des employés (permanents et non-permanents).
 * 
 * Fonctions permanentes : direction département, direction adjointe, assistance gestion, enseignement recherche
 * Fonctions non-permanentes : doctorat, post-doctorat, ingénierie recherche, stage
 */
public enum Fonction {
	/**
	 * direction de département.
	 */
	DIRECTION_DEPARTEMENT,
	/**
	 * direction adjointe de département.
	 */
	DIRECTION_ADJOINTE_DEPARTEMENT,
	/**
	 * assistance de gestion.
	 */
	ASSISTANCE_GESTION,
	/**
	 * enseignement et recherche.
	 */
	ENSEIGNEMENT_RECHERCHE,
	/**
	 * post-doctorat, en contrat à durée déterminée après la thèse.
	 */
	POST_DOCTORAT,
	/**
	 * doctorat, en thèse.
	 */
	DOCTORAT,
	/**
	 * ingénierie recherche.
	 */
	INGENIERIE_RECHERCHE,
	/**
	 * en stage.
	 */
	STAGE;

	/**
	 * obtient le nom de l'énumérateur, c'est-à-dire le nom de la fonction.
	 * 
	 * @return le nom de la fonction.
	 */
	public String getNom() {
		switch (this) {
			case DIRECTION_DEPARTEMENT:
				return "direction de département";
			case DIRECTION_ADJOINTE_DEPARTEMENT:
				return "direction adjointe de département";
			case ASSISTANCE_GESTION:
				return "assistance de gestion";
			case ENSEIGNEMENT_RECHERCHE:
				return "enseignement recherche";
			case POST_DOCTORAT:
				return "post-doctorat";
			case DOCTORAT:
				return "doctorat";
			case INGENIERIE_RECHERCHE:
				return "ingénierie recherche";
			case STAGE:
				return "stage";
		}
		throw new AssertionError("Valeur Fonction inconnue: " + this.name());
	}

	/**
	 * obtient le type de la fonction.
	 * 
	 * @return le type de la fonction (PERMANENT ou NON_PERMANENT).
	 */
	public TypeFonction getTypeFonction() {
		switch (this) {
			case DIRECTION_DEPARTEMENT:
			case DIRECTION_ADJOINTE_DEPARTEMENT:
			case ASSISTANCE_GESTION:
			case ENSEIGNEMENT_RECHERCHE:
				return TypeFonction.PERMANENT;
			case POST_DOCTORAT:
			case DOCTORAT:
			case INGENIERIE_RECHERCHE:
			case STAGE:
				return TypeFonction.NON_PERMANENT;
			default:
				throw new AssertionError("Valeur Fonction inconnue: " + this.name());
		}
	}
	
	/**
	 * obtient l'énumérateur à partir de la chaîne de caractères.
	 * 
	 * @param nom le nom de la fonction.
	 * @return l'énumérateur correspondant.
	 * @throws FonctionInconnue la fonction est inconnue.
	 */
	public static Fonction getFonction(final String nom) throws FonctionInconnue {
		switch (nom) {
			case "direction de département":
				return DIRECTION_DEPARTEMENT;
			case "direction adjointe de département":
				return DIRECTION_ADJOINTE_DEPARTEMENT;
			case "assistance de gestion":
				return ASSISTANCE_GESTION;
			case "enseignement recherche":
				return ENSEIGNEMENT_RECHERCHE;
			case "post-doctorat":
				return POST_DOCTORAT;
			case "doctorat":
				return DOCTORAT;
			case "ingénierie recherche":
				return INGENIERIE_RECHERCHE;
			case "stage":
				return STAGE;
			default:
				throw new FonctionInconnue("le nom ne correspond pas à une fonction (" + nom + ")");
		}
	}

	@Override
	public String toString() {
		return getNom() + " (" + getTypeFonction() + ")";
	}
}
