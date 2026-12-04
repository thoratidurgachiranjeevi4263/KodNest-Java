import java.util.*;
class StudentsComparable implements Comparable<StudentsComparable> {
  int roll;
  String name;
  double marks;
  StudentsComparable(int roll, String name, double marks) {
    this.roll = roll;
    this.name = name;
    this.marks = marks;
  }  
  @Override 
  public int compareTo(StudentsComparable s) {
    return this.roll - s.roll;
  }
  @Override 
  public String toString() {
    return  roll + " " + name + " " + marks;
  }

  public static void main(String[] args) {
    ArrayList<StudentsComparable> al = new ArrayList<>();
    al.add(new StudentsComparable(3, "Alice", 85.5));
    al.add(new StudentsComparable(1, "Bob", 90.0));
    al.add(new StudentsComparable(2, "Charlie", 78.0));
    System.out.println(al);
    Collections.sort(al);
    System.out.println("After sorting: " + al);
  }
}
