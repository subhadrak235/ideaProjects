import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


public class Number_5 {
    public static void main(String[] args) {
        List<Integer> sample = Arrays.asList(12, 23, 23, 34, 45, 45, 45, 45, 57, 67, 89);
         Set<Integer> sample1;
        sample1 = sample.stream().sorted().collect(Collectors.toCollection(LinkedHashSet::new));
        System.out.println(sample1);

    }
}