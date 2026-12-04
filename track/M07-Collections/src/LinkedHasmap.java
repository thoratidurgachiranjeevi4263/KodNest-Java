import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHasmap {
  public static void main(String[] args) {
    LinkedHashMap<Integer, Integer> lhm = new LinkedHashMap<>();
    lhm.put(101,10);
    lhm.put(102,20);
    lhm.put(103,30);
    lhm.put(104,40);
    System.out.println(lhm);
    for (Map.Entry<Integer, Integer> e : lhm.entrySet()) {
      System.out.println(e.getKey() + " = " + e.getValue());
    }
  }
}
