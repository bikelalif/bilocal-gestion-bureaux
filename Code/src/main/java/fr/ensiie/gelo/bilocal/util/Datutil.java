package fr.ensiie.gelo.bilocal.util;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

/**
 * Classe utilitaire pour la gestion des dates. Afin de tester les operations de
 * vos application, la date du jour est simulee par un attribut de classe
 * ({@link #dateDeTest}) initialisee a la date du jour reelle lors du chargement
 * de la classe et des operations de classe permettent de changer cette date et
 * de la comparer. Une date est en terme JAVA une {@link java.time.LocalDate} et
 * ne retient que le jour. C'est pour cela qu'un mecanisme similaire est
 * disponible avec l'attribut de classe {@link #instantDeTest}, qui lui mesure
 * le temps en nanosecondes. Par exemple, vous obtenez le jour courant avec la
 * methode {@link #aujourdhui()} et l'instant courant avec la methode
 * {@link #maintenant()}.
 * 
 * Les operations sont toutes des operations de classe. C'est une bibliotheque ;
 * la classe est donc {@code final}.
 */
public final class Datutil {
	/**
	 * la date du jour pour les tests.
	 */
	private static LocalDate dateDeTest = LocalDate.now();
	/**
	 * l'instant (maintenant) pour les tests.
	 */
	private static Instant instantDeTest = Instant.now();
	/**
	 * locale à la valeur FRANCE.
	 */
	private static Locale locale = Locale.FRANCE;

	/**
	 * classe utilitaire sans instance.
	 */
	private Datutil() {
		throw new UnsupportedOperationException();
	}

	/**
	 * retourne la date (jour) de test.
	 * 
	 * @return Date de test
	 */
	public static LocalDate dateDuTest() {
		return dateDeTest;
	}

	/**
	 * retourne l'instant de test.
	 * 
	 * @return instant de test
	 */
	public static Instant instantDuTest() {
		return instantDeTest;
	}

	/**
	 * retourne le jour courant (potentiellement different du jour du test).
	 * 
	 * @return jour courant
	 */
	public static LocalDate aujourdhui() {
		return LocalDate.now();
	}

	/**
	 * retourne l'instant courant (potentiellement different de l'instant du test).
	 * 
	 * @return instant courant
	 */
	public static Instant maintenant() {
		return Instant.now();
	}

