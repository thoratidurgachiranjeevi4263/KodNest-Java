import java.util.*;

public class ArrayStack {
  public static void main(String[] args) {
    ArrayDeque<Integer> s = new ArrayDeque<>();
    s.push(10);
    s.push(20);
    s.push(30);
    s.push(40);
    s.push(50);

    System.out.println(s);
    System.out.println(s.peek());
    System.out.println(s.remove());
    System.out.println(s);
    System.out.println(s.poll());
    System.out.println(s);
    System.out.println(s.pop());
    System.out.println(s);

  }
}
