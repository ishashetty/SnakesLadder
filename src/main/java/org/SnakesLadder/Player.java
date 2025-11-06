package org.SnakesLadder;

import java.util.UUID;

public class Player {
    private final String name;
    private int position = 1;
    private String id;

    public Player (String name) {
        this.name = name;
        this.id = UUID.randomUUID().toString();
    }

    public void setPosition (int position) {
        this.position = position;
    }

    public int getPosition () {
        return this.position;
    }

    public String getName () {
        return this.name;
    }
}
