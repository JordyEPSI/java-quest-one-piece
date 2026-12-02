import java.util.Scanner;

public class Main {

    // Demande un entier sans faire planter le code
    public static int lireEntier(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Erreur : entre un nombre valide : ");
            scanner.nextLine();
        }
        int valeur = scanner.nextInt();
        scanner.nextLine(); // Vide le retour à la ligne
        return valeur;
    }

    // Affiche le sac à dos en parcourant les tableaux avec une boucle for
    public static void afficherInventaire(String[] nomsObjets, int[] quantites) {
        System.out.println(" Sac à dos (" + PirateRpg.compterTotalObjets(quantites) + " objet(s)) :");
        for (int i = 0; i < nomsObjets.length; i++) {
            System.out.println("   - " + nomsObjets[i] + " : " + quantites[i] + " en stock");
        }
    }

    // Choix du style de combat avec une boucle do-while
    public static String choisirStyle(Scanner scanner) {
        String style = null;
        do {
            System.out.println("\nChoisis ton style de combat :");
            System.out.println("1. Haki       (105 PV | 22 ATK - Fort vs Logia)");
            System.out.println("2. Épéiste    ( 95 PV | 25 ATK - Fort vs Paramecia)");
            System.out.println("3. Sniper     ( 85 PV | 28 ATK - Fort vs Zoan)");
            System.out.println("4. Paramecia  (100 PV | 23 ATK - Fort vs Sniper)");
            System.out.println("5. Zoan       (125 PV | 19 ATK - Fort vs Haki)");
            System.out.println("6. Logia      ( 90 PV | 26 ATK - Fort vs Épéiste)");
            System.out.print("Ton choix (1 à 6) : ");

            int choix = lireEntier(scanner);
            style = PirateRpg.determinerStyle(choix);

            if (style == null) {
                System.out.println("Choix invalide : saisis un nombre entre 1 et 6.");
            }
        } while (style == null);
        return style;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=======================================");
        System.out.println("   JAVA QUEST : GRAND LINE ROAD TRIP   ");
        System.out.println("=======================================");

        // 1. Nom du joueur
        String nomPirate = "";
        while (nomPirate.isEmpty()) {
            System.out.print("Entre le nom de ton pirate : ");
            nomPirate = scanner.nextLine().trim();
            if (nomPirate.isEmpty()) {
                System.out.println("Erreur : le nom ne peut pas être vide.");
            }
        }

        // 2. Choix du style
        String stylePirate = choisirStyle(scanner);
        int pvMax = PirateRpg.getPvMaxInitial(stylePirate);
        int pvJoueur = pvMax;
        int attaqueBase = PirateRpg.getAttaqueInitiale(stylePirate);

        // 3. Inventaire de départ (5 Escargophones médicaux)
        String[] nomsObjets = {"Escargophone médical (+35 PV)"};
        int[] stockObjets = {5};

        // 4. Intro narrative
        System.out.println("\n==========================================");
        System.out.println("Les dernières paroles du Roi des Pirates, Gol D. Roger,");
        System.out.println("ont embrasé les océans et lancé la Grande Vague de Piraterie !");
        System.out.println("Capitaine " + nomPirate + ", avec ton style [" + stylePirate + "],");
        System.out.println("tu hisses ton pavillon pour braver la férocité des mers,");
        System.out.println("terrasser les équipages rivaux et découvrir le légendaire One Piece !");
        System.out.println("==========================================\n");

        // 5. Les 3 étapes de la traversée
        String[] iles = {"Île d'Alabasta", "Forteresse d'Enies Lobby", "Prison d'Impel Down"};
        String[] ennemis = {"Sir Crocodile", "Rob Lucci", "Magellan"};
        String[] stylesEnnemis = {PirateRpg.STYLE_LOGIA, PirateRpg.STYLE_ZOAN, PirateRpg.STYLE_PARAMECIA};
        int[] pvEnnemis = {75, 95, 115};
        int[] attaquesEnnemis = {15, 19, 23};

        int etape = 0;
        boolean jeuEnCours = true;

        // 6. Boucle du journal de bord
        while (jeuEnCours && PirateRpg.estVivant(pvJoueur) && etape < iles.length) {
            System.out.println("--- JOURNAL DE BORD (Cap sur : " + iles[etape] + ") ---");
            System.out.println("1. Consulter l'état de mon pirate");
            System.out.println("2. Utiliser un Escargophone médical (soin hors combat)");
            System.out.println("3. Débarquer sur " + iles[etape] + " et affronter " + ennemis[etape]);
            System.out.println("4. Changer de style de combat");
            System.out.println("5. Quitter le jeu");
            System.out.print("Que faire ? : ");
            int choixMenu = lireEntier(scanner);

            switch (choixMenu) {
                case 1:
                    System.out.println("\n==========================================");
                    System.out.println(" FICHE DU PIRATE : " + nomPirate);
                    System.out.println(" Style de combat : " + stylePirate);
                    System.out.println(" Points de vie   : " + pvJoueur + " / " + pvMax + " PV");
                    System.out.println(" Puissance d'ATK : " + attaqueBase);
                    afficherInventaire(nomsObjets, stockObjets);
                    System.out.println("==========================================\n");
                    break;

                case 2:
                    if (stockObjets[0] <= 0) {
                        System.out.println("\nTon sac ne contient plus d'Escargophone médical !\n");
                    } else if (pvJoueur == pvMax) {
                        System.out.println("\nTes PV sont déjà au maximum (" + pvJoueur + "/" + pvMax + " PV).\n");
                    } else {
                        stockObjets[0] = PirateRpg.utiliserObjet(stockObjets[0], 1);
                        pvJoueur = PirateRpg.soigner(pvJoueur, pvMax, PirateRpg.SOIN_ESCARGOPHONE);
                        System.out.println("\nPurupurupuru... Law a effectué un soin ! Tu as maintenant " + pvJoueur + "/" + pvMax + " PV.\n");
                    }
                    break;

                case 3:
                    int pvBoss = pvEnnemis[etape];
                    int tour = 1;

                    System.out.println("\n==========================================");
                    System.out.println(" ESCALE SUR " + iles[etape].toUpperCase() + " !");
                    System.out.println(" DUEL : " + nomPirate + " [" + stylePirate + "] VS " + ennemis[etape] + " [" + stylesEnnemis[etape] + "]");
                    System.out.println("==========================================");

                    // Boucle de combat au tour par tour
                    while (PirateRpg.estVivant(pvJoueur) && PirateRpg.estVivant(pvBoss)) {
                        System.out.println("\n--- Tour " + tour + " ---");
                        System.out.println(nomPirate + " : " + pvJoueur + "/" + pvMax + " PV (ATK : " + attaqueBase + ") | " + ennemis[etape] + " : " + pvBoss + " PV");
                        System.out.println("1. Attaquer");
                        System.out.println("2. Escargophone médical (+35 PV) [Stock : " + stockObjets[0] + "]");
                        System.out.print("Action : ");
                        int action = lireEntier(scanner);

                        if (action == 1) {
                            double mult = PirateRpg.getMultiplicateurAffinite(stylePirate, stylesEnnemis[etape]);
                            int degats = PirateRpg.calculerDegats(attaqueBase, stylePirate, stylesEnnemis[etape]);
                            pvBoss = PirateRpg.subirDegats(pvBoss, degats);

                            System.out.print("\n> " + nomPirate + " attaque " + ennemis[etape] + " et inflige " + degats + " dégâts !");
                            if (mult > 1.0) {
                                System.out.print(" (Avantage de style x1.5 !)");
                            } else if (mult < 1.0) {
                                System.out.print(" (Désavantage de style x0.75...)");
                            }
                            System.out.println("\n  PV restants de " + ennemis[etape] + " : " + pvBoss + " PV");

                        } else if (action == 2) {
                            if (stockObjets[0] <= 0) {
                                System.out.println("\nTu n'as plus d'Escargophone médical !");
                                continue;
                            }
                            if (pvJoueur == pvMax) {
                                System.out.println("\nTes PV sont déjà au maximum !");
                                continue;
                            }
                            stockObjets[0] = PirateRpg.utiliserObjet(stockObjets[0], 1);
                            pvJoueur = PirateRpg.soigner(pvJoueur, pvMax, PirateRpg.SOIN_ESCARGOPHONE);
                            System.out.println("\n> Purupurupuru... Law est là ! Tes PV remontent à " + pvJoueur + "/" + pvMax + " PV !");

                        } else {
                            System.out.println("\nAction invalide : tape 1 ou 2 !");
                            continue;
                        }

                        // Riposte s'il est encore en vie
                        if (PirateRpg.estVivant(pvBoss)) {
                            double multBoss = PirateRpg.getMultiplicateurAffinite(stylesEnnemis[etape], stylePirate);
                            int degatsBoss = PirateRpg.calculerDegats(attaquesEnnemis[etape], stylesEnnemis[etape], stylePirate);
                            pvJoueur = PirateRpg.subirDegats(pvJoueur, degatsBoss);

                            System.out.print("> " + ennemis[etape] + " riposte et t'inflige " + degatsBoss + " dégâts !");
                            if (multBoss > 1.0) {
                                System.out.print(" (Avantage de style x1.5 !)");
                            } else if (multBoss < 1.0) {
                                System.out.print(" (Désavantage de style x0.75...)");
                            }
                            System.out.println("\n  Tes PV restants : " + pvJoueur + " PV");
                        }

                        tour++;
                    }

                    // Issue du duel
                    if (PirateRpg.estVivant(pvJoueur)) {
                        System.out.println("\nVICTOIRE ! Tu as terrassé " + ennemis[etape] + " sur " + iles[etape]);
                        stockObjets[0]++;
                        System.out.println("Butin de victoire : tu trouves 1 Escargophone médical !\n");
                        etape++;
                    }
                    break;

                case 4:
                    stylePirate = choisirStyle(scanner);
                    pvMax = PirateRpg.getPvMaxInitial(stylePirate);
                    attaqueBase = PirateRpg.getAttaqueInitiale(stylePirate);
                    if (pvJoueur > pvMax) {
                        pvJoueur = pvMax;
                    }
                    System.out.println("\nStyle modifié ! Tu maîtrises désormais [" + stylePirate + "] (" + pvJoueur + "/" + pvMax + " PV | " + attaqueBase + " ATK).\n");
                    break;

                case 5:
                    System.out.println("\n==========================================");
                    System.out.println("Ton Log Pose s'arrête sur cette île pour une escale, Capitaine " + nomPirate);
                    System.out.println("Dès que son aiguille aura fini de charger, tu reprendras la mer pour conquérir le One Piece !");
                    System.out.println("==========================================");
                    jeuEnCours = false;
                    break;

                default:
                    System.out.println("\nOption invalide : entre un nombre entre 1 et 5.\n");
                    break;
            }
        }

        // Conclusion finale (Victoire ou Défaite)
        if (!PirateRpg.estVivant(pvJoueur)) {
            System.out.println("\n==========================================");
            System.out.println("DÉFAITE... Tu as été mis K.O. sur " + iles[etape]);
            System.out.println("Relève-toi, entraîne ton Haki et repars à l'assaut de Grand Line !");
            System.out.println("==========================================");
        } else if (etape == iles.length) {
            System.out.println("\n==========================================");
            System.out.println("FÉLICITATIONS CAPITAINE " + nomPirate.toUpperCase());
            System.out.println("Tu as vaincu tous les rivaux de Grand Line !");
            System.out.println("Mais ce n'est pas fini, il te reste à traverser le Nouveau Monde...");
            System.out.println("==========================================");
        }

        scanner.close();
    }
}