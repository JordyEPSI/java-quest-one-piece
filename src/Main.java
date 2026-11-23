import java.util.Scanner;

public class Main {

    // Lit un entier sans faire planter le jeu (lettre ou vide)
    public static int lireEntier(Scanner scanner) {
        String saisie = scanner.nextLine().trim();
        try {
            return Integer.parseInt(saisie);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Gère l'affichage et la sélection sécurisée parmi les 6 styles de combat
    public static String choisirStyle(Scanner scanner) {
        String styleChoisi = null;
        while (styleChoisi == null) {
            System.out.println("\nChoisissez votre style de combat :");
            System.out.println("1. Haki       (105 PV | 22 ATK - Fort vs Logia)");
            System.out.println("2. Épéiste    ( 95 PV | 25 ATK - Fort vs Paramecia)");
            System.out.println("3. Sniper     ( 85 PV | 28 ATK - Fort vs Zoan)");
            System.out.println("4. Paramecia  (100 PV | 23 ATK - Fort vs Sniper)");
            System.out.println("5. Zoan       (125 PV | 19 ATK - Fort vs Haki)");
            System.out.println("6. Logia      ( 90 PV | 26 ATK - Fort vs Épéiste)");
            System.out.print("Votre choix (1-6) : ");

            int choixStyle = lireEntier(scanner);
            styleChoisi = PirateRpg.determinerStyle(choixStyle);

            if (styleChoisi == null) {
                System.out.println("Choix invalide : veuillez saisir un nombre entre 1 et 6.");
            }
        }
        return styleChoisi;
    }

    // Affiche la fiche complète du pirate dans la console
    public static void afficherEtatPirate(String nom, String style, int pvActuels, int pvMax, int attaque) {
        String statut = PirateRpg.estVivant(pvActuels) ? "En pleine forme" : "K.O.";
        String avantage = PirateRpg.getAvantageContre(style);
        String faiblesse = PirateRpg.getFaiblesseContre(style);

        System.out.println("\n==========================================");
        System.out.println(" FICHE DU PIRATE : " + nom);
        System.out.println(" Style de combat : " + style);
        System.out.println(" Points de vie   : " + pvActuels + " / " + pvMax + " PV");
        System.out.println(" Puissance d'ATK : " + attaque);
        System.out.println(" Affinité (+)    : Fort contre " + avantage);
        System.out.println(" Faiblesse (-)   : Faible contre " + faiblesse);
        System.out.println(" Statut          : " + statut);
        System.out.println("==========================================\n");
    }

    // Affiche le menu principal du jeu
    public static void afficherMenuPrincipal() {
        System.out.println("--- JOURNAL DE BORD ---");
        System.out.println("1. Consulter l'état de mon pirate");
        System.out.println("2. Poursuivre l'aventure sur Grand Line");
        System.out.println("3. Changer de style de combat");
        System.out.println("4. Quitter le jeu");
        System.out.print("Votre choix : ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("   JAVA QUEST : GRAND LINE ARENA          ");
        System.out.println("==========================================");

        // 1. Saisir le nom sans être vide
        String nomPirate = "";
        while (nomPirate.isEmpty()) {
            System.out.print("Entrez le nom de votre pirate : ");
            nomPirate = scanner.nextLine().trim();
            if (nomPirate.isEmpty()) {
                System.out.println("Erreur : le nom ne peut pas être vide.");
            }
        }

        // 2. Choix initial parmi les 6 styles de combat
        String stylePirate = choisirStyle(scanner);

        // 3. Initialisation des caractéristiques
        int pvMax = PirateRpg.getPvMaxInitial(stylePirate);
        int pvActuels = pvMax;
        int attaque = PirateRpg.getAttaqueInitiale(stylePirate);

        // 4. Texte d'intro narratif
        System.out.println("\n==========================================");
        System.out.println("Les dernières paroles du Roi des Pirates, Gol D. Roger,");
        System.out.println("ont embrasé les océans et lancé la Grande Vague de Piraterie !");
        System.out.println("Capitaine " + nomPirate + ", fort de votre maîtrise [" + stylePirate + "],");
        System.out.println("vous hissez votre pavillon pour braver la férocité des mers,");
        System.out.println("terrasser les équipages rivaux et découvrir le légendaire One Piece !");
        System.out.println("==========================================\n");

        // 5. Le menu
        boolean enCours = true;
        while (enCours && PirateRpg.estVivant(pvActuels)) {
            afficherMenuPrincipal();
            int choixMenu = lireEntier(scanner);

            switch (choixMenu) {
                case 1:
                    afficherEtatPirate(nomPirate, stylePirate, pvActuels, pvMax, attaque);
                    break;
                case 2:
                    System.out.println("\n[Cap sur la prochaine île... Le système de combat arrive à l'Étape 2 !]\n");
                    break;
                case 3:
                    int ancienPvMax = pvMax;
                    stylePirate = choisirStyle(scanner);
                    pvMax = PirateRpg.getPvMaxInitial(stylePirate);
                    attaque = PirateRpg.getAttaqueInitiale(stylePirate);
                    if (pvActuels == ancienPvMax) {
                        pvActuels = pvMax;
                    } else {
                        pvActuels = Math.min(pvActuels, pvMax);
                    }
                    System.out.println("\nStyle modifié ! Vous maîtrisez désormais [" + stylePirate + "] (" + pvActuels + "/" + pvMax + " PV | " + attaque + " ATK).\n");
                    break;
                case 4:
                    System.out.println("\n==========================================");
                    System.out.println("Ton Log Pose s'arrête sur cette île pour une escale, Capitaine " + nomPirate + " !");
                    System.out.println("Dès que son aiguille aura fini de charger, tu reprendras la mer pour conquérir le One Piece !");
                    System.out.println("==========================================");
                    enCours = false;
                    break;
                default:
                    System.out.println("\nOption invalide : veuillez entrer 1, 2, 3 ou 4.\n");
                    break;
            }
        }
        scanner.close();
    }
}