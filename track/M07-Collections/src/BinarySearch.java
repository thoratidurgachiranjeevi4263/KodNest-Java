import java.util.*;
public class BinarySearch {
  public static void main(String[] args) {
    ArrayList<Integer> al = new ArrayList<>();
    al.add(10);
    al.add(20);
    al.add(30);
    al.add(40);
    al.add(50);
    int index = Collections.binarySearch(al, 30);
    System.out.println("Element 30 found at index: " + index);
    int frequency = Collections.frequency(al, 30);
    System.out.println("Frequency of 30: " + frequency);
    Collections.shuffle(al);
    System.out.println("Shuffled list: " + al);
    Collections.swap(al,2,4);
    System.out.println("List after swapping index 2 and 4: " + al);
  }  
}
