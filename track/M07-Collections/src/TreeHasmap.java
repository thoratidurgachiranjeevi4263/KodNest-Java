import java.util.Map;
import java.util.TreeMap;

public class TreeHasmap {
  public static void main(String[] args) {
    TreeMap<Integer, Integer> tm = new TreeMap<>();
    tm.put(102,20);
    tm.put(101,10);
    tm.put(104,40);
    tm.put(103,30);
    System.out.println(tm);
    for(Map.Entry<Integer, Integer> e : tm.entrySet()) {
      System.out.println(e.getKey() + " = " + e.getValue());
    }
  }  
}
