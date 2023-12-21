import java.util.List;
class ListOfRecipes
{
    String recipeName;
    List<String> recipeIngredients;
    public ListOfRecipes(String recipeName, List<String> recipeIngredients) {
        this.recipeName = recipeName;
        this.recipeIngredients = recipeIngredients;
    }
    public String getRecipeName() {
        return recipeName;
    }
    public List<String> getRecipeIngredients() {
        return recipeIngredients;
    }

}