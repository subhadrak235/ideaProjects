import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
class AvailableIngredients {
        public static List<String> list;
        public static List<ListOfRecipes> recipe;
        public static List<ListOfRecipes> compareTest() {
            recipe = Arrays.asList(new ListOfRecipes("Biryani",Arrays.asList("Spices","Rice","Masala","Water")),
                    new ListOfRecipes("Dosa", Arrays.asList("Dosa batter", "Salt")),
                    new ListOfRecipes("Dosa batter", Arrays.asList("Rice", "Urad Dal"))
                    );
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
            return recipe;
        }
}
