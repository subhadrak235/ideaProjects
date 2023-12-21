import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main
{
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(List.of("alpha", "beta", "gama", "rays"));
        for (String s : list) {
            System.out.print(s + " ");
        }
        System.out.println("\n" + "----------");
        list.forEach((var str) -> System.out.print(str + " "));
        System.out.println("\n" + "-------------");
        String prefix = "Naatooo";
        list.forEach((var str) ->
        {
            char first = str.charAt(0);
            System.out.println(prefix + " " + str + " means " + first);
        });
        int result = calculator((var a, var b) -> a + b, 5, 2);
        var result2 = calculator((a, b) -> a / b, 10.0,4.0);
        var result3 = calculator((a, b) -> a.toUpperCase() + " " + b.toUpperCase(), "Ralph", "Ran");
        var coords = Arrays.asList(new Double[]{47.160,56.123},new Double[]{23.1234,34.5432},new Double[]{35.1556,67.123});
        coords.forEach(s->System.out.println(Arrays.toString(s)));
        BiConsumer<Double,Double> p1 = (lat,laf) -> System.out.printf("[lat:%.3f lon:%.3f]%n",lat,laf);
        var firstPoint = coords.get(0);
        processPoint(firstPoint[0],firstPoint[1],p1);
        System.out.println("-----------------------");
        coords.forEach(s-> processPoint(s[0],s[1],p1));
        coords.forEach(s->processPoint(s[0],s[1],(lat,laf)->System.out.printf("%.3f,%.3f\n",lat,laf)));
        list.removeIf(s -> s.equalsIgnoreCase("Beta"));
        list.forEach(s -> System.out.println(s));
        list.addAll(List.of("echo","easy","earnest"));
        list.forEach(s-> System.out.println(s));
        System.out.println("--------------------");
        list.removeIf(s->s.startsWith("ea"));
        list.forEach(s->System.out.println(s));
        list.replaceAll(s->s.charAt(0)+"-"+s.toUpperCase());
        System.out.println("---------------");
        list.forEach(s->System.out.println(s));
        String[] emptyStrings = new String[10];
        System.out.println(Arrays.toString(emptyStrings));
        Arrays.fill(emptyStrings," ");
        System.out.println(Arrays.toString(emptyStrings));
        Arrays.setAll(emptyStrings,(i)->""+(i+1)+"");
        System.out.println(Arrays.toString(emptyStrings));
    }
    public static <T> T calculator(BinaryOperator<T> function, T value1, T value2)
    {
        T result = function.apply(value1, value2);
        System.out.println("Result of operation: " + result);
        return result;
    }
    public static <T> void processPoint(T t1, T t2, BiConsumer<T,T> consumer)
    {
        consumer.accept(t1,t2);
    }
}