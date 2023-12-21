import java.util.HashMap;
import java.util.Map;

public class MapSample {
    public static void main(String[] args)
    {
        Map<String,Integer> newMap = new HashMap<>();
        newMap.put("Supraja K", 5);
        newMap.put("Alekya",3);
        newMap.put("Vinodhini",2);
        newMap.put("Vinodhini",1);
        System.out.println(newMap);
        // System.out.println(newMap.get("Supraja K"));
        System.out.println(newMap.keySet());
        for(String name : newMap.keySet())
        {
            System.out.println(name + " : "+newMap.get(name) );
        }

    }
}
