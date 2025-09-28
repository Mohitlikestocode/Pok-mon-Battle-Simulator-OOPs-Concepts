//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Oak Package
// Date - 28/09/2025

package oak;
import trainer.Trainer;
import pokemon.*;

public class OakJournal {
    private Trainer[] competitorArray;  // Array to hold all trainers
    
    public OakJournal(int maxTrainers) {
        competitorArray = new Trainer[maxTrainers];
        // Professor Oak's journal initialized - ready to document battles!
    }
    
    // Main battle simulation method - this is where the magic happens!
    public void runShowdown(Trainer combatant1, Trainer combatant2) {
        System.out.println("\n========================================");
        System.out.println("Showdown: " + combatant1.getTrainerIdentity() + " vs. " + combatant2.getTrainerIdentity());
        System.out.println("========================================");
        
        int firstTrainerWins = 0;
        int secondTrainerWins = 0;
        
        // Battle through all 6 slots - epic showdown incoming!
        for (int battleRound = 0; battleRound < 6; battleRound++) {
            Pokemon fighter1 = combatant1.getPokemonSquad()[battleRound];
            Pokemon fighter2 = combatant2.getPokemonSquad()[battleRound];
            
            System.out.print("Round " + (battleRound + 1) + " (" + fighter1.getCreatureName() 
                           + " vs. " + fighter2.getCreatureName() + "): ");
            
            String roundResult = determineRoundWinner(fighter1, fighter2);
            
            if (roundResult.equals("Fighter1")) {
                firstTrainerWins++;
                System.out.println("Winner is " + combatant1.getTrainerIdentity() + "!");
            } else if (roundResult.equals("Fighter2")) {
                secondTrainerWins++;
                System.out.println("Winner is " + combatant2.getTrainerIdentity() + "!");
            } else {
                System.out.println("It's a draw!");
                // Close battles make for exciting spectacles!
            }
        }
        
        // Determine overall showdown winner - moment of truth!
        System.out.println("----------------------------------------");
        if (firstTrainerWins > secondTrainerWins) {
            System.out.println("Final Winner: " + combatant1.getTrainerIdentity());
            combatant1.incrementMedalCount();
            combatant2.decrementMedalCount();
            // Victory celebration time!
        } else if (secondTrainerWins > firstTrainerWins) {
            System.out.println("Final Winner: " + combatant2.getTrainerIdentity());
            combatant2.incrementMedalCount();
            combatant1.decrementMedalCount();
        } else {
            System.out.println("Final Result: It's a draw!");
            // Annnddd I think it's true!??? Perfectly balanced battles are rare!
        }
        System.out.println("========================================\n");
    }
    
    // Determine individual round winner based on type advantages and health
    private String determineRoundWinner(Pokemon creature1, Pokemon creature2) {
        String type1 = creature1.getType();
        String type2 = creature2.getType();
        
        // Check type advantages - rock paper scissors Pokemon style!
        if (hasTypeAdvantage(type1, type2)) {
            return "Fighter1";  // Type advantage = automatic win!
        } else if (hasTypeAdvantage(type2, type1)) {
            return "Fighter2";
        } else {
            // No type advantage - health determines the winner!
            if (creature1.getLifePoints() > creature2.getLifePoints()) {
                return "Fighter1";
            } else if (creature2.getLifePoints() > creature1.getLifePoints()) {
                return "Fighter2";
            } else {
                return "Draw";  // Equal health = stalemate!
            }
        }
    }
    
    // Check if type1 has advantage over type2 - the classic triangle!
    private boolean hasTypeAdvantage(String attackingType, String defendingType) {
        // Fire > Grass, Grass > Water, Water > Fire - simple but effective!
        if (attackingType.equals("Fire") && defendingType.equals("Grass")) {
            return true;  // Fire burns grass - nature's way!
        } else if (attackingType.equals("Grass") && defendingType.equals("Water")) {
            return true;  // Grass absorbs water - makes perfect sense!
        } else if (attackingType.equals("Water") && defendingType.equals("Fire")) {
            return true;  // Water extinguishes fire - elementary logic!
        }
        return false;  // No advantage found
    }
    
    // Getters and setters - keeping everything accessible
    public Trainer[] getCompetitorArray() {
        return competitorArray;
    }
    
    public void setCompetitorArray(Trainer[] competitorArray) {
        this.competitorArray = competitorArray;
    }
    
