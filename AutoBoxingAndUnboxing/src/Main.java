// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Animal> animals = new ArrayList<>();
        animals.add(new Dog("German Bull","Very Big", 23));
        animals.add(new Fish("Sea","Tiny",1));
        animals.add(new Dog("German","Big", 15));
        animals.add(new Fish("Sea Fish","Large",2));
        for(Animal animal:animals)
        {
            doAnimalStuff(animal);
        }
    }
    public static void doAnimalStuff(Animal animal)
    {
        animal.makeNoise();
        animal.move("slow");
    }
}