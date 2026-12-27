package viva3_Set_A;

public class PersonTest {
    public static void main(String[] args) {
        System.out.println("=== 1. Creating Person objects ===");
        Person p1 = new Person();
        Person p2 = new Person("Aisyah", 20);
        Person p3 = new Person("Aisyah", 20);
        Person p4 = new Person("Daniel", 22);
        print("p1", p1);
        print("p2", p2);
        print("p3", p3);
        print("p4", p4);

        System.out.println("\n=== 2. Testing valid ages ===");
        testAge(p1, 19);
        testAge(p1, 0);      // boundary value

        System.out.println("\n=== 3. Testing invalid ages ===");
        testAge(p1, -1);     // just below the boundary
        testAge(p4, -25);
        try {
            new Person("Mei Ling", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Constructor rejected -> " + e.getMessage());
        }

        System.out.println("\n=== 4. Comparing students ===");
        compare("p2", p2, "p3", p3);   // same name, same age
        compare("p2", p2, "p4", p4);   // both different
        p3.setAge(21);
        compare("p2", p2, "p3", p3);   // same name, different age
        p3.setAge(20);
        p3.setName("Kumar");
        compare("p2", p2, "p3", p3);   // different name, same age

        System.out.println("\n=== 5. Total number of people ===");
        System.out.println("People created: " + Person.getPersonCount());
    }

    private static void print(String label, Person p) {
        System.out.println(label + ": name = " + p.getName() + ", age = " + p.getAge());
    }

    private static void testAge(Person p, int age) {
        System.out.print("setAge(" + age + ") on " + p.getName() + ": ");
        try {
            p.setAge(age);
            System.out.println("accepted, age is now " + p.getAge());
        } catch (IllegalArgumentException e) {
            System.out.println("rejected (" + e.getMessage() + "), age stays " + p.getAge());
        }
    }

    private static void compare(String a, Person x, String b, Person y) {
        System.out.println(a + " (" + x.getName() + ", " + x.getAge() + ") vs "
                + b + " (" + y.getName() + ", " + y.getAge() + "): " + x.compareTo(y));
    }
}
