package fr.ensiie.gelo.bilocal;

/**
 * Énumération définissant les types de bureaux dans le système BiLOCAL.
 */
public enum TypeBureau {
	
	/**
	 * Bureau destiné aux employés permanents.
	 * 
	 * - Nombre de places : 1 ou 2
	 * - Nombre de places fixes : exactement 1
	 * - Si 2 places : 1 fixe + 1 de passage
	 */
	PERMANENTS,
	
	/**
	 * Bureau destiné aux employés non-permanents.
	 * 
	 * - Nombre de places : maximum 6
	 * - Places fixes ou de passage : flexible (aucune contrainte de répartition)
	 */
	NON_PERMANENTS;
	
	@Override
	public String toString() {
		switch (this) {
			case PERMANENTS:
				return "bureau pour permanents";
			case NON_PERMANENTS:
				return "bureau pour non-permanents";
		}
		throw new AssertionError("Valeur TypeBureau inconnue: " + this.name());
	}
}
