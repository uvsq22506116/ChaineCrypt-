
package fr.uvsq.cprog.mvnjunit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChaineCryptee {
    private static final Logger logger = LoggerFactory.getLogger(ChaineCryptee.class);
    private final String chaineCryptee;
    private final int decalage;

    private ChaineCryptee(String chaineCryptee, int decalage) {
        this.chaineCryptee = chaineCryptee;
        this.decalage = decalage;
    }

    // Méthodes de création
    public static ChaineCryptee deEnClair(String texte, int decalage) {
        // crypte le texte clair et retourne l'objet
        return new ChaineCryptee(crypteTexte(texte, decalage), decalage);
    }

    public static ChaineCryptee deCryptee(String texteCrypte, int decalage) {
        return new ChaineCryptee(texteCrypte, decalage);
    }

    // Méthodes publiques
    public String crypte() {
        return chaineCryptee;
    }

    public String decrypte() {
        return crypteTexte(chaineCryptee, 26 - decalage % 26);
    }

    // Méthode utilitaire
    private static String crypteTexte(String texte, int decalage) {
        if (texte == null) throw new IllegalArgumentException("La chaîne ne peut pas être null");
        StringBuilder sb = new StringBuilder();
        for (char c : texte.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                sb.append((char) ('A' + (c - 'A' + decalage) % 26));
            } else if (c == ' ') {
                sb.append(c);
            } else {
                throw new IllegalArgumentException("Caractère invalide: " + c);
            }
        }
        return sb.toString();
    }

    // Méthode main de démonstration
    public static void main(String[] args) {
        ChaineCryptee c1 = ChaineCryptee.deEnClair("HELLO", 3);
        ChaineCryptee c2 = ChaineCryptee.deEnClair("WORLD", 5);

        logger.info("Texte crypté 1 : {}", c1.crypte());
        logger.info("Texte décrypté 1 : {}", c1.decrypte());

        logger.info("Texte crypté 2 : {}", c2.crypte());
        logger.info("Texte décrypté 2 : {}", c2.decrypte());
    }
}
