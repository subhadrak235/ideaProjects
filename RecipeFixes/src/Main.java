import opennlp.tools.stemmer.PorterStemmer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
public class Main {
    static PorterStemmer ps = new PorterStemmer();
    public static void main(String[] args) {
        String str1;
        do {
            System.out.println("Please enter the list of Ingredients line by line: ");
            AvailableIngredients.compareTest();
            List<String> userIngredients;
            List<String> userIngredientsList = new ArrayList<>();
            List<ListOfRecipes> possibleRecipes = new ArrayList<>();
            userIngredients = AvailableIngredients.list;
            for (String ingredient : userIngredients) {
                ingredient=ps.stem(ingredient.toLowerCase());
                userIngredientsList.add(ingredient.replaceAll("\\s+", ""));}
            Scanner sc = new Scanner(System.in);
            System.out.println("Please choose the kind of recipe you want to make:\nSweet\nSavory\nDessert\nOthers");
            String str = sc.nextLine();
            if (str.equalsIgnoreCase("Sweet")) {
                List<ListOfRecipes> sweetsRecipe;
                sweetsRecipe = Sweets.recipe1;
                for (ListOfRecipes recipe : sweetsRecipe)
                    toCompare(recipe,userIngredientsList,possibleRecipes);
            }
            else if (str.equalsIgnoreCase("Savory")) {
                List<ListOfRecipes> savoryRecipe;
                savoryRecipe = Savory.recipe2;
                for (ListOfRecipes recipe : savoryRecipe)
                    toCompare(recipe,userIngredientsList,possibleRecipes);
            }
            else if (str.equalsIgnoreCase("Dessert")) {
                List<ListOfRecipes> dessertRecipe;
                dessertRecipe = Dessert.recipe3;
                for (ListOfRecipes recipe : dessertRecipe)
                    toCompare(recipe,userIngredientsList,possibleRecipes);
            }
            else if(str.equalsIgnoreCase("Others")){
                List<ListOfRecipes> Recipe;
                Recipe = AvailableIngredients.recipe;
                for (ListOfRecipes recipe : Recipe)
                    toCompare(recipe,userIngredientsList,possibleRecipes);
            }
            else
            {
                System.out.println("Please enter any option from above Menu");
                break;
            }
            if (possibleRecipes.isEmpty())
                System.out.println("No recipe is available with given list of ingredients");
            else {
                System.out.println("Possible recipes is :");
                int i=0;
                for (ListOfRecipes check : possibleRecipes) {
                    i++;
                    if (check.getRecipeName().equalsIgnoreCase("Dosa batter")) {
                        if (userIngredients.contains("salt")) {
                            System.out.println(i);
                            possibleRecipes.remove(i-1);
                            possibleRecipes.add(new ListOfRecipes("Dosa", Arrays.asList("Rice", "Urad dal", "Salt")));
                            break;
                        }
                    }
                }
                for (ListOfRecipes recipe : possibleRecipes) {
                    if (recipe.getRecipeIngredients().size() == userIngredientsList.size())
                        System.out.println(recipe.getRecipeName());
                    else
                        System.out.println(recipe.getRecipeName() + ", these can be made out of few available ingredients " +
                                recipe.getRecipeIngredients());}
            }
            System.out.println("Do you want to Continue: Yes/No");
            str1 = sc.nextLine();
        } while (str1.equalsIgnoreCase("Yes"));
        System.out.println("Thank you...!");
    }
    public static void toCompare(ListOfRecipes recipe,List<String> userIngredientsList,List<ListOfRecipes> possibleRecipes) {
        List<String> recipeIngredients = recipe.getRecipeIngredients();
        if (recipeIngredients.size() <= userIngredientsList.size()) {
            boolean foundAll = true;
            for (String recipeIngredient : recipeIngredients) {
                boolean found = false;
                recipeIngredient = ps.stem(recipeIngredient.toLowerCase());
                for (String userIngredient : userIngredientsList) {
                    if (recipeIngredient.replaceAll("\\s+", "").equalsIgnoreCase(userIngredient)) {
                        found = true;
                        break;}
                }
                if (!found) {
                    foundAll = false;
                    break;}
            }
            if (foundAll)
                possibleRecipes.add(recipe);
        }
    }
}