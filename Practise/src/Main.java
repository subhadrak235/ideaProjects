import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args)
    {
        List<String> list1 = new ArrayList<>();
        list1.add("Supraja");
        list1.add("Alekya");
        list1.add("Vinodhini");
        if(list1.contains("Alekya"))
            System.out.println("Yes, It is present");
        else
            System.out.println("No,It's not present");
    }
}