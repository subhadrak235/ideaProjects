class Mobile{
    //Instance variables as we are declaring outside the methods
    int id;
    static String name;
    int price;
    public void show()
    {
        System.out.println(id +" "+name +" "+price);
    }
}
public class StaticExample
{
    public static void main(String[] args)
    {
        //Local variables as we are declaring inside the methods
        // int id;
        //String name;
        //int price;
        Mobile obj1 = new Mobile();
        obj1.id = 1;
        Mobile.name = "Samsung";
        obj1.price = 2000;
        obj1.show();
        Mobile obj2 = new Mobile();
        obj2.id = 2;
        obj2.price = 5000;
        obj2.show();
    }
}
