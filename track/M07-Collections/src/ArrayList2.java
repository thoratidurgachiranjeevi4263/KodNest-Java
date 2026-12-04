import java.util.*;
class ArrayList2 {
  public static void main(String[] args) {
    List<String> list = new ArrayList<String>();
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of elements:");
    int n = sc.nextInt();
    sc.nextLine(); // Consume the newline character
    System.out.println("Enter the elements:");
    for (int i = 0; i < n; i++) {
      list.add(sc.nextLine());
    }
    System.out.println("Elements in the list:");
    for (String element : list) {
      System.out.println(element);
    }
    list.remove(0); // Remove the first element
    System.out.println("Elements after removing the first element:" + list);
    list.set(2, "New Element"); // Replace the third element
    System.out.println("Elements after replacing the third element:" + list);
    System.out.println("Does the list contain 'Nani'? " + list.contains("Nani"));
    list.removeFirst(); // Remove the first element
    System.out.println("Elements after removing the first element again:" + list);
    sc.close();
  }
}