
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class MethodesBatailleNavale {
    static Scanner scInt = new Scanner(System.in);
    static Scanner scChar = new Scanner(System.in);
    static Scanner scString = new Scanner(System.in);

    public static final char RATE = 'O';  // si rate bateau
    public static final char TOUCHE = 'X'; // si touche bateau
    public static final char VIDE = '.'; // le char par defaut dans le bateau

    public static final int TAILLEPLATEAU = 10;
    // création du tableau des bateaux
    public static final char PORTEAVION = 'p';
    public static final char CROISEUR = 'c';
    public static final char CONTRETORPILLEUR='d';
    public static final  char CONTRETORPILLEUR2='r';
    public static final char TORPILLEUR = 't';
    public static ArrayList<Character> BATEAUXJ1 = new ArrayList<>(List.of(PORTEAVION, CROISEUR, CONTRETORPILLEUR,
                                                                         CONTRETORPILLEUR2, TORPILLEUR));
    public static ArrayList<Character> BATEAUXJ2 = new ArrayList<>(List.of(PORTEAVION, CROISEUR, CONTRETORPILLEUR,
            CONTRETORPILLEUR2, TORPILLEUR));





    public static char[][] creationDePlateauEtPLacementBateauBot(String nomBot) {
        char[][] plateau = new char[TAILLEPLATEAU][TAILLEPLATEAU];
        System.out.println("------Tour de "+ nomBot +"------");
        System.out.println();
        System.out.println("Vous allez placer vos bâteaux dans la grille (10x10). Vous avez 5 bâteaux à placer : \n" +
                "1 Porte-avions (5 cases).\n" +
                "1 Croiseur (4 cases).\n" +
                "2 Contre-torpilleurs (3 cases).\n" +
                "1 Torpilleur (2 cases).");
        remplitLePLateauVide(plateau);
        placerBateauBot(plateau);
        System.out.println("Votre plateau avec vos bâteaux : ");
        afficherGrilleDeJeu(plateau);
        System.out.println("Vous avez placer tous vos bâteaux !");
        return plateau;
    }

    public static char[][] creationDePlateauEtPLacementBateauJoueur(String joueur) {
        char[][] plateau = new char[TAILLEPLATEAU][TAILLEPLATEAU];
        System.out.println("------Tour de "+ joueur +"------");
        System.out.println();
        System.out.println("Vous allez placer vos bâteaux dans la grille (10x10). Vous avez 5 bâteaux à placer (Dans le même ordre que l'affichage) : \n" +
                "1 Porte-avions (5 cases).\n" +
                "1 Croiseur (4 cases).\n" +
                "2 Contre-torpilleurs (3 cases).\n" +
                "1 Torpilleur (2 cases).");
        System.out.println();
        remplitLePLateauVide(plateau);
        placerBateau(plateau);
        System.out.println("Votre plateau avec vos bâteaux : ");
        afficherGrilleDeJeu(plateau);
        System.out.println("Vous avez placer tous vos bâteaux !");
        System.out.println();
        return plateau;
    }

    public static ArrayList<Character> copieListeBateaux(){
        return new ArrayList<>(BATEAUXJ1);
    }


    public static void affciheDeuxPlateauxCoteACote (char[][] t1, char[][] t2){
        System.out.print("   ");
        for (int i = 0; i < t1.length; i++) {
            System.out.print((char) ('A' + i) + " ");
        }

        System.out.print("\t");

        System.out.print("   ");
        for (int i = 0; i < t1.length; i++) {
            System.out.print((char) ('A' + i) + " ");
        }

        System.out.println();

        for (int i = 0; i < t1.length; i++) {
            // "%2d" pour formater la string (ça nous donne l'espace voulu)
            System.out.printf("%2d ", i + 1);

            for (int j = 0; j < t1[i].length; j++) {
                System.out.print(t1[i][j] + " ");
            }
            System.out.print("\t");
            System.out.printf("%2d ", i + 1);
            for (int j = 0; j < t2[i].length; j++) {
                System.out.print(t2[i][j] + " ");
            }

            System.out.println();


        }

    }

    //Affiche le plateau de jeu.
    public static void afficherGrilleDeJeu(char[][] t) {
        System.out.print("   ");
        for (int i = 0; i < t.length; i++) {
            System.out.print((char) ('A' + i) + " "); // (char) pour mettre A sous forme lettre et pas chiffre
        }
        System.out.println();

        for (int i = 0; i < t.length; i++) {
            // "%2d" pour formater la String (ça nous donne l'espace voulu)
            System.out.printf("%2d ", i + 1);

            for (int j = 0; j < t[i].length; j++) {
                System.out.print(t[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    } //C'est fait

    public static void effaceAffichageConsole (){
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    //Remplit le plateau du joueur avec le caractère vide.
    public static void remplitLePLateauVide(char[][] plateau) {
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[i].length; j++) {
                plateau[i][j] = VIDE;
            }
        }
    }


    public static boolean peutPlacer(char[][] plateau, int ligne, int col, int taille, char orientation) {

        // voir si ça dépasse du tableau

        if (orientation == 'V') {
            if (ligne + taille - 1 >= plateau.length) {
                return false;
            }
        }

        else {
            if (col + taille - 1 >= plateau[0].length) {
                return false;
            }
        }

        //voir si ça chevauche un autre bateau

        for (int j = 0; j < taille; j++) {
            int l = ligne;
            int c = col;

            if (orientation == 'V') {
                l = ligne + j;
            } else {
                c = col + j;
            }

            if (plateau[l][c] != '.') {
                return false;
            }
        }

        return true;
    }

    /* méthode qui va faire placer au joueur tous ses bateux via des appels successifs de la méthode liée à
     * chaque type de bateau
     */
    public static void placerBateau(char[][] plateau){

        // création du tableau des bateaux



        // création du tableau de la taille des bateaux

        int [] tailleBateaux = new int[5];

        tailleBateaux[0]= 5;
        tailleBateaux[1]= 4;
        tailleBateaux[2]= 3;
        tailleBateaux[3]= 3;
        tailleBateaux[4]= 2;



        for (int i = 0; i < BATEAUXJ1.size(); i++) {

            boolean place = false; // passe à true quand le bateau est correct

            while (!place) {

                // demande l'emplacement du bateau ( ligne colonne )

                int ligne;
                int col;
                afficherGrilleDeJeu(plateau);
                do {
                    System.out.println("Pour placer votre bâteau, saisir la ligne (1 à 10) :");
                    ligne = scInt.nextInt() - 1;
                } while (ligne < 0 || ligne > 9);

                do {
                    System.out.println("Puis, saisir la colonne (A à J) :");
                    col = metLettreMajPuisInt(scChar.next().charAt(0));
                }while (col < 0 || col > 9);

                // demande le sens du bateau

                char choix;
                do {
                    System.out.println("Entrer V pour mettre votre bâteau à la vertical et H pour le mettre à l'horizontal :");
                    choix = Character.toUpperCase(scChar.next().charAt(0));
                } while (choix != 'V' && choix != 'H');

                //  vérif pour voir si c'est bien plaçable

                if (peutPlacer(plateau, ligne, col, tailleBateaux[i], choix)) {
                    for (int j = 0; j < tailleBateaux[i]; j++) {
                        if (choix == 'V') {
                            plateau[ligne + j][col] = BATEAUXJ1.get(i);
                        } else {
                            plateau[ligne][col + j] = BATEAUXJ1.get(i);
                        }
                    }
                    place = true;
                } else {
                    System.out.println("Placement impossible : Recommencer");
                }
            }
        }
    }

    public static void placerBateauBot(char[][] plateau){

        // création du tableau des bateaux

        char porteAvion = 'p';
        char croiseur = 'c';
        char contreTorpilleur='d';
        char contreTorpilleur2='r';
        char Torpilleur = 't';
        char [] bateaux = new char[5];

        bateaux[0]=porteAvion;
        bateaux[1]=croiseur;
        bateaux[2]=contreTorpilleur;
        bateaux[3]=contreTorpilleur2;
        bateaux[4]=Torpilleur;

        // création du tableau de la taille des bateaux

        int [] tailleBateaux = new int[5];

        tailleBateaux[0]= 5;
        tailleBateaux[1]= 4;
        tailleBateaux[2]= 3;
        tailleBateaux[3]= 3;
        tailleBateaux[4]= 2;

        for (int i = 0; i < bateaux.length; i++) {

            boolean place = false; // passe à true quand le bateau est correct

            while (!place) {

                // demande l'emplacement du bateau ( ligne colonne )

                int ligne;
                int col;
                afficherGrilleDeJeu(plateau);

                System.out.println("Saisir la ligne (1 à 10) :");
                ligne = (int) (Math.random()*10);
                System.out.println("Je choisis la ligne " + ligne);

                System.out.println("Saisir la colonne (A à J) :");
                col = (int) (Math.random()*10);
                System.out.println("Je choisis la colonne " + Character.toUpperCase((char) col));


                // demande le sens du bateau
                System.out.println("Entrer V pour vertical et H pour horizontal :");
                char choix = (Math.random() < 0.5) ? 'V' : 'H';
                System.out.println("Je choisis " + choix);


                //  vérif pour voir si c'est bien plaçable

                if (peutPlacer(plateau, ligne, col, tailleBateaux[i], choix)) {
                    for (int j = 0; j < tailleBateaux[i]; j++) {
                        if (choix == 'V') {
                            plateau[ligne + j][col] = bateaux[i];
                        } else {
                            plateau[ligne][col + j] = bateaux[i];
                        }
                    }
                    place = true;
                } else {
                    System.out.println("Placement impossible : Recommencer");
                }
            }
        }
    }

    public static int choixIndiceLigneOuColonneAlea(){
        int indiceFinale = 0;
        int [] choixAlea = new int [10];
        choixAlea[0] = 5;
        choixAlea[1] = 5;
        choixAlea[2] = 5;
        choixAlea[3] = 20; // milieu du plateau ligne 4
        choixAlea[4] = 20; // milieu du plateau ligne 5
        choixAlea[5] = 20; // milieu du bateau  ligne 6
        choixAlea[6] = 5;
        choixAlea[7] = 5;
        choixAlea[8] = 5;
        choixAlea[9] = 5;

        int aleatoire = (int) (Math.random() * 100);

        for (int i = 0; i < choixAlea.length; i++) {
            aleatoire -= choixAlea[i];
            if(aleatoire < 0)
                indiceFinale = i;
        }


        return indiceFinale;
    }


    //Demande au joueur d'écrire un pseudo compris entre 2 et 20 caractères.
    public static String ecritLesPseudos(int numJoueur) {
        String pseudo;
        do {
            System.out.print("Pseudo du joueur " + numJoueur + " (entre 2 et 20 caractères) : ");
            pseudo = scString.nextLine();
        } while (pseudo.length() < 2 || pseudo.length() > 20);
        return pseudo;
    } //C'est fait


    public static boolean modifieCasePlateau(char [][] pAdversaire, char [][] pGuess,
                                             int ligne, int colonne,
                                             ArrayList<Character>bateauxAdversaire){
        if (pAdversaire[ligne][colonne] == TOUCHE || pAdversaire[ligne][colonne] == RATE) {
            System.out.println("vous ne pouvez pas tirer sur un endroit où vous avez déjà tiré !!");
            return true; // je veux juste qu'il ne joue pas sur une même case sans que ça saute son tour
        } else if (pAdversaire[ligne][colonne] != VIDE) {
            char bateauTouche = pAdversaire[ligne][colonne];
            pGuess[ligne][colonne] = TOUCHE;
            pAdversaire[ligne][colonne] = TOUCHE;
            System.out.println("bâteau touché, rejouer !");
            if (bateauCoule(pAdversaire, bateauTouche)) {
                System.out.println("Vous avez coulé un bâteau, bien joué, vous pouvez rejouer !");
                bateauxAdversaire.remove(Character.valueOf(bateauTouche));
            }
            return true; // il a touché donc rejoue
        } else {
            pGuess[ligne][colonne] = RATE;
            pAdversaire[ligne][colonne] = RATE;
            System.out.println("C'est raté !");
            return false;
        }

    }
    //Demande au joueur de viser une ligne et colonne du plateau. Si un bateau est touché un 'X' se met dans la case,
    // si un bâteau est coulé suite à cette action la console le lui annonce et le joueur pourra rejouer.
    // Si le joueur rate ça signe la fin de son tour.
    public static void tireSurBateau(char[][] pAdversaire, char[][] pGuess, String pseudo,
                                     ArrayList<Character>bateauxAdversaire) { //Si le bateau est touche, le joueur rejoue et l'emplacement touche dans le tableau devient une croix 'X', si le joueur rate la méthode s'arrête.
        int ligne;
        boolean TireToucher = true;

        System.out.println("------Tour de " + pseudo +"------");
        System.out.println();
        while (TireToucher && !BATEAUXJ1.isEmpty() && !BATEAUXJ2.isEmpty()) {

            do {
                System.out.print("Saisir la ligne à viser (1,2,3,4,5,6,7,8,9,10) : ");
                ligne = scInt.nextInt() - 1;
            } while (ligne < 0 || ligne > 9);

            System.out.println();

            int colonne;
            do {
                System.out.print("Saisir la colonne à viser (A,B,C,D,E,F,G,H,I,J) : ");
                colonne = metLettreMajPuisInt(scChar.next().charAt(0));
            } while (colonne < 0 || colonne > 9);

            TireToucher = modifieCasePlateau(pAdversaire, pGuess, ligne, colonne, bateauxAdversaire);
        }
    }

    public static void tireSurBateauBotNormal(char[][] pAdversaire, char[][] pGuess, String pseudo,
                                              ArrayList<Character>bateauxAdversaire) { //Si le bateau est touche, le joueur rejoue et l'emplacement touche dans le tableau devient une croix 'X', si le joueur rate la méthode s'arrête.
        int ligne;
        boolean TireToucher = true;
        System.out.println("------Tour de "+ pseudo +"------");
        System.out.println();

        while (TireToucher && !BATEAUXJ1.isEmpty() && !BATEAUXJ2.isEmpty()) {

            System.out.print("Saisir la ligne à viser (1,2,3,4,5,6,7,8,9,10) : ");
            ligne = (int) (Math.random() * 10) +1;
            System.out.println("Je choisis la ligne " +ligne);
            ligne = ligne - 1;

            System.out.println();
            int colonne;
            System.out.println("Saisir la colonne à viser (A,B,C,D,E,F,G,H,I,J) : ");
            colonne = (int) (Math.random() * 10);
            System.out.println("Je choisis la colonne "+ (char) ('A' + colonne));

            TireToucher = modifieCasePlateau(pAdversaire, pGuess, ligne, colonne, bateauxAdversaire);
        }
    }

    // Retourne vrai si case dans le plateau et différent de TOUCHE et RATE
    public static boolean caseNonTireeBotDifficile(char[][] plateau, int ligne, int colonne) {
        return ligne >= 0 && ligne < plateau.length
                && colonne >= 0 && colonne < plateau[ligne].length
                && plateau[ligne][colonne] != TOUCHE
                && plateau[ligne][colonne] != RATE;
    }
    // Renvoie {ligne, colonne} de la case que le bot va viser.
    // derLigne et derColonne : dernière case touchée dont le bateau n'est pas coulé (-1 si aucune).
    public static int[] choisitCibleBotDifficile(char[][] plateau, int derLigne, int derColonne) {

        // Si la dernière case est touchée et pas coulé le bot tire autour pour essayer de retourcher le même bateau.
        if (derLigne != -1) {
            int[] decalageLigne = {-1, 1, 0, 0};   // haut, bas, gauche, droite
            int[] decalageColonne = {0, 0, -1, 1};
            ArrayList<int[]> aCote = new ArrayList<>();

            for (int k = 0; k < 4; k++) {
                int l = derLigne + decalageLigne[k];
                int c = derColonne + decalageColonne[k];
                if (caseNonTireeBotDifficile(plateau, l, c)) {
                    aCote.add(new int[]{l, c});
                }
            }
            if (!aCote.isEmpty()) {
                return aCote.get((int) (Math.random() * aCote.size()));
            }
        }

        // on liste les cases du damier non tirées (et les autres pour quand le damier sera entièrement tiré).
        ArrayList<int[]> damier = new ArrayList<>();
        ArrayList<int[]> autres = new ArrayList<>();
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[i].length; j++) {
                if (caseNonTireeBotDifficile(plateau, i, j)) { //Divise le plateau en deux parmi les cases !=TOUCHE/RATE.
                    if ((i + j) % 2 == 0) {
                        damier.add(new int[]{i, j});
                    } else {
                        autres.add(new int[]{i, j});
                    }
                }
            }
        }
        // Si le damier est entièrement tiré, on passe sur les autres cases (qui ne sont pas tirées).
        ArrayList<int[]> choix;
        if (damier.isEmpty()) {
            choix = autres;
        } else {
            choix = damier;
        }
        return choix.get((int) (Math.random() * choix.size()));
    }

    public static void tireSurBateauBotDifficile(char[][] pAdversaire, char[][] pGuess, String pseudo,
                                                 ArrayList<Character> bateauxAdversaire) {
        int derLigne = -1;      // dernière case touchée dont le bateau n'est pas encore coulé
        int derColonne = -1;
        boolean tireToucher = true;

        System.out.println("------Tour de " + pseudo + "------");
        System.out.println();

        while (tireToucher && !BATEAUXJ1.isEmpty() && !BATEAUXJ2.isEmpty()) {

            int[] cible = choisitCibleBotDifficile(pAdversaire, derLigne, derColonne);
            int ligne = cible[0];
            int colonne = cible[1];

            System.out.print("Saisir la ligne à viser (1,2,3,4,5,6,7,8,9,10) : ");
            System.out.println("Je choisis la ligne " + (ligne + 1));
            System.out.println();
            System.out.print("Saisir la colonne à viser (A,B,C,D,E,F,G,H,I,J) : ");
            System.out.println("Je choisis la colonne " + (char) ('A' + colonne));

            // On retient ce qu'il y avait dans la case AVANT le tir (modifieCasePlateau la remplace par X ou O)
            char caseAvant = pAdversaire[ligne][colonne];

            tireToucher = modifieCasePlateau(pAdversaire, pGuess, ligne, colonne, bateauxAdversaire);

            if (caseAvant != VIDE) {   // la case contenait un bateau : c'est touché
                if (bateauCoule(pAdversaire, caseAvant)) {
                    derLigne = -1;     // bateau coulé : on repasse en mode recherche
                    derColonne = -1;
                } else {
                    derLigne = ligne;  // pas coulé : on tirera autour de cette case
                    derColonne = colonne;
                }
            }
        }
    }

    public static void tireSurBateauBotCauchemar(char[][] plateauAdversaire, char[][] plateauGuess, String pseudo,
                                                 ArrayList<Character>bateauxAdversaire) { //Si le bateau est touche, le joueur rejoue et l'emplacement touche dans le tableau devient une croix 'X', si le joueur rate la méthode s'arrête.
        int ligne = 0;
        int colonne = 0;
        boolean TireToucher = true;

        System.out.println("------Tour de "+ pseudo +"------");
        System.out.println();

        while (TireToucher && !BATEAUXJ1.isEmpty() && !BATEAUXJ2.isEmpty()) {
            boolean bateauTrouve = false;
            int i = 0;
            while (i < plateauAdversaire.length && !bateauTrouve){
               int j = 0;
                while (j < plateauAdversaire[i].length && !bateauTrouve) {
                    if (plateauAdversaire[i][j] != VIDE && plateauAdversaire[i][j] != TOUCHE && plateauAdversaire[i][j] != RATE){
                        ligne = i;
                        colonne = j;
                        bateauTrouve = true;
                    }
                    j++;
                }
                i++;
            }

            System.out.print("Saisir la ligne à viser (1,2,3,4,5,6,7,8,9,10) : ");
            System.out.println("Je choisis la ligne " + (ligne+1));

            System.out.println();

            System.out.println("Saisir la colonne à viser (A,B,C,D,E,F,G,H,I,J) : ");
            System.out.println("Je choisis la colonne "+ (char) ('A' + colonne));

           TireToucher = modifieCasePlateau(plateauAdversaire, plateauGuess, ligne, colonne, bateauxAdversaire);
        }
    }


    //Met un caractère qui est en minuscule en Majuscule puis le transforme en int.
    public static int metLettreMajPuisInt(char lettreMinuscule) {
        char lettreEnMajuscule = Character.toUpperCase(lettreMinuscule);
        return (int) lettreEnMajuscule - 65;  //Fait en sorte que 'A' soit 0, 'B' soit 1 ...
    }


    // Retourne vrai s'il n'y a plus d'occurence de la lettre associée à un bâteau dans le plateau.
    public static boolean bateauCoule(char[][] plateau, char bateauTouche) {
        for (int i = 0; i < plateau.length; i++) {
            for (int j = 0; j < plateau[i].length; j++) {
                if (plateau[i][j] == bateauTouche)
                    return false;
            }
        }
        return true;
    }


    public static void quiGagne(char[][] pJ1, char[][] pJ2, String J1, String J2){
        if (!BATEAUXJ1.isEmpty()) {
            // J1 a encore des bateaux : il a gagné
            System.out.println(J1 + " a gagné la partie, voici son plateau suivit du plateau de " + J2);
            affciheDeuxPlateauxCoteACote(pJ1, pJ2);
        }
        else if(!BATEAUXJ2.isEmpty()) {
            // J2 a encore des bateaux : il a gagné
            System.out.println(J2 + " a gagné la partie, voici son plateau suivit du plateau de " + J1);
            affciheDeuxPlateauxCoteACote(pJ2, pJ1);
        }
    }


    //Le jeu en JcJ jusqu'à la fin !
    public static void batailleNavalleJcJ() {
        System.out.println("Vous allez jouer entre vous, veuillez entrer le pseudo du premier joueur puis du second.");
        String joueur1 = ecritLesPseudos(1);
        String joueur2 = ecritLesPseudos(2);
        System.out.println("les deux pseudos sont : " + joueur1 + " Et : " + joueur2);
        char[][] plateauJ1 = creationDePlateauEtPLacementBateauJoueur(joueur1);
        char[][] plateauJ1Guess = new char[TAILLEPLATEAU][TAILLEPLATEAU];
        remplitLePLateauVide(plateauJ1Guess);
        ArrayList<Character> bateauxJ1 = copieListeBateaux();

        effaceAffichageConsole();

        char[][] plateauJ2 = creationDePlateauEtPLacementBateauJoueur(joueur2);
        char[][] plateauJ2Guess = new char[TAILLEPLATEAU][TAILLEPLATEAU];
        remplitLePLateauVide(plateauJ2Guess);
        ArrayList<Character> bateauxJ2 = copieListeBateaux();

        effaceAffichageConsole();

        while (!BATEAUXJ1.isEmpty() && !BATEAUXJ2.isEmpty()) {
            MethodesBatailleNavale.tireSurBateau(plateauJ2, plateauJ1Guess, joueur1, BATEAUXJ2);

            effaceAffichageConsole();

            if(!BATEAUXJ2.isEmpty())
                MethodesBatailleNavale.tireSurBateau(plateauJ1, plateauJ2Guess, joueur2, BATEAUXJ1);

            effaceAffichageConsole();
        }
        quiGagne(plateauJ1, plateauJ2, joueur1, joueur2);
    }

    //Le jeu en JcBotFAcile jusque la fin !
    // Bot facile : Jack Sparrow;
    // Bot difficile : Monkey D. Luffy;
    // Bot CAUCHEMAR : John D. Lakaka;
    public static void batailleNavalleJcBot(String nomBot){
        System.out.println("Vous allez jouer contre " + nomBot + ", veuillez entrer votre pseudo.");
        String joueur1 = ecritLesPseudos(1);

        char[][] plateauJ1 = creationDePlateauEtPLacementBateauJoueur(joueur1);
        char[][] plateauJ1Guess = new char[TAILLEPLATEAU][TAILLEPLATEAU];
        remplitLePLateauVide(plateauJ1Guess);
        ArrayList<Character> bateauxJ1 = copieListeBateaux();

        effaceAffichageConsole();

        char[][] plateauJ2 = creationDePlateauEtPLacementBateauBot(nomBot);
        char[][] plateauJ2Guess = new char[TAILLEPLATEAU][TAILLEPLATEAU];
        remplitLePLateauVide(plateauJ2Guess);
        ArrayList<Character> bateauxJ2 = copieListeBateaux();

        effaceAffichageConsole();

        while (!BATEAUXJ1.isEmpty() && !BATEAUXJ2.isEmpty()) {
            if (!BATEAUXJ2.isEmpty()) {
                tireSurBateau(plateauJ2, plateauJ1Guess, joueur1, BATEAUXJ2);
                effaceAffichageConsole();
            }

            if(!BATEAUXJ1.isEmpty()) {
                switch (nomBot) {
                    case "Jack Sparrow":
                        tireSurBateauBotNormal(plateauJ1, plateauJ2Guess, nomBot, BATEAUXJ1);
                        break;

                    case "Monkey D. Luffy":
                        tireSurBateauBotDifficile(plateauJ1, plateauJ2Guess, nomBot, BATEAUXJ1);
                        break;

                    case "John D. Lakaka":
                        tireSurBateauBotCauchemar(plateauJ1, plateauJ2Guess, nomBot, BATEAUXJ1);
                        break;
                }
            }else
                System.out.println("Je t'ai laminé, je suis le POAT (Pirate Of All Time).");
            effaceAffichageConsole();
        }
        quiGagne(plateauJ1, plateauJ2, joueur1, nomBot);
    }
    //Le jeu en BotVSBot
    public static void batailleNavalleBotcBot(String nomBot1, String nomBot2){
        char[][] plateauBot1 = creationDePlateauEtPLacementBateauBot(nomBot1);
        char[][] plateauBot1Guess = new char[TAILLEPLATEAU][TAILLEPLATEAU];
        remplitLePLateauVide(plateauBot1Guess);
        ArrayList<Character> bateauxJ1 = copieListeBateaux();

        effaceAffichageConsole();

        char[][] plateauBot2 = creationDePlateauEtPLacementBateauBot(nomBot2);
        char[][] plateauBot2Guess = new char[TAILLEPLATEAU][TAILLEPLATEAU];
        remplitLePLateauVide(plateauBot2Guess);
        ArrayList<Character> bateauxJ2 = copieListeBateaux();

        effaceAffichageConsole();

        while (!BATEAUXJ1.isEmpty() && !BATEAUXJ2.isEmpty()) {
            if(!BATEAUXJ2.isEmpty()) {
                switch (nomBot1) {
                    case "Jack Sparrow":
                        tireSurBateauBotNormal(plateauBot2, plateauBot1Guess, nomBot1, BATEAUXJ2);
                        break;

                    case "Monkey D. Luffy":
                        tireSurBateauBotDifficile(plateauBot2, plateauBot1Guess, nomBot1, BATEAUXJ2);
                        break;

                    case "John D. Lakaka":
                        tireSurBateauBotCauchemar(plateauBot2, plateauBot1Guess, nomBot1, BATEAUXJ2);
                        break;
                }
            }else
                System.out.println("Je t'ai laminé, je suis le POAT (Pirate Of All Time).");

            effaceAffichageConsole();

            if(!BATEAUXJ1.isEmpty()) {

                switch (nomBot2) {
                    case "Jack Sparrow":
                        tireSurBateauBotNormal(plateauBot1, plateauBot2Guess, nomBot2, BATEAUXJ1);
                        break;

                    case "Monkey D. Luffy":
                        tireSurBateauBotDifficile(plateauBot1, plateauBot2Guess, nomBot2, BATEAUXJ1);
                        break;

                    case "John D. Lakaka":
                        tireSurBateauBotCauchemar(plateauBot1, plateauBot2Guess, nomBot2, BATEAUXJ1);
                        break;
                }
            }else
                System.out.println("Je t'ai laminé, je suis le POAT (Pirate Of All Time).");

            effaceAffichageConsole();
        }
        quiGagne(plateauBot1, plateauBot2, nomBot1, nomBot2);
    }
}