    // MAIN METHOD - The heart of our Pokemon universe!
    public static void main(String[] args) {
        // Initialize the journal - Professor Oak would be proud!
        OakJournal pokemonBattleLog = new OakJournal(10);
        
        System.out.println("=== POKEMON BATTLE SIMULATOR INITIALIZED ===");
        System.out.println("Welcome to the world of Pokemon battles!");
        
        // Create trainers with unique identities
        Trainer ashKetchum = new Trainer("Ash Ketchum");
        Trainer garyOak = new Trainer("Gary Oak");
        
        // Initialize Ash's dream team - carefully chosen squad!
        ashKetchum.addPokemonToSlot(new Charmander("Flame", 85, 25), 0);
        ashKetchum.addPokemonToSlot(new Squirtle("Splash", 90, 22), 1);
        ashKetchum.addPokemonToSlot(new Bulbasaur("Verdant", 88, 24), 2);
        ashKetchum.addPokemonToSlot(new Pikachu("Sparky", 95, 30), 3);
        ashKetchum.addPokemonToSlot(new Vulpix("Blaze", 82, 26), 4);
        ashKetchum.addPokemonToSlot(new Psyduck("Quacker", 75, 20), 5);
        
        // Gary's competitive team - rival's always got good Pokemon!
        garyOak.addPokemonToSlot(new Bulbasaur("Forest", 87, 23), 0);
        garyOak.addPokemonToSlot(new Charmander("Inferno", 86, 27), 1);
        garyOak.addPokemonToSlot(new Squirtle("Tide", 91, 21), 2);
        garyOak.addPokemonToSlot(new Greninja("Shadow", 89, 28), 3);
        garyOak.addPokemonToSlot(new Chikorita("Leaf", 84, 22), 4);
        garyOak.addPokemonToSlot(new Vulpix("Ember", 83, 25), 5);
        
        // Simple switch case for battle management - keeping it organized!
        int battleChoice = 1;  // Hardcoded for demonstration
        
        switch (battleChoice) {
            case 1:
                // Classic rivalry battle - Ash vs Gary!
                System.out.println("Initiating legendary rivalry battle...");
                pokemonBattleLog.runShowdown(ashKetchum, garyOak);
                // Annnddd I think it's true!??? These battles never get old!
                break;
                
            case 2:
                // Could add more battle scenarios here
                System.out.println("Additional battle modes coming soon!");
                break;
                
            default:
                System.out.println("Invalid battle choice - sticking to classic showdown!");
                pokemonBattleLog.runShowdown(ashKetchum, garyOak);
                break;
        }
        
        // Display final trainer statistics
        System.out.println("=== FINAL TRAINER STATS ===");
        System.out.println(ashKetchum.getTrainerIdentity() + " - Badge Count: " + ashKetchum.getMedalCount());
        System.out.println(garyOak.getTrainerIdentity() + " - Badge Count: " + garyOak.getMedalCount());
        
        // Create additional trainers for variety - more battles ahead!
        Trainer mistyWaterflower = new Trainer("Misty Waterflower");
        
        // Misty's water-specialized team - she's the water gym leader after all!
        mistyWaterflower.addPokemonToSlot(new Squirtle("Aqua", 92, 23), 0);
        mistyWaterflower.addPokemonToSlot(new Psyduck("Dizzy", 78, 19), 1);
        mistyWaterflower.addPokemonToSlot(new Greninja("Swift", 90, 29), 2);
        mistyWaterflower.addPokemonToSlot(new Charmander("Heat", 85, 25), 3);
        mistyWaterflower.addPokemonToSlot(new Bulbasaur("Nature", 87, 24), 4);
        mistyWaterflower.addPokemonToSlot(new Pikachu("Thunder", 94, 31), 5);
        
        // Another exciting matchup - variety keeps things interesting!
        System.out.println("Bonus Round - New challenger approaches!");
        pokemonBattleLog.runShowdown(ashKetchum, mistyWaterflower);
        
        System.out.println("\n=== SIMULATION COMPLETE ===");
        System.out.println("Thanks for watching these epic Pokemon battles!");
        System.out.println("Remember: It's not about winning or losing, it's about the bonds with your Pokemon!");
        // Annnddd I think it's true!??? Pokemon is all about friendship and adventure!
    }
}