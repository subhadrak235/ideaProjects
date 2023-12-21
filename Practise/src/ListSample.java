import java.util.ArrayList;
import java.util.List;

public class ListSample {
    public static void main(String[] args)
    {
        List<String> list1 = new ArrayList<>();
        list1.add("Supraja");
        list1.add("Alekya");
        list1.add("Vinodhini");
//        Iterator it = list1.iterator();
//        int c = 0;
//        while (it.hasNext())
//        {
//            String name= (String) it.next();
//            if(name.equals("Alekya")) {
//                c++;
//                break;
//            }
//        }
//        if(c==1)
//            System.out.println("Yes, It is present");
//        else
//            System.out.println("No, It is not present");
//        if(list1.contains("Alekhya"))
//            System.out.println("Yes");
//        else
//            System.out.println("No,It's not");
        //boolean check = false;
        for(String name: list1)
        {
            if(name.equals("Alekya")) {
                System.out.println("Yes,it is present");
                return;
            }
        }
        System.out.println("No");
    }
}
