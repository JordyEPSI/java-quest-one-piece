public class PirateRpg {

    // Les 6 styles de combat
    public static final String STYLE_HAKI = "Haki";
    public static final String STYLE_EPEISTE = "Épéiste";
    public static final String STYLE_SNIPER = "Sniper";
    public static final String STYLE_PARAMECIA = "Paramecia";
    public static final String STYLE_ZOAN = "Zoan";
    public static final String STYLE_LOGIA = "Logia";

    //Retourne null si le numéro est invalide
    public static String determinerStyle(int choix) {
        switch (choix) {
            case 1:
                return STYLE_HAKI;
            case 2:
                return STYLE_EPEISTE;
            case 3:
                return STYLE_SNIPER;
            case 4:
                return STYLE_PARAMECIA;
            case 5:
                return STYLE_ZOAN;
            case 6:
                return STYLE_LOGIA;
            default:
                return null;
        }
    }

    //Retourne les PV maximums de départ selon le style choisi
    public static int getPvMaxInitial(String style) {
        switch (style) {
            case STYLE_HAKI:
                return 105;
            case STYLE_EPEISTE:
                return 95;
            case STYLE_SNIPER:
                return 85;
            case STYLE_PARAMECIA:
                return 100;
            case STYLE_ZOAN:
                return 125;
            case STYLE_LOGIA:
                return 90;
            default:
                return 100;
        }
    }

    //Retourne la puissance d'attaque de départ selon le style choisi
    public static int getAttaqueInitiale(String style) {
        switch (style) {
            case STYLE_HAKI:
                return 22;
            case STYLE_EPEISTE:
                return 25;
            case STYLE_SNIPER:
                return 28;
            case STYLE_PARAMECIA:
                return 23;
            case STYLE_ZOAN:
                return 19;
            case STYLE_LOGIA:
                return 26;
            default:
                return 20;
        }
    }

    //Indique contre quel style le combattant possède un avantage (dégâts x1.5)
    public static String getAvantageContre(String style) {
        switch (style) {
            case STYLE_HAKI:
                return STYLE_LOGIA;
            case STYLE_EPEISTE:
                return STYLE_PARAMECIA;
            case STYLE_SNIPER:
                return STYLE_ZOAN;
            case STYLE_PARAMECIA:
                return STYLE_SNIPER;
            case STYLE_ZOAN:
                return STYLE_HAKI;
            case STYLE_LOGIA:
                return STYLE_EPEISTE;
            default:
                return "Aucun";
        }
    }

    //Indique contre quel style le combattant subit un désavantage (dégâts x0.75)
    public static String getFaiblesseContre(String style) {
        switch (style) {
            case STYLE_HAKI:
                return STYLE_ZOAN;
            case STYLE_EPEISTE:
                return STYLE_LOGIA;
            case STYLE_SNIPER:
                return STYLE_PARAMECIA;
            case STYLE_PARAMECIA:
                return STYLE_EPEISTE;
            case STYLE_ZOAN:
                return STYLE_SNIPER;
            case STYLE_LOGIA:
                return STYLE_HAKI;
            default:
                return "Aucune";
        }
    }

    //Vérifie si un combattant est encore en vie (strictement plus de 0 PV)
    public static boolean estVivant(int pvActuels) {
        return pvActuels > 0;
    }
}