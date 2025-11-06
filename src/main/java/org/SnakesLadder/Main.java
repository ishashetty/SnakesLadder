package org.SnakesLadder;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Map<Integer, CategoryEntity> positionWiseCategory = new HashMap<>();
        List<Player> playerDetails = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of cells...");
        int numCells = sc.nextInt();
        System.out.println("Enter number of snakes...");
        int snakes = sc.nextInt();
        System.out.println("Enter snake positions ....");

        // minimum of two pairs will be considered as snake tail and other as snake head
        for (int c = 1; c <= snakes; c++) {
            int inputA = sc.nextInt();
            int inputB = sc.nextInt();
            int snakeTail = Math.min(inputA, inputB);
            int snakeHead = Math.max(inputA, inputB);
            positionWiseCategory.put(snakeHead, new CategoryEntity(snakeHead, Category.SNAKE, snakeTail));
        }
        System.out.println("Enter number of ladders...");
        int ladders = sc.nextInt();
        System.out.println("Enter ladder positions ....");

        // minimum of two pairs will be considered as ladder start and other as ladder end
        for (int c = 1; c <= ladders; c++) {
            int inputA = sc.nextInt();
            int inputB = sc.nextInt();
            int ladderStart = Math.min(inputA, inputB);
            int ladderEnd = Math.max(inputA, inputB);
            positionWiseCategory.put(ladderStart, new CategoryEntity(ladderStart, Category.LADDER, ladderEnd));
        }

        System.out.println("Enter number of players...");
        int players = sc.nextInt();
        System.out.println("Enter player names ....");
        for (int c = 1; c <= players; c++) {
            String playerName = sc.next();
            playerDetails.add(new Player(playerName));
        }
        System.out.println("Starting game...");

        GameService service = new GameService(playerDetails, numCells, positionWiseCategory, 1);
        service.start();
    }
}