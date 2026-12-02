public class Human {
    // Data members
    private String name;
    private int age;
    private String sleep;
    private String hairColor;
    private String mood;
    
    // Basic constructor
    public Human(String name, int age, String sleep, String hairColor, String mood) {
        this.name = name;
        this.age = age;
        this.sleep = sleep;
        this.eat = hairColor;
        this.mood = mood;
    }
    
    // Getter methods
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSleep(){
        return sleep;
    }

    public String getHairColor(){
        return hairColor;
    }

    public String getmood(){
        return mood;
    }
    
    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = (age > 0) ? age : 1; // Ensure the age is positive
    }

    public void setSleep(String sleep) {
        this.sleep = sleep;
    }

    public void setHairColor(String hairColor) {
        this.hairColor = hairColor;
    }
    
    public void setmood(String mood) {
        this.mood = mood;
    }

    // Custom method
    public void talk(String message) {
        System.out.println(name + " says: " + message);
        System.out.println("person is " + sleep);
        System.out.println("persons hair is " + hairColor);
        System.out.println("person is feeling " + mood);
    }
}

