import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.IntStream;

public class StreamExample{
    public static void main(String[] args)
    {
        List<Integer> numberList = new ArrayList<>();
        for(int i=1;i<101;i++)
            numberList.add(i);
        Consumer<Integer> check = t->
        {
            if(t%3==0 && t%5==0)
                System.out.println("Altimetriks");
            else if(t%3==0)
                System.out.println("Alti");
            else if (t%5==0)
                System.out.println("Metriks");
            else
                System.out.println(t);
        };
//        Predicate<Integer> five = f->f%5==0;
//        numberList.stream().filter(three).map(p->"Alti").forEach(p -> System.out.print("Alti "));
//        numberList.stream().filter(five).map(p->"Metriks").forEach(p -> System.out.print("Metriks "));
//        numberList.stream().filter(three.and(five)).map(p->"Altimetriks").forEach(p -> System.out.print("Altimteriks "));
        numberList.forEach(check);
        //System.out.println(numberList.stream().filter(p->p%3==0).limit(3));
        int max = IntStream.rangeClosed(1,500).max().getAsInt();
        double avg = IntStream.rangeClosed(1,500).average().getAsDouble();
        int sum = IntStream.rangeClosed(1,500).sum();
        System.out.println(max+" "+avg+" "+sum);
        IntStream stream = IntStream.of(1, 2, 3, 4, 5);
        stream.forEach(System.out::println);
    }
}
