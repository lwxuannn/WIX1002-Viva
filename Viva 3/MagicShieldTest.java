package viva3_Set_A;

public class MagicShieldTest 
{
    public static void main(String[] args) 
    {
        // Create MagicShield objects using both constructors
        MagicShield shield1 = new MagicShield();
        MagicShield shield2 = new MagicShield(2.0, 5.0, "Fire");
        MagicShield shield3 = new MagicShield(3.0, 4.0, "Ice");

        // Display information of all shields
        System.out.println("=== Magic Shield Information ===");
        System.out.println(shield1);
        System.out.println(shield2);
        System.out.println(shield3);

        // Test valid setter values
        System.out.println("\n=== Test Valid Setters ===");

        shield1.setRadius(2.0);
        shield1.setThickness(6.0);
        shield1.setElementType("Light");

        System.out.println("Updated Shield 1:");
        System.out.println(shield1);

        // Test invalid radius value
        System.out.println("\n=== Test Invalid Setters ===");

        try 
        {
            shield1.setRadius(-2.0);
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("Invalid radius: " + e.getMessage());
        }

        // Test invalid thickness value
        try 
        {
            shield1.setThickness(-5.0);
        } 
        catch (IllegalArgumentException e) 
        {
            System.out.println("Invalid thickness: " + e.getMessage());
        }

        // Test null and empty element types
        System.out.println("\n=== Test Edge Cases ===");

        shield1.setElementType(null);
        System.out.println("Null element type: " + shield1.getElementType());

        shield1.setElementType("");
        System.out.println("Empty element type: " + shield1.getElementType());

        // Test defense power and mana cost calculations
        System.out.println("\n=== Shield Calculations ===");

        System.out.println("Defense Power: " + shield2.calculateDefensePower());

        System.out.println("Mana Cost: " + shield2.calculateManaCost());

        // Test static methods
        System.out.println("\n=== Static Methods ===");

        System.out.println("Is size 5 valid? " + MagicShield.isValidSize(5));

        System.out.println("Is size -2 valid? " + MagicShield.isValidSize(-2));

        System.out.println("Static Defense Power: " + MagicShield.calculateDefensePower(2.0, 5.0, "Fire"));

        System.out.println("Static Mana Cost: " + MagicShield.calculateManaCost(2.0, 5.0));

        // Display total number of shields created
        System.out.println("\n=== Total Shields Created ===");

        System.out.println("Total Shields: " + MagicShield.getShieldCount());
    }
}
