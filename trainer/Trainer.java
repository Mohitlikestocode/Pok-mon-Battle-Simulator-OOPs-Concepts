//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Trainer Package
// Date - 28/09/2025

package trainer;
import pokemon.Pokemon;

public class Trainer {
    private String trainerIdentity;        // The trainer's name
    private Pokemon[] pokemonSquad;        // Array of 6 Pokemon - the dream team!
    private int medalCount;                // Badge count for victories
    
    public Trainer(String trainerIdentity) {
        this.trainerIdentity = trainerIdentity;
        this.pokemonSquad = new Pokemon[6];  // Standard Pokemon team size
        this.medalCount = 0;                 // Starting fresh with no badges
        // New trainer registered - time to catch 'em all!
    }
    
    // Add a Pokemon to a specific slot - strategic positioning matters!
    public void addPokemonToSlot(Pokemon critter, int slotPosition) {
        if (slotPosition >= 0 && slotPosition < 6) {
            pokemonSquad[slotPosition] = critter;
            // Pokemon successfully added to the squad!
        } else {
            // Oops! Invalid slot number - gotta stay within bounds!
            System.out.println("Invalid slot position! Use 0-5.");
        }
    }
    
    // Increment badge count on victory - sweet taste of success!
    public void incrementMedalCount() {
        medalCount++;
        // Another badge earned - getting closer to champion status!
    }
    
    // Decrement on loss - tough luck, but that's how we learn!
    public void decrementMedalCount() {
        medalCount--;
        if (medalCount < -2) {  // Eliminated after 3 losses (-3)
            // Annnddd I think it's true!??? This trainer is struggling...
            System.out.println(trainerIdentity + " has been eliminated from competition!");
        }
    }
    
    // Getters - standard stuff but absolutely necessary
    public String getTrainerIdentity() {
        return trainerIdentity;
    }
    
    public Pokemon[] getPokemonSquad() {
        return pokemonSquad;
    }
    
    public int getMedalCount() {
        return medalCount;
    }
    
    // Setter methods
    public void setTrainerIdentity(String trainerIdentity) {
        this.trainerIdentity = trainerIdentity;
    }
    
    public void setMedalCount(int medalCount) {
        this.medalCount = medalCount;
    }
}