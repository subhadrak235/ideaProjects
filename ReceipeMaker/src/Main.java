import java.util.ArrayList;
import java.util.List;
import java.lang.String;
public  class Main {
    public static void main(String args[])
    {
        AvailableIngredients l = new AvailableIngredients();
        List<ListOfRecipes> list1 = new ArrayList<>();
        List<ListOfRecipes> list2;
        List<String> list3 = new ArrayList<>();
        l.main();
        list2 = l.recipe1;
        list3 = l.list;
        for (ListOfRecipes lor : list2)
        {
            if (list3.containsAll(lor.getRecipe()))
                list1.add(lor);
        }
        //System.out.println(list1);
        if (list1.isEmpty())
            System.out.println("No recipe is available with given list of ingredients");
        else {
            for (ListOfRecipes lor : list1 )
            {
                System.out.println("User can prepare " + lor.getRecipeName() + " with these ingredients");
            }

        }
    }
}
