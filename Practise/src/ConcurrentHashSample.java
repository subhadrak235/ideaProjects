import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashSample {
    public static void main(String[] args) {
        ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();


        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        map.put("D",4);
        map.put("E",5);
        //Works if it doesn't exist with that key value
        map.putIfAbsent("E",1);
        map.putIfAbsent("G",6);
        map.replace("G",6,10);
        ConcurrentHashMap<String,Integer> copyMap = new ConcurrentHashMap<>();
        copyMap.putAll(map);
        System.out.println(copyMap);
        map.replace("D",4,11);
        map.remove("E");
        map.remove("B");
        map.clear();
        System.out.println(map);
        System.out.println("Map size: " + map.size());
        System.out.println(copyMap.get("B"));
        System.out.println(copyMap.values());
        System.out.println(copyMap.keySet());
        Iterator<Map.Entry<String,Integer>> itr = copyMap.entrySet().iterator();
//        int value = map.get("A");
//        System.out.println("Value of A: " + value);
//
//        map.remove("B");
//        System.out.println("Map size: " + map.size());
    }
}
