import java.util.List;

/**
 * Module 04: Inheritance, Runtime Polymorphism (Dynamic Dispatch), and Overriding vs Hiding.
 */
public class InheritanceAndPolymorphism {
    static class Animal {
        final String name;
        Animal(String name) { this.name = name; }

        String speak() { return "..."; }
        static String category() { return "Generic Animal"; } // static -> HIDDEN, not overridden!
    }

    static class Dog extends Animal {
        Dog(String name) { super(name); }

        @Override
        String speak() { return name + " says: Woof!"; }

        static String category() { return "Canine"; }
        void fetch() { System.out.println(name + " fetches the ball!"); }
    }

    static class Cat extends Animal {
        Cat(String name) { super(name); }

        @Override
        String speak() { return name + " says: Meow!"; }

        static String category() { return "Feline"; }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Runtime Polymorphism (Dynamic Dispatch) ===");
        List<Animal> pets = List.of(new Dog("Bruno"), new Cat("Mimi"), new Animal("Mystery"));
        for (Animal pet : pets) {
            // Calls Dog.speak() / Cat.speak() at runtime based on actual object!
            System.out.println(pet.speak());

            // Pattern matching for instanceof (Java 16+)
            if (pet instanceof Dog dog) {
                dog.fetch();
            }
        }

        System.out.println("\n=== 2. Static Method Hiding (NOT Polymorphic!) ===");
        Animal ref = new Dog("Rex");
        System.out.println("ref.speak()    -> " + ref.speak());      // Dog.speak() (dynamic)
        System.out.println("ref.category() -> " + Animal.category()); // bound to reference type!
        System.out.println("Dog.category() -> " + Dog.category());
    }
}
