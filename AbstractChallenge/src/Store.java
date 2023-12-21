import java.util.ArrayList;
record OrderItem(int qty, ProductForSale product){
public class Store {
    private static ArrayList<ProductForSale> storeProducts = new ArrayList<>();

    public static void main(String args[]) {
        storeProducts.add(new ArtObject("Painting", 1350, "It represents about our Country"));
        storeProducts.add(new ArtObject("Paint", 130, "It represents about a flower"));
        listProducts();
    }

    public static void listProducts() {
        for (var item : storeProducts) {
            System.out.println("-".repeat(30));
            item.showDetails();
        }
    }

    public static void addItemToOrder(ArrayList<OrderItem> order, int orderIndex, int qty) {
        order.add(new OrderItem(qty, storeProducts.get(orderIndex)));
    }

    public static void printOrder(ArrayList<OrderItem> order) {
        double salesTotal = 0;
        for (var item : order) {
            item.product().printPricedItem(item.qty());
        }
    }
}
}
