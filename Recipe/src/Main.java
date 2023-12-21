import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        AvailableIngredients l = new AvailableIngredients();
        List<ListOfRecipes> result=   l.compareTest();
        List<String> userIngredients;
        userIngredients = l.list;
        List<String> userIngredientsList = new ArrayList<>();
        for (String ingredient : userIngredients) {
            userIngredientsList.add(ingredient.replaceAll("\\s+", ""));
        }
        List<ListOfRecipes> possibleRecipes = new ArrayList<>();
        for (ListOfRecipes recipe : result) {
            List<String> recipeIngredients = recipe.getRecipeIngredients();
            if (recipeIngredients.size() <= userIngredientsList.size()) {
                boolean foundAll = true;
                for (String recipeIngredient : recipeIngredients) {
                    boolean found = false;
                    for (String userIngredient : userIngredientsList) {
                        if (recipeIngredient.replaceAll("\\s+","").equalsIgnoreCase(userIngredient)) {
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        foundAll = false;
                        break;
                    }
                }
                if (foundAll) {
                    possibleRecipes.add(recipe);
                }
            }
        }
        // System.out.println(possibleRecipes);
        if (possibleRecipes.isEmpty())
            System.out.println("No recipe is available with given list of ingredients");
        else {
            System.out.println("Possible recipes:");
            for (ListOfRecipes recipe : possibleRecipes) {
                //System.out.println(recipe.getIngredients().size());
                //System.out.println(userIngredientsList.size());
                if(recipe.getRecipeIngredients().size()==userIngredientsList.size())
                    System.out.println("- " + recipe.getRecipeName());
                else
                {
                    System.out.println(recipe.getRecipeName()+", these can be made out of few available ingredients"+
                            recipe.getRecipeIngredients());
                }
            }
        }
    }
}