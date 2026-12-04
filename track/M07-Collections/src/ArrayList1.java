import java.util.*;
public class ArrayList1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> al = new ArrayList<Integer>();
    System.out.println("Enter the size of ArrayList");
    int size = sc.nextInt();
    System.out.println("Enter the elements of ArrayList");
    for(int i =0;i<size;i++) {
      al.add(sc.nextInt());
    }
    System.out.println("Elements in the ArrayList : "+al); 
    System.out.println("Elements using for loop ");
    for(int i=0;i<al.size();i++) {
      System.out.print(al.get(i)+" ");
    }
    System.out.println();
    System.out.println("Elements using advanced for loop ");
    for(Object element: al) {
      System.out.print(element+" ");
    }
    System.out.println();
    sc.close();
  }
}