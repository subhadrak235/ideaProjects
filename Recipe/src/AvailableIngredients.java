import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
class AvailableIngredients {
    public static List<String> list;
    public static List<ListOfRecipes> recipe1;
    public static List<ListOfRecipes> compareTest() {
        recipe1 = Arrays.asList(new ListOfRecipes("Pasta", Arrays.asList("Pasta", "Chilli flakes", "Mayonnaise")),
                new ListOfRecipes("Manchuria", Arrays.asList("Sauces", "Vinegar", "Cauliflower")),
                new ListOfRecipes("Chapati", Arrays.asList("Wheat flour", "Salt", "Oil")),
                new ListOfRecipes("Dosa", Arrays.asList("Dosa batter", "Salt")),
                new ListOfRecipes("Dosa batter",Arrays.asList("Rice","Urad Dal")),
                new ListOfRecipes("Sauces",Arrays.asList("Tomato Sauce","Chilli Sauce","Soya Sauce")),
                new ListOfRecipes("Noodles", Arrays.asList("Noodles", "Sauces", "Veggies")));
        Scanner sc = new Scanner(System.in);
        String item;
        list = new ArrayList<>();
        while (true) {
            item = sc.nextLine();
            if (item.equals("")) {
                break;
            }
            list.add(item);
        }
        sc.close();
        return recipe1;
    }
}
