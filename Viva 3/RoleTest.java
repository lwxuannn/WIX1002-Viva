package viva3_Set_A;

// Tests the Role class
public class RoleTest {

    public static void main(String[] args) {
        // role1 uses default values, role2 and role3 use our own values
        Role role1 = new Role();
        Role role2 = new Role("Arthur", 25, "Human", 150);
        Role role3 = new Role("Luna", 120, "Elf", 300);

        System.out.println("=== Before using setters ===");
        printRole(role1);
        printRole(role2);
        printRole(role3);

        // Change some values using setters
        role1.setName("Grom");
        role1.setRace("Orc");
        role2.setMana(200);
        role3.setAge(121);

        System.out.println();
        System.out.println("=== After using setters ===");
        // Put all roles in an array so we can loop through them
        Role[] roles = {role1, role2, role3};
        for (Role role : roles) {
            role.performAction();
            printRole(role);
        }
    }

    // Print all details of one role (saves repeating code)
    private static void printRole(Role role) {
        System.out.println("Name: " + role.getName()
                + ", Age: " + role.getAge()
                + ", Race: " + role.getRace()
                + ", Mana: " + role.getMana());
    }
}
