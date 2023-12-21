import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

class Product
{
    int Price;
    String name;
    int id;

    public Product(int price, String name, int id) {
        Price = price;
        this.name = name;
        this.id = id;

    }
}
public class Main {
    public static void main(String[] args) {
//        List<Integer> arrayNumbers= new ArrayList<>();
//       for(int i=0;i<100;i++)
//          arrayNumbers.add(i);
        //arrayNumbers.stream().filter(odd -> odd%2!=0).forEach(odd->System.out.print(odd+" "));
       // arrayNumbers.stream().filter(odd -> odd%2!=0).forEach(System.out::print);
        Predicate<Product> idSample = iS -> iS.id%2==0;
        Predicate<Product> priceSample = pS -> pS.Price%2==0;
        List<Product> productDetails = new ArrayList<>();
        productDetails.add(new Product(15,"Flour",1));
        productDetails.add(new Product(20,"Besan",2));
        productDetails.add(new Product(25,"Raagi",3));
        productDetails.add(new Product(30,"Tamarind",4));
        productDetails.add(new Product(50,"Rice",5));
        //productDetails.stream().filter(p->p.Price<=25).map(p->p.name).forEach(System.out::println);
        productDetails.stream().filter(idSample.and(priceSample)).map(p->p.name).forEach(System.out::println);
    }
}