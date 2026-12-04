import java.util.*;

public class ArrayDeque1 {
  public static void main(String[] args) {
    ArrayDeque<Integer> adq = new ArrayDeque<>();
    adq.add(10);
    adq.add(20);
    adq.add(30);
    adq.add(40);
    adq.add(50);

    System.out.println(adq);
    System.out.println(adq.peek());
    System.out.println(adq.poll());
    System.out.println(adq);
    System.out.println(adq.removeFirst());
    System.out.println(adq);
    System.out.println(adq.removeLast());
    System.out.println(adq);
  }
}
