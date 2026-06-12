package testCases;

class Animal {
    void sound() { System.out.println("Animal makes a sound"); }
}

class Dog extends Animal {
    void sound() { System.out.println("Bark!"); }
}

public class Main {
    public static void barkTest(Animal a) {
        a.sound();
    }

    public static void main(String[] args) {
        Animal myDog = new Dog();
        barkTest(myDog); // Passing child class object to parent parameter
    }
}