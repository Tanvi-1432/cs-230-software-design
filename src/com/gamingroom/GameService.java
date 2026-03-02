package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * A singleton service for the game engine.
 *
 * Singleton pattern (purpose in this app):
 * - Ensures only one GameService exists in memory.
 * - Keeps one shared list of all active games and shared ID counters.
 *
 * Iterator pattern (purpose in this app):
 * - Searches through existing collections (games, teams, players) to find matches.
 * - Prevents duplicate names when creating games, teams, and players.
 */
public class GameService {

    /**
     * A list of the active games.
     */
    private static final List<Game> games = new ArrayList<>();

    /*
     * Holds the next identifiers.
     */
    private static long nextGameId = 1;
    private static long nextTeamId = 1;
    private static long nextPlayerId = 1;

    /*
     * Singleton instance of the service.
     */
    private static GameService instance;

    /*
     * Private constructor prevents external instantiation.
     */
    private GameService() {
    }

    /**
     * Returns the single instance of GameService.
     *
     * @return the singleton GameService
     */
    public static GameService getInstance() {
        if (instance == null) {
            instance = new GameService();
        }
        return instance;
    }

    /**
     * Adds a game if the game name is not already in use.
     * Uses Java's Iterator to search existing games.
     *
     * @param name unique name of the game
     * @return existing game if name is in use, otherwise the newly created game
     */
    public Game addGame(String name) {

        Iterator<Game> iterator = games.iterator();
        while (iterator.hasNext()) {
            Game existingGame = iterator.next();
            if (existingGame != null && existingGame.getName() != null
                    && existingGame.getName().equalsIgnoreCase(name)) {
                return existingGame;
            }
        }

        Game game = new Game(nextGameId++, name);
        games.add(game);
        return game;
    }

    /**
     * Adds a team to the provided game if the team name is not already in use.
     * The uniqueness check is handled inside Game.addTeam using an iterator.
     *
     * @param game the game to add the team to
     * @param teamName unique team name
     * @return existing team if name is in use, otherwise the newly created team
     */
    public Team addTeam(Game game, String teamName) {
        if (game == null) {
            return null;
        }
        return game.addTeam(nextTeamId++, teamName);
    }

    /**
     * Adds a player to the provided team if the player name is not already in use.
     * The uniqueness check is handled inside Team.addPlayer using an iterator.
     *
     * @param team the team to add the player to
     * @param playerName unique player name
     * @return existing player if name is in use, otherwise the newly created player
     */
    public Player addPlayer(Team team, String playerName) {
        if (team == null) {
            return null;
        }
        return team.addPlayer(nextPlayerId++, playerName);
    }

    /**
     * Returns the game instance with the specified id.
     *
     * @param id unique identifier of game to search for
     * @return requested game instance, or null if not found
     */
    public Game getGame(long id) {
        Iterator<Game> iterator = games.iterator();
        while (iterator.hasNext()) {
            Game existingGame = iterator.next();
            if (existingGame != null && existingGame.getId() == id) {
                return existingGame;
            }
        }
        return null;
    }

    /**
     * Returns the game instance with the specified name.
     *
     * @param name unique name of game to search for
     * @return requested game instance, or null if not found
     */
    public Game getGame(String name) {
        Iterator<Game> iterator = games.iterator();
        while (iterator.hasNext()) {
            Game existingGame = iterator.next();
            if (existingGame != null && existingGame.getName() != null
                    && existingGame.getName().equalsIgnoreCase(name)) {
                return existingGame;
            }
        }
        return null;
    }

    /**
     * Returns the game instance at the specified index.
     * Package scope for testing purposes.
     */
    Game getGame(int index) {
        return games.get(index);
    }

    /**
     * Returns the number of games currently active.
     *
     * @return number of games
     */
    public int getGameCount() {
        return games.size();
    }
}
