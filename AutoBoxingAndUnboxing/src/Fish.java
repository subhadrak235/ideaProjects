public class Fish extends Animal{


    public Fish(String type, String size, double weight) {
        super(type, size, weight);
    }

    @Override
    public void move(String speed) {
    if(speed ==" Slow")
        System.out.println(type+ " is Lazy");
    else System.out.println(type+ " is very Active");
    }

    @Override
    public void makeNoise() {
    System.out.println(type+ " is Swimming and making noise");
    }
}
