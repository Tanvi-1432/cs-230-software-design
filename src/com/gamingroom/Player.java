package com.gamingroom;

/**
 * Represents a Player in the game.
 *
 * Project One update:
 * - Player now inherits common id/name from Entity.
 */
public class Player extends Entity {

    /**
     * Constructor with an identifier and name.
     *
     * @param id unique player identifier
     * @param name unique player name
     */
    public Player(long id, String name) {
        super(id, name);
    }

    @Override
    public String toString() {
        return "Player [id=" + getId() + ", name=" + getName() + "]";
    }
}
