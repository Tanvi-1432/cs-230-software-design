package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Represents a Team in a game.
 *
 * Project One update:
 * - Team now inherits common id/name from Entity.
 * - Team contains one or more Players.
 * - Player names must be unique within a Team.
 */
public class Team extends Entity {

    /**
     * A list of players on this team.
     */
    private final List<Player> players = new ArrayList<>();

    /**
     * Constructor with an identifier and name.
     *
     * @param id unique team identifier
     * @param name unique team name
     */
    public Team(long id, String name) {
        super(id, name);
    }

    /**
     * Adds a player to this team if the player name is not already in use.
     * Uses Java's Iterator to search existing players.
     *
     * @param id unique player identifier
     * @param name unique player name
     * @return existing player if name is in use, otherwise the newly created player
     */
    public Player addPlayer(long id, String name) {
        Iterator<Player> iterator = players.iterator();
        while (iterator.hasNext()) {
            Player existingPlayer = iterator.next();
            if (existingPlayer != null && existingPlayer.getName() != null
                    && existingPlayer.getName().equalsIgnoreCase(name)) {
                return existingPlayer;
            }
        }

        Player player = new Player(id, name);
        players.add(player);
        return player;
    }

    /**
     * Returns the players on this team.
     *
     * @return list of players
     */
    public List<Player> getPlayers() {
        return players;
    }

    @Override
    public String toString() {
        return "Team [id=" + getId() + ", name=" + getName() + "]";
    }
}
