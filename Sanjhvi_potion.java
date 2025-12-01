
  /*
* Potion Class
* ---------------
* This class represents a magical potion in our Halloween Potion Lab.
* Each potion has a name, color, and potency.
*
* TODOs:
* - Fill in the attributes/instance variables, constructor, and methods as
directed.
@Sanjhvi 
date oct 28,2025
*/
public class Sanjhvi_potion {


// TODO 1: Declare three instance variables:
// String name
String name = "";
// String color
String color = "";
// int potency
int potency = 0;


// TODO 2: Create a constructor that accepts name, color, and potency
// Use the "this" keyword to assign the parameters to the instance variables.

public Sanjhvi_potion (String name, String color, int potency) 
{
this.name = name;
this.color = color;
this.potency = potency; // starts calm
}

// TODO 3: Create a method called stir()
// This method should increase the potion's potency by 1
// and print a message such as:
// "Healing Draught has been stirred! Its potency is now 3."

public void stir() {
potency++;
System.out.println(name+ "has been stirred!. It's potency is now" + potency);
}



// TODO 4: Create a method called describe()
// This method should print something like:
// "Potion: Healing Draught (green), Potency: 3"

public void describe() {
System.out.println("Potion: " + name +  "(" + color + "), Potency : " + potency );
}



// TODO 5: Create a method called brewSpell()
// If potency >= 5, print "<name> sparkles with power!"
// Otherwise, print "<name> bubbles quietly... needs more stirring."

public void brewSpell(){
    if (potency >= 5){
System.out.println(name + "sparkles with power");
    } else {
    System.out.println(name + "bubbles quietly....needs more stirring");
    
    }
}


}
