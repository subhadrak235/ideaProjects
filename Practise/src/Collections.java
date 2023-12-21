import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

class Collections {
  public static void main(String args[])
  {
      List<String> list = new ArrayList<>();
      list.add("A");
      list.add("B");
      list.add("C");
      list.add("D");
      Iterator<String> i = list.iterator();
      while (i.hasNext())
      {
         String I = i.next();
          if(I.equals("B"))
              i.remove();
      }
      System.out.println(list);
  }
}
