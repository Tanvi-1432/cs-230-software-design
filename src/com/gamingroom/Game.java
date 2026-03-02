package com.gamingroom;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Holds information about a game.
 *
 * Project One update:
 * - Game now inherits common id/name from Entity.
 * - Game contains one or more Teams.
 * - Team names must be unique within a Game.
 */
public class Game extends Entity {

	/**
	 * A list of teams participating in this game.
	 */
	private final List<Team> teams = new ArrayList<>();

	/**
	 * Constructor with an identifier and name.
	 *
	 * @param id unique game identifier
	 * @param name unique game name
	 */
	public Game(long id, String name) {
		super(id, name);
	}

	/**
	 * Adds a team to this game if the team name is not already in use.
	 * Uses Java's Iterator to search existing teams.
	 *
	 * @param id unique team identifier
	 * @param name unique team name
	 * @return existing team if name is in use, otherwise the newly created team
	 */
	public Team addTeam(long id, String name) {
		Iterator<Team> iterator = teams.iterator();
		while (iterator.hasNext()) {
			Team existingTeam = iterator.next();
			if (existingTeam != null && existingTeam.getName() != null
					&& existingTeam.getName().equalsIgnoreCase(name)) {
				return existingTeam;
			}
		}

		Team team = new Team(id, name);
		teams.add(team);
		return team;
	}

	/**
	 * Returns the teams in this game.
	 *
	 * @return list of teams
	 */
	public List<Team> getTeams() {
		return teams;
	}

	@Override
	public String toString() {
		return "Game [id=" + getId() + ", name=" + getName() + "]";
	}
}
