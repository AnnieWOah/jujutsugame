package lenawoah;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // start of the character selector conditional loop & the game initializer
        Player player1 = null;
        int y = 2;
        int x = 2;
        Enemy enemy1 = new Enemy(100, 100, 1, 3, 4);
        boolean endChrctrSlct = false;

        while (!endChrctrSlct) {
            System.out.println("Select a character");
            String character = scanner.next();
            switch (character) {
                case "Gojo", "gojo", "g", "G" -> {
                    player1 = new Player("gojo", 100, 400, 1, x, y);
                    endChrctrSlct = true;
                    break;
                }
                case "Yuji", "yuji", "y", "Y" -> {
                    player1 = new Player("yuji", 150, 100, 1, x, y);
                    endChrctrSlct = true;
                    break;
                }
                default -> {
                    System.out.println("Invalid character.");
                    break;
                }
            }
        }

        // end of the character select loop & start of the turn loop
//
        while (true) {

            if(player1.hp <= 0 || enemy1.hp <=0){System.exit(0);}                      // player and enemy health displayer & game ender if either are 0

            boolean endPlayerTurn = false;                  // start of the player action menu loop
            int playerEnergy = 3;                           // behold, the player energy system
            boolean playerBlocking = false;
            while (!endPlayerTurn) {
                uiDump(player1.hp, player1.ce, enemy1.hp, enemy1.ce);                        // player and enemy health displayer
                if(playerEnergy <= 1){endPlayerTurn = true;}
                if(!playerBlocking){player1.dfns = 1;}
                if(player1.hp <= 0 || enemy1.hp <=0){System.exit(0);}
                System.out.println("Player turn");
                String action = scanner.next();
                switch (action) {
                    case "Melee", "melee", "m", "M" -> {
                        Player.meleeAttack(enemy1, 10, enemy1.dfns);
                        playerEnergy--;
                        break;
                    }
                    case "Block", "block", "b", "B" -> {
                        Player.block(player1);
                        playerEnergy--;
                        playerBlocking = true;
                        break;
                    }
                    case "w" -> y = Space.space("w", x, y)[1];
                    case "a" -> x = Space.space("a", x, y)[0];
                    case "s" -> y = Space.space("s", x, y)[1];
                    case "d" -> x = Space.space("d", x, y)[0];
                    default -> {
                        System.out.println("Invalid action.");
                        break;
                    }
                }
            }                                               // end of the player action menu loop


            uiDump(player1.hp, player1.ce, enemy1.hp, enemy1.ce);                        // player and enemy health displayer & game ender if either are 0

            boolean endEnemyTurn = false;                   // start of the enemy action menu loop -- REMOVE THIS
            if(player1.hp <= 0 || enemy1.hp <=0){System.exit(0);}
            while (!endEnemyTurn) {
                System.out.println("Enemy turn");
                String enemyAction = scanner.next();
                switch (enemyAction) {
                    case "Melee", "melee", "m", "M" -> {
                        Enemy.meleeAttack(player1, 10, player1.dfns);
                        endEnemyTurn = true;
                        break;
                    }
                    case "Block", "block", "b", "B" -> {
                        Enemy.block(enemy1);
                        endEnemyTurn = true;
                        break;
                    }
                    default -> {
                        System.out.println("invalid move by the enemy");
                        break;
                    }
                }

            }
        }
    }
    public static void uiDump(float playerHp,float playerCe,float enemyHp, float enemyCe){
        System.out.println("P1: " + playerHp + " || " + playerCe);
        System.out.println("E1: " + enemyHp + " || " + enemyCe);
    }
}