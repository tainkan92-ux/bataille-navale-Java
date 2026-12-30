import java.util.Scanner;

public class DifferentsMenuBatailleNavale {
    public static void menuDeLaBatailleNavale(){
        int choiMenu = 0;
        int taillePlateau = 10;
        Scanner sc = new Scanner(System.in);

        System.out.println("Vous allez jouer à la bataille navalle classique !\n" +
                           "Appuyer sur 1 pour jouer contre un bot\n" +
                           "Appuyer sur 2 pour jouer contre un autre joueur\n" +
                            "Appuyer sur 3 pour faire un Bot contre Bot");

        System.out.print("Votre choix : ");
        choiMenu = sc.nextInt();
        switch (choiMenu) {
            case 1 :
                String pseudoBot = menuChoixDifficulteBot();
                MethodesBatailleNavale.batailleNavalleJcBot(pseudoBot);
                break;

            case 2 :
                MethodesBatailleNavale.batailleNavalleJcJ();
                break;

            case 3 :
                    String pseudoBot1 = menuChoixDifficulteBot();
                    String pseudoBot2 = menuChoixDifficulteBot();
                    MethodesBatailleNavale.batailleNavalleBotcBot(pseudoBot1,pseudoBot2);
                break;
            }

        System.out.println("Merci d'avoir joué !");
    }

    public static String menuChoixDifficulteBot(){
        int choixBot;
        String pseudoBot = "";
        Scanner sc = new Scanner (System.in);
        do {
            System.out.println("Choississez la difficulté du bot :\n"+
                                "1. Normal\n"+
                                "2. Difficile\n"+
                                "3. Cauchemar");
            choixBot = sc.nextInt();
        }while (choixBot < 1 || choixBot > 3);

        switch (choixBot){
            case 1 :
                pseudoBot = "Jack Sparrow";
                System.out.println("Vous allez affronter : " + pseudoBot);
                break;

            case 2 :
                pseudoBot = "Monkey D. Luffy";
                System.out.println("Vous allez affronter : " + pseudoBot);
                break;

            case 3 :
                pseudoBot = "John D. Lakaka";
                System.out.println("Vous allez affronter : " + pseudoBot);
                break;
        }

        return pseudoBot;
    }
}

