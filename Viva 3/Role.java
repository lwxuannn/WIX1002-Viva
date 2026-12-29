package viva3_Set_A;

// Blueprint for a game character
public class Role {

    // private: only this class can access them directly
    private String name;
    private int age;
    private String race;
    private int mana;

    // No-argument constructor
    public Role() 
    {
        name = "";
        age = 0;
        race = "";
        mana = 0;
    }

    // Values given: store them ("this" means this object's variable)
    public Role(String name, int age, String race, int mana) {
        this.name = name;
        this.age = age;
        this.race = race;
        this.mana = mana;
    }

    // Getters: return a value
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getRace() {
        return race;
    }

    public int getMana() {
        return mana;
    }

    // Setters: change a value
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    // Show what this role is doing
    public void performAction() {
        System.out.println(name + " the " + race + " is performing an action.");
    }
}
