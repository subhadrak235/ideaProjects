import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Number_4 {
    public static void main(String[] args)
    {
        List<Integer> numberList = new ArrayList<>();
        for(int i=1;i<101;i++)
            numberList.add(i);
        Consumer<Integer> check = t->
        {
            if(t%3==0 && t%5==0)
                System.out.print("Altimetriks \n");
            else if(t%3==0)
                System.out.print("Alti ");
            else if (t%5==0)
                System.out.print("Metriks ");
            else
                System.out.print(t+" ");
        };
       numberList.forEach(check);
    }
}
