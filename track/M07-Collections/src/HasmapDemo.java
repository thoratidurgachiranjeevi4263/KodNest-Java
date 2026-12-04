import java.util.*;
public class HasmapDemo {
  public static void main(String[] args) {
    HashMap<Integer, Integer> hm = new HashMap<>();
    hm.put(101,10);
    hm.put(102,20);
    hm.put(103,30);
    hm.put(104,40);
    System.out.println(hm);
   for(Map.Entry<Integer, Integer> e : hm.entrySet()) {
    System.out.println(e.getKey() + " = " + e.getValue());
   }
  }
}
