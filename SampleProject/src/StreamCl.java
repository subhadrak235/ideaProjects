import java.util.Arrays;
import java.util.List;

public class StreamCl {
    public static void main(String[] args)
    {
        List<String> names = Arrays.asList("Spring","Kafka","RESTAPI","SQL","Java");
        names.stream().filter(p -> p.length()>4).forEach(System.out::println);
        long num = names.stream().filter(p -> p.length()>4).count();
        System.out.println(num);
    }
}
