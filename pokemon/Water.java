//Name - Sai Mohit Kotta
//Roll No - 2410110287
//Graded lab - 1
// Simple Pokémon Battle Simulator - Water Type Abstract Class
// Date - 28/09/2025

package pokemon;

// Water type abstract class - cool and collected 💧
public abstract class Water extends Pokemon {
    public Water(String creatureName, int lifePoints) {
        super(creatureName, lifePoints);
        // Splash! Water Pokemon ready for battle!
    }
    
    @Override
    public String getType() {
        return "Water";
    }
}