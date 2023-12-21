import java.util.List;
class ListOfRecipes
{
    String recipeName;
    List<String> rN;
    public List<String> getRecipe() {
        return rN;
    }
    public String getRecipeName() {
        return recipeName;
    }
    public ListOfRecipes(String recipeNa, List<String> re)
    {
        recipeName=recipeNa;
        rN=re;
    }
}