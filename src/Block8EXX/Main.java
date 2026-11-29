package Block8EXX;

public class Main {
    public static void main(String[] args) {
        Animal[] animals = {
                new Dog(),
                new Cat(),
                new Dog()
        };

        for (Animal animal : animals) {
            animal.makeSound();
        }
    }
}

