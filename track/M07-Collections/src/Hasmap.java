import java.util.*;
public class Hasmap {
  public static void main(String[] args) {
    HashMap<Integer, Integer> hm = new HashMap<>();
    hm.put(101,10);
    hm.put(102,20);
    hm.put(103,30);
    hm.put(104,40);
    System.out.println(hm.keySet());
    System.out.println(hm.values());
    System.out.println(hm.get(102));
    System.out.println(hm.containsKey(103));
    System.out.println(hm.entrySet());
    System.out.println(hm.size());
    hm.put(104,50);
    System.out.println(hm);
  }
}