	/**
	 * compare la date avec aujourd'hui : vrai si aujourd'hui.
	 * 
	 * @param date la date a comparer avec le jour courant.
	 * @return vrai si aujourd'hui
	 * @throws IllegalArgumentException si {@code date} est {@code null}
	 */
	public static boolean dateEstAujourdhui(final LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("date == null");
		}
		return date.equals(aujourdhui());
	}

	/**
	 * établit si deux dates correspondent au même jour.
	 * 
	 * @param premiereDate la premiere date a comparer avec la seconde.
	 * @param secondeDate  la seconde date a comparer avec la seconde.
	 * @return vrai si même jour
	 */
	public static boolean memeJour(final LocalDate premiereDate, final LocalDate secondeDate) {
		if (premiereDate == null) {
			throw new IllegalArgumentException("premiereDate == null");
		}
		if (secondeDate == null) {
			throw new IllegalArgumentException("secondeDate == null");
		}
		return premiereDate.equals(secondeDate);
	}

	/**
	 * établit si deux instants correspondent aux memes jour et heure.
	 * 
	 * @param premierInstant le premier instant a comparer avec le second.
	 * @param secondInstant  le second instant a comparer avec le second.
	 * @return vrai si même instant
	 */
	public static boolean memeInstant(final Instant premierInstant, final Instant secondInstant) {
		if (premierInstant == null) {
			throw new IllegalArgumentException("premierInstant == null");
		}
		if (secondInstant == null) {
			throw new IllegalArgumentException("secondInstant == null");
		}
		return premierInstant.equals(secondInstant);
	}

	/**
	 * compare la date avec aujourd'hui : vrai si avant aujourd'hui.
	 * 
	 * @param date la date a comparer avec le jour courant.
	 * @return vrai si avant aujourd'hui
	 */
	public static boolean dateEstAvantAujourdhui(final LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("date == null");
		}
		return date.isBefore(aujourdhui());
	}

	/**
	 * compare deux dates : vrai si premiere date avant seconde.
	 * 
	 * @param premiereDate la premiere date a comparer avec la seconde.
	 * @param secondeDate  la seconde date a comparer avec la premiere.
	 * @return vrai si premiere date avant seconde date.
	 */
	public static boolean dateEstAvant(final LocalDate premiereDate, final LocalDate secondeDate) {
		if (premiereDate == null) {
			throw new IllegalArgumentException("premiereDate == null");
		}
		if (secondeDate == null) {
			throw new IllegalArgumentException("secondeDate == null");
		}
		return secondeDate.isAfter(premiereDate);
	}

	/**
	 * retourne vrai si la premiere date est comprise entre les deux suivantes, y
	 * compris égale à l'une des bornes.
	 * 
	 * @param premiereDate        la premiere date a comparer avec les deux autres.
	 * @param dateDebutIntervalle la date du debut de l'intervalle.
	 * @param dateFinIntervalle   la date de la fin de l'intervalle.
	 * @return vrai si premiere date dans l'intervalle des deux autres.
	 */
	public static boolean dateEstDansIntervalle(final LocalDate premiereDate, final LocalDate dateDebutIntervalle,
			final LocalDate dateFinIntervalle) {
		if (premiereDate == null) {
			throw new IllegalArgumentException("premiereDate == null");
		}
		if (dateDebutIntervalle == null) {
			throw new IllegalArgumentException("dateDebutIntervalle == null");
		}
		if (dateFinIntervalle == null) {
			throw new IllegalArgumentException("dateFinIntervalle == null");
		}
		if (dateDebutIntervalle.isAfter(dateFinIntervalle)) {
			throw new IllegalArgumentException("date de debut apres date de fin");
		}
		return premiereDate.isEqual(dateDebutIntervalle)
				|| (premiereDate.isAfter(dateDebutIntervalle) && premiereDate.isBefore(dateFinIntervalle))
				|| premiereDate.isEqual(dateFinIntervalle);
	}

	/**
	 * compare deux instants : vrai si premier instant avant second.
	 * 
	 * @param premierInstant le premier instant a comparer avec le seconde.
	 * @param secondInstant  le second instant a comparer avec le premier.
	 * @return vrai si premier instant avant second instant.
	 */
	public static boolean instantEstAvant(final Instant premierInstant, final Instant secondInstant) {
		if (premierInstant == null) {
			throw new IllegalArgumentException("premierInstant == null");
		}
		if (secondInstant == null) {
			throw new IllegalArgumentException("secondInstant == null");
		}
		return secondInstant.isAfter(premierInstant);
	}

	/**
	 * compare la date avec aujourd'hui : vrai si avant aujourd'hui ou aujourd'hui.
	 * 
	 * @param date la date a comparer avec le jour courant.
	 * @return vrai si avant aujourd'hui ou aujourd'hui
	 */
	public static boolean dateEstAvantOuAujourdhui(final LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("date == null");
		}
		return date.isBefore(aujourdhui()) || date.equals(aujourdhui());
	}

	/**
	 * compare la date avec aujourd'hui : vrai si apres aujourd'hui.
	 * 
	 * @param date la date a comparer avec le jour courant.
	 * @return vrai si apres aujourd'hui
	 */
	public static boolean dateEstApresAujourdhui(final LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("date == null");
		}
		return date.isAfter(aujourdhui());
	}

	/**
	 * compare la date avec aujourd'hui : vrai si apres aujourd'hui ou aujourd'hui.
	 * 
	 * @param date la date a comparer avec le jour courant.
	 * @return vrai si apres aujourd'hui ou aujourd'hui
	 */
	public static boolean dateEstApresOuAujourdhui(final LocalDate date) {
		if (date == null) {
			throw new IllegalArgumentException("date == null");
		}
		return date.isAfter(aujourdhui()) || date.equals(aujourdhui());
	}

	/**
	 * change la date du jour (pour les tests) en additionnant le nombre de jours
	 * indique.
	 * 
	 * @param nbjours Nombre de jours a ajouter
	 */
	public static void ajouterJoursALaDateDuTest(final int nbjours) {
		dateDeTest = dateDeTest.plusDays(nbjours);
	}

	/**
	 * change la date du jour (pour les tests) en retirant le nombre de jours
	 * indique.
	 * 
	 * @param nbjours Nombre de jours a retirer
	 */
	public static void retirerJoursALaDateDuTest(final int nbjours) {
		dateDeTest = dateDeTest.minusDays(nbjours);
	}

	/**
	 * change l'instant du jour (pour les tests) en additionnant le nombre de jours
	 * indique.
	 * 
	 * @param nbjours Nombre de jours a ajouter
	 */
	public static void ajouterJoursALInstantDuTest(final int nbjours) {
		instantDeTest = instantDeTest.plus(Duration.ofDays(nbjours));
	}

	/**
	 * change l'instant du jour (pour les tests) en retirant le nombre de jours
	 * indique.
	 * 
	 * @param nbjours Nombre de jours a retirer
	 */
	public static void retirerJoursALInstantDuTest(final int nbjours) {
		instantDeTest = instantDeTest.minus(Duration.ofDays(nbjours));
	}

	/**
	 * calcule une nouvelle date a partir d'une date et d'un nombre de jours a
	 * ajouter.
	 * 
	 * @param date    Date initiale
	 * @param nbJours Nombre de jours a ajouter
	 * @return Nouvelle date calculee
	 */
	public static LocalDate ajouterJoursADate(final LocalDate date, final int nbJours) {
		if (date == null) {
			throw new IllegalArgumentException("date == null");
		}
		return date.plusDays(nbJours);
	}

	/**
	 * calcule une nouvelle date a partir d'une date et d'un nombre de jours a
	 * retirer.
	 * 
	 * @param date    Date initiale
	 * @param nbJours Nombre de jours a retirer
	 * @return Nouvelle date calculee
	 */
	public static LocalDate retirerJoursADate(final LocalDate date, final int nbJours) {
		if (date == null) {
			throw new IllegalArgumentException("date == null");
		}
		return date.minusDays(nbJours);
	}

	/**
	 * calcule une nouvelle date a partir d'un instant et d'un nombre de jours a
	 * ajouter.
	 * 
	 * @param instant instant initial
	 * @param nbJours Nombre de jours a ajouter
	 * @return Nouvelle date calculee
	 */
	public static Instant ajouterJoursAInstant(final Instant instant, final int nbJours) {
		if (instant == null) {
			throw new IllegalArgumentException("instant == null");
		}
		return instant.plus(nbJours, ChronoUnit.DAYS);
	}

	/**
	 * calcule une nouvelle date a partir d'un instant et d'un nombre de jours a
	 * retirer.
	 * 
	 * @param instant instant initial
	 * @param nbJours Nombre de jours a retirer
	 * @return Nouvelle date calculee
	 */
	public static Instant retirerJoursAInstant(final Instant instant, final int nbJours) {
		if (instant == null) {
			throw new IllegalArgumentException("instant == null");
		}
		return instant.minus(nbJours, ChronoUnit.DAYS);
	}

	/**
	 * convertit une date en chaine de caracteres au format francais.
	 * 
	 * @param date Date a convertir au format francais (jj/mm/aa)
	 * @return Date convertie en chaine de caracteres
	 */
	public static String dateToString(final LocalDate date) {
		DateTimeFormatter dtf = DateTimeFormatter.ISO_LOCAL_DATE;
		if (date == null) {
			return null;
		} else {
			return dtf.format(date);
		}
	}

	/**
	 * convertit un instant en chaine de caracteres au format francais.
	 * 
	 * @param instant instant a convertir au format francais (jj/mm/aa)
	 * @return Date convertie en chaine de caracteres
	 */
	public static String instantToString(final Instant instant) {
		if (instant == null) {
			throw new IllegalArgumentException("instant == null");
		}
		LocalDateTime d = LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
		DateTimeFormatter df = DateTimeFormatter.ISO_LOCAL_DATE;
		DateTimeFormatter tf = DateTimeFormatter.ISO_LOCAL_TIME;
		if (d == null) {
			return null;
		} else {
			return df.format(d) + " " + tf.format(d);
		}
	}

	/**
	 * convertit une date en chaine de caracteres au format francais.
	 * 
	 * @param date Date a convertir au format JDBC correspondant a la locale
	 * @return Date convertie en chaine de caracteres
	 */
	public static String dateToSqlValues(final LocalDate date) {
		DateFormat df;
		if (locale == Locale.FRANCE) {
			df = new SimpleDateFormat("dd-MM-yyyy");
		} else {
			df = new SimpleDateFormat("yyyy-MM-dd");
		}
		if (date == null) {
			return null;
		} else {
			return df.format(date);
		}
	}

	/**
	 * convertit une date en chaine de caracteres au format francais.
	 * 
	 * @param instant Date a convertir au format JDBC correspondant a la locale
	 * @return Date convertie en chaine de caracteres
	 */
	public static String dateToSqlValues(final Instant instant) {
		if (instant == null) {
			throw new IllegalArgumentException("instant == null");
		}
		DateFormat df;
		if (locale == Locale.FRANCE) {
			df = new SimpleDateFormat("dd-MM-yyyy");
		} else {
			df = new SimpleDateFormat("yyyy-MM-dd");
		}
		return df.format(instant);
	}

	/**
	 * permet de changer de <tt>locale</tt> si la valeur par défaut (FRANCE) ne
	 * convient pas.
	 * 
	 * @param newLocale la nouvelle locale.
	 */
	public static void setDbLocale(final Locale newLocale) {
		if (newLocale == null) {
			throw new IllegalArgumentException("newLocale == null");
		}
		locale = newLocale;
	}
}
