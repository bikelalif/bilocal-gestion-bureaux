package fr.ensiie.gelo.bilocal;

/**
 * Cette énumération définit les types de fonctions des occupants des bureaux.
 * 
 */
public enum TypeFonction {
	/**
	 * permanent.
	 */
	PERMANENT,
	/**
	 * non-permanent.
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
