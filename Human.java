public class Human {
    // Data members
    private String name;
    private int age;
    private Boolean sleep;
    private String hairColor;
    private String mood;
    private int bankBalance;
    
    // Basic constructor
    public Human(String name, int age, Boolean sleep, String hairColor, String mood, int bankBalance) {
        this.name = name;
        this.age = age;
        this.sleep = sleep;
        this.hairColor = hairColor;
        this.mood = mood;
        this.bankBalance = bankBalance;
    }
    
    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Boolean getSleep(){
        return sleep;
    }

    public String getHairColor(){
        return hairColor;
    }

    public String getmood(){
        return mood;
    }

    public int bankBalance(){
        return bankBalance;
    }
    
    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = (age > 0) ? age : 1; // Ensure the age is positive
    }

    public void setSleep(Boolean sleep) {
        this.sleep = sleep;
    }

    public void setHairColor(String hairColor) {
        this.hairColor = hairColor;
    }
    
    public void setmood(String mood) {
        this.mood = mood;
    }

    public void setbankBalance(int bankBalance) {
        this.bankBalance = bankBalance;
    }

    // Custom method
    public void talk(String message) {
        System.out.println(name + " says: " + message);
        if (sleep == true) {
            System.out.println("person is sleeping");
        } else {
            System.out.println("person is awake");
        }
        System.out.println("persons hair is " + hairColor);
        System.out.println("person is feeling " + mood);
        System.out.println("person has $" + bankBalance + " in their bank account");
    }
}
