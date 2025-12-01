
public class Sanjhvi_potionLab{
public static void main(String[] args) {
// Create objects
        Sanjhvi_potion healing = new Sanjhvi_potion ("Healing Draught","pink", 5);
        Sanjhvi_potion hokusPokus = new Sanjhvi_potion ("Hokus", "light green", 4);
        Sanjhvi_potion santa = new Sanjhvi_potion ("Santa Claus","red", 2);

        healing.describe();
        hokusPokus.describe();
        santa.describe();

        healing.stir();
        hokusPokus.stir();
        santa.stir();

        healing.brewSpell();
        hokusPokus.brewSpell();
        santa.brewSpell();

}
}


