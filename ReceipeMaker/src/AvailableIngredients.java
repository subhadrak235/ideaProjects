import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
class AvailableIngredients {
    public static List<String> list;
    public static List<ListOfRecipes> recipe1;
    public static void main() {
        recipe1 = Arrays.asList(new ListOfRecipes("Pasta", Arrays.asList("Pasta", "Chilli flakes", "Mayonnaise")),
                new ListOfRecipes("Manchuria", Arrays.asList("Sauces", "Vinegar", "Cauliflower")),
                new ListOfRecipes("Chapati", Arrays.asList("Wheat flour", "Salt", "Oil")),
                new ListOfRecipes("Dosa", Arrays.asList("Dosa batter", "Salt")),
                new ListOfRecipes("Dosa batter", Arrays.asList("Rice", "Urad Dal")),
                new ListOfRecipes("Noodles", Arrays.asList("Noodles", "Sauces", "Veggies")));
        Scanner sc = new Scanner(System.in);
        String item;
        list = new ArrayList<>();
        boolean i = true;
        while (i) {
            item = sc.nextLine();
            if (item.equals("")) {
                i = false;
                break;
            }
            list.add(item);
        }
        //System.out.println(list);
        sc.close();
    }
}
