// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Human {
        String name;
        int age;
        double heightInInches;
        String eyeColor;

    public Human(String name, int age, double heightInInches, String eyeColor) {
        this.name = name;
        this.age = age;
        this.heightInInches = heightInInches;
        this.eyeColor = eyeColor;
    }

    public void speak() {
            System.out.println("Hello, My name is "+ name);
            System.out.println("I am "+ heightInInches +" inches tall");
            System.out.println("I am "+ age + " years old");
            System.out.println("My eye color is "+ eyeColor);
            System.out.println("----------------------------------");
        }

        public void eat(){
            System.out.println("Eating...");
        }
        public void walk()
        {
            System.out.println("Waling...");
        }
        public void work()
        {
            System.out.println("Working...");
        }
    }