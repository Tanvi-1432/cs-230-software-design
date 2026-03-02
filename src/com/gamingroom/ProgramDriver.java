package com.gamingroom;

/**
 * Application start-up program
 * Demonstrates the creation of a game, teams, and players using the GameService singleton.
 */
public class ProgramDriver {
    
    /**
     * The one-and-only main() method
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        
        // Obtain reference to the singleton instance
        GameService service = GameService.getInstance();
        
        System.out.println("\nAbout to test initializing game data...");
        
        // Create a game
        Game game = service.addGame("Draw It or Lose It");
        System.out.println(game);
        
        // Add teams to the game
        Team team1 = service.addTeam(game, "Team Alpha");
        Team team2 = service.addTeam(game, "Team Beta");
        System.out.println(team1);
        System.out.println(team2);
        
        // Add players to teams
        Player p1 = service.addPlayer(team1, "Aaron");
        Player p2 = service.addPlayer(team1, "Nate");
        Player p3 = service.addPlayer(team2, "Charlie");
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }
}
