//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Pokemon Base Class
// Date - 28/09/2025

package pokemon;

// Abstract base class for all Pokemon - this is where it all begins!
public abstract class Pokemon {
    private String creatureName;  // Every Pokemon needs a name, right?
    private int lifePoints;       // Health points - gotta stay alive!
    
    // Constructor - because every Pokemon deserves proper initialization
    public Pokemon(String creatureName, int lifePoints) {
        this.creatureName = creatureName;
        this.lifePoints = lifePoints;
        // Whew! Another Pokemon brought to life!
    }
    
    // Abstract method - each type will implement this differently
    public abstract String getType();
    
    // Getters and setters - basic but essential stuff
    public String getCreatureName() {
        return creatureName;
    }
    
    public void setCreatureName(String creatureName) {
        this.creatureName = creatureName;
    }
    
    public int getLifePoints() {
        return lifePoints;
    }
    
    public void setLifePoints(int lifePoints) {
        this.lifePoints = lifePoints;
        // Hope this Pokemon doesn't faint!
    }
}