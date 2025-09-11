package fr.ensiie.gelo.bilocal.exception;

/**
 * Cette classe définit le type d'exception pour indiquer que la fonction est
 * inconnue.
 * 
 * @author Denis Conan
 */
public class FonctionInconnue extends OperationImpossible {
	/**
	 * numéro de version pour la sérialisation.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * construit une instance.
	 * 
	 * @param message le message de l'exception.
	 */
	public FonctionInconnue(final String message) {
		super(message);
	}

}
