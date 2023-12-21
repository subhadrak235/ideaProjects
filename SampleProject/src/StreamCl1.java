import java.util.Arrays;
import java.util.List;

public class StreamCl1 {
    public static void main(String[] args)
    {
        List<Integer> numbers = Arrays.asList(1,2,3,4,1, 5, 7, 8,5,6,2,3);
        //numbers.stream().collect(Collectors.toSet()).forEach(System.out::println);
        numbers.stream().distinct().forEach(System.out::println);
    }
}

