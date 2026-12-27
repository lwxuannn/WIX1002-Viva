package viva3_Set_A;

public class Person {
    private String name;
    private int age;

    public static final int DEFAULT_AGE = 18;
    private static int personCount = 0;

    public Person() {
        this("Unknown Student", DEFAULT_AGE);
    }

    public Person(String name, int age) {
        this.name = name;
        setAge(age);      // validate before counting
        personCount++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }
        this.age = age;
    }

    public static int getPersonCount() {
        return personCount;
    }

    public boolean compareTo(Person other) {
        if (other == null) {
            return false;
        }
        boolean sameName = (name == null) ? other.name == null : name.equals(other.name);
        return sameName && age == other.age;
    }
}
