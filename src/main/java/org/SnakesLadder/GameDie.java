package org.SnakesLadder;

import java.util.Random;


/**
 * The methods in the class is non-static because there can be more than 1 die
 * */
public class GameDie {
    private Random die;
    private int numFaces;

    public GameDie(int numFaces) {
        this.die = new Random();
        this.numFaces = numFaces;
    }

    public int rollDie() {
        int dieNumber = die.nextInt(numFaces + 1);
        return dieNumber == 0 ? 1 : dieNumber;
    }

    public static void main (String args[]) {
//        GameDie die = new GameDie(6);
//        System.out.println(die.rollDie());
        int i= 0;
        while (++i <= 2) {
            System.out.println(i);
        }
    }
}
