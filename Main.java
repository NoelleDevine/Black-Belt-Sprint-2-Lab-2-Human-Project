public class Main {
    public static void main(String[] args) {
        // Create a new Human instance
        Human person = new Human("Ryan", 14, true, "brunette", "happy", 883);

        // Using the getter methods
        System.out.println("Name: " + person.getName() + ", Age: " + person.getAge());

        // Using the setter methods
        person.setName("Ryan");
        person.setAge(14);

        // Invoking the custom method
        person.talk("Hi I am Ryan");
    }
}
