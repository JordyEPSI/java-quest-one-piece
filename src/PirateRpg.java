public class PirateRpg {

    // Constantes des 6 styles de combat
    public static final String STYLE_HAKI = "Haki";
    public static final String STYLE_EPEISTE = "Épéiste";
    public static final String STYLE_SNIPER = "Sniper";
    public static final String STYLE_PARAMECIA = "Paramecia";
    public static final String STYLE_ZOAN = "Zoan";
    public static final String STYLE_LOGIA = "Logia";

    // Constantes Soin
    public static final int SOIN_ESCARGOPHONE = 35;

    // 1. Traduit le numéro choisi (1 à 6) en nom de style (retourne null si invalide)
    public static String determinerStyle(int choix) {
        switch (choix) {
            case 1: return STYLE_HAKI;
            case 2: return STYLE_EPEISTE;
            case 3: return STYLE_SNIPER;
            case 4: return STYLE_PARAMECIA;
            case 5: return STYLE_ZOAN;
            case 6: return STYLE_LOGIA;
            default: return null;
        }
    }

    // 2. Retourne les PV maximums selon le style
    public static int getPvMaxInitial(String style) {
        if (style == null) {
            throw new IllegalArgumentException("Le style ne peut pas être null.");
        }
        switch (style) {
            case STYLE_HAKI: return 105;
            case STYLE_EPEISTE: return 95;
            case STYLE_SNIPER: return 85;
            case STYLE_PARAMECIA: return 100;
            case STYLE_ZOAN: return 125;
            case STYLE_LOGIA: return 90;
            default: throw new IllegalArgumentException("Style inconnu : " + style);
        }
    }

    // 3. Retourne l'attaque de départ selon le style
    public static int getAttaqueInitiale(String style) {
        if (style == null) {
            throw new IllegalArgumentException("Le style ne peut pas être null.");
        }
        switch (style) {
            case STYLE_HAKI: return 22;
            case STYLE_EPEISTE: return 25;
            case STYLE_SNIPER: return 28;
            case STYLE_PARAMECIA: return 23;
            case STYLE_ZOAN: return 19;
            case STYLE_LOGIA: return 26;
            default: throw new IllegalArgumentException("Style inconnu : " + style);
        }
    }

    // 4. Calcule le multiplicateur d'affinité (1.5 avantage, 0.75 faiblesse, 1.0 neutre)
    public static double getMultiplicateurAffinite(String attaquant, String cible) {
        if (attaquant == null || cible == null) {
            throw new IllegalArgumentException("Les styles ne peuvent pas être null.");
        }
        // Vérification que les deux styles existent (lance une exception sinon)
        getPvMaxInitial(attaquant);
        getPvMaxInitial(cible);

        // Cas d'avantage (x1.5)
        if ((attaquant.equals(STYLE_HAKI) && cible.equals(STYLE_LOGIA))
                || (attaquant.equals(STYLE_EPEISTE) && cible.equals(STYLE_PARAMECIA))
                || (attaquant.equals(STYLE_SNIPER) && cible.equals(STYLE_ZOAN))
                || (attaquant.equals(STYLE_PARAMECIA) && cible.equals(STYLE_SNIPER))
                || (attaquant.equals(STYLE_ZOAN) && cible.equals(STYLE_HAKI))
                || (attaquant.equals(STYLE_LOGIA) && cible.equals(STYLE_EPEISTE))) {
            return 1.5;
        }

        // Cas de faiblesse (x0.75)
        if ((attaquant.equals(STYLE_HAKI) && cible.equals(STYLE_ZOAN))
                || (attaquant.equals(STYLE_EPEISTE) && cible.equals(STYLE_LOGIA))
                || (attaquant.equals(STYLE_SNIPER) && cible.equals(STYLE_PARAMECIA))
                || (attaquant.equals(STYLE_PARAMECIA) && cible.equals(STYLE_EPEISTE))
                || (attaquant.equals(STYLE_ZOAN) && cible.equals(STYLE_SNIPER))
                || (attaquant.equals(STYLE_LOGIA) && cible.equals(STYLE_HAKI))) {
            return 0.75;
        }

        return 1.0;
    }

    // 5. Calcule les dégâts infligés
    public static int calculerDegats(int attaque, String styleAttaquant, String styleCible) {
        if (attaque < 0) {
            throw new IllegalArgumentException("L'attaque ne peut pas être négative.");
        }
        double multiplicateur = getMultiplicateurAffinite(styleAttaquant, styleCible);
        return (int) Math.round(attaque * multiplicateur);
    }

    // 6. Applique les dégâts sans descendre sous 0 PV
    public static int subirDegats(int pvActuels, int degats) {
        if (pvActuels < 0 || degats < 0) {
            throw new IllegalArgumentException("Les PV et les dégâts doivent être positifs.");
        }
        int pvRestants = pvActuels - degats;
        if (pvRestants < 0) {
            return 0;
        }
        return pvRestants;
    }

    // 7. Vérifie si un combattant est vivant
    public static boolean estVivant(int pvActuels) {
        if (pvActuels < 0) {
            throw new IllegalArgumentException("Les PV ne peuvent pas être négatifs.");
        }
        return pvActuels > 0;
    }

    // 8. Soigne le héros sans dépasser ses PV maximums
    public static int soigner(int pvActuels, int pvMax, int soin) {
        if (pvActuels < 0 || pvMax <= 0 || soin < 0) {
            throw new IllegalArgumentException("Valeurs de soin invalides.");
        }
        int nouveauxPv = pvActuels + soin;
        if (nouveauxPv > pvMax) {
            return pvMax;
        }
        return nouveauxPv;
    }

    // 9. Retire un objet du stock (utilisé pour l'inventaire)
    public static int utiliserObjet(int stock, int quantite) {
        if (stock < 0 || quantite <= 0) {
            throw new IllegalArgumentException("Stock ou quantité invalide.");
        }
        if (quantite > stock) {
            throw new IllegalArgumentException("Stock insuffisant.");
        }
        return stock - quantite;
    }

    // 10. Compte le nombre total d'objets dans le tableau d'inventaire (avec boucle for)
    public static int compterTotalObjets(int[] quantites) {
        if (quantites == null) {
            throw new IllegalArgumentException("Le tableau ne peut pas être null.");
        }
        int total = 0;
        for (int i = 0; i < quantites.length; i++) {
            if (quantites[i] < 0) {
                throw new IllegalArgumentException("Une quantité ne peut pas être négative.");
            }
            total = total + quantites[i];
        }
        return total;
    }
}