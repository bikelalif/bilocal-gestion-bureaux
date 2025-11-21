package fr.ensiie.gelo.bilocal;

/**
 * Énumération définissant les types de places dans un bureau.
 */
public enum TypePlace {
	
	/**
	 * Place fixe : affectation permanente sans limite de temps.
	 * 
	 * - Pas de date de fin d'occupation
	 * - Managers : peuvent avoir 1 place fixe par site (max 2 au total)
	 * - Autres fonctions : 1 place fixe maximum (sur 1 seul site)
	 */
	FIXE,
	
	/**
	 * Place de passage : affectation temporaire pour une période donnée.
	 * 
	 * - Occupation limitée dans le temps (période avec au moins date de début et/ou date de fin)
	 * - Un employé peut avoir plusieurs places de passage (périodes différentes)
	 * - La période peut être ouverte (date de début connue, date de fin non définie)
	 * 
	 * Granularité : la journée (1 place par site et par jour)
	 */
	PASSAGE;
	
	@Override
	public String toString() {
		switch (this) {
			case FIXE:
				return "place fixe";
			case PASSAGE:
				return "place de passage";
		}
		throw new AssertionError("Valeur TypePlace inconnue: " + this.name());
	}
}
