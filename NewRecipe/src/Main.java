import java.util.*;
public class Main {
    public static void main(String[] args) {
        String str1;
        do {
            System.out.println("Please enter the list of Ingredients line by line: ");
            AvailableIngredients.compareTest();
            List<String> userIngredients;
            userIngredients = AvailableIngredients.list;
            List<String> userIngredientsList = new ArrayList<>();
            for (String ingredient : userIngredients) {
                ingredient = toSingular(ingredient);
                System.out.println(ingredient);
                userIngredientsList.add(ingredient.replaceAll("\\s+", ""));
            }
            List<ListOfRecipes> possibleRecipes = new ArrayList<>();
            Scanner sc = new Scanner(System.in);
            System.out.println("Please choose the kind of recipe you want to make:\nSweet\nSavory\nDessert\nOthers");
            String str = sc.nextLine();
            if (str.equalsIgnoreCase("Sweet")) {
                List<ListOfRecipes> sweetsRecipe;
                sweetsRecipe = Sweets.recipe1;
                for (ListOfRecipes recipe : sweetsRecipe) {
                    List<String> recipeIngredients = recipe.getRecipeIngredients();
                    if (recipeIngredients.size() <= userIngredientsList.size()) {
                        boolean foundAll = true;
                        for (String recipeIngredient : recipeIngredients) {
                            boolean found = false;
                            for (String userIngredient : userIngredientsList) {
                                if (recipeIngredient.replaceAll("\\s+", "").equalsIgnoreCase(userIngredient)) {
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
            }
            else if (str.equalsIgnoreCase("Savory")) {
                List<ListOfRecipes> savoryRecipe;
                savoryRecipe = Savory.recipe2;
                for (ListOfRecipes recipe : savoryRecipe) {
                    List<String> recipeIngredients = recipe.getRecipeIngredients();
                    if (recipeIngredients.size() <= userIngredientsList.size()) {
                        boolean foundAll = true;
                        for (String recipeIngredient : recipeIngredients) {
                            boolean found = false;
                            for (String userIngredient : userIngredientsList) {
                                if (recipeIngredient.replaceAll("\\s+", "").equalsIgnoreCase(userIngredient)) {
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
            }
            else if (str.equalsIgnoreCase("Dessert")) {
                List<ListOfRecipes> dessertRecipe;
                dessertRecipe = Dessert.recipe3;
                for (ListOfRecipes recipe : dessertRecipe) {
                    List<String> recipeIngredients = recipe.getRecipeIngredients();
                    if (recipeIngredients.size() <= userIngredientsList.size()) {
                        boolean foundAll = true;
                        for (String recipeIngredient : recipeIngredients) {
                            boolean found = false;
                            for (String userIngredient : userIngredientsList) {
                                if (recipeIngredient.replaceAll("\\s+", "").equalsIgnoreCase(userIngredient)) {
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
            }
            else {
                List<ListOfRecipes> Recipe;
                Recipe = AvailableIngredients.recipe;
                for (ListOfRecipes recipe : Recipe) {
                    List<String> recipeIngredients = recipe.getRecipeIngredients();
                    if (recipeIngredients.size() <= userIngredientsList.size()) {
                        boolean foundAll = true;
                        for (String recipeIngredient : recipeIngredients) {
                            boolean found = false;
                            for (String userIngredient : userIngredientsList) {
                                if (recipeIngredient.replaceAll("\\s+", "").equalsIgnoreCase(userIngredient)) {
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
            }
            if (possibleRecipes.isEmpty())
                System.out.println("No recipe is available with given list of ingredients");
            else {
                System.out.println("Possible recipes is :");
                ListOfRecipes addRecipe = null;
                for (ListOfRecipes check : possibleRecipes) {
                    if (check.getRecipeName().equalsIgnoreCase("Dosa Batter")) {
                        if (userIngredients.contains("salt")) {
                            addRecipe = new ListOfRecipes("Dosa",Arrays.asList("Rice","Urad dal","Salt")) ;
                        }
                        possibleRecipes.remove(0);
                        possibleRecipes.add(addRecipe);
                    }
                    else break;
                }
                for (ListOfRecipes recipe : possibleRecipes) {
                    if (recipe.getRecipeIngredients().size() == userIngredientsList.size())
                        System.out.println(recipe.getRecipeName());
                    else {
                        System.out.println(recipe.getRecipeName() + ", these can be made out of few available ingredients " +
                                recipe.getRecipeIngredients());
                    }
                }
            }
            System.out.println("Do you want to Continue: Yes/No");
            str1 = sc.nextLine();
        } while (str1.equalsIgnoreCase("Yes"));
        System.out.println("Thank you...!");
    }
    static String toSingular(String ingredient)
    {
        if(ingredient.endsWith("ies"))
            ingredient=ingredient.substring(0,ingredient.length()-3);
        else if((ingredient.endsWith("es")))
            ingredient = ingredient.substring(0, ingredient.length() - 2);
        else if(ingredient.endsWith("s"))
            ingredient= ingredient.substring(0,ingredient.length()-1);
        return ingredient;
    }
}

