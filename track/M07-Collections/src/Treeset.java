import java.util.*;
public class Treeset {
    public static void main(String[] args) {
      TreeSet<Integer> ts = new TreeSet<>();
      ts.add(100);
      ts.add(50);
      ts.add(25);
      ts.add(75);
      ts.add(125);
      ts.add(150);
      ts.add(175);
      System.out.println(ts);
      System.out.println(ts.headSet(100));
      System.out.println(ts.headSet(100, true));
      System.out.println(ts.tailSet(100));
      System.out.println(ts.tailSet(100, false));
      
      System.out.println(ts.higher(100));
      System.out.println(ts.lower(100));

      System.out.println(ts.ceiling(110));
      System.out.println(ts.floor(110));

      System.out.println(ts.descendingSet());
    }
}
