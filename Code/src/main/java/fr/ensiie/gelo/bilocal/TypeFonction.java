package fr.ensiie.gelo.bilocal;

/**
 * Énumération définissant les catégories d'employés.
 */
public enum TypeFonction {
	/**
	 * Employé permanent (CDI) avec date d'embauche.
	 */
	PERMANENT,
	/**
	 * Employé non-permanent (CDD) avec date d'embauche et date de fin de contrat.
	 */
	NON_PERMANENT;

	@Override
	public String toString() {
		switch (this) {
			case PERMANENT:
				return "permanent";
			case NON_PERMANENT:
				return "non-permanent";
		}
		throw new AssertionError("Valeur TypeFonction inconnue: " + this.name());
	}
}
