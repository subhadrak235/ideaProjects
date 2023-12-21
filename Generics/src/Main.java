record BaseballPlayer(String name, String position) implements Player {}
interface Player{}
public class Main {

    public static void main(String[] args)
    {
        BaseBall b = new BaseBall("Philips");
        BaseBall b1 = new BaseBall("Stakes");
    }
    public static void scoreResult(BaseBall b1, BaseBall b2, int t1, int t2)
    {
        String message = b1.setScore(t1,t2);
        b2.setScore(t2,t1);
        System.out.printf("%s %s %s %n",b1,message,b2);
    }
}
