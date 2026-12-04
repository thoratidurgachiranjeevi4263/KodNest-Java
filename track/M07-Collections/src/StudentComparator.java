import java.util.*;
class StudentComparator {
  int roll;
  String name;
  double marks;
  StudentComparator(int roll, String name, double marks) {
    this.roll = roll;
    this.name = name;
    this.marks = marks;
  }
  @Override 
  public String toString() {
    return  roll + " " + name + " " + marks;
  }
  static class sortHelper implements Comparator<StudentComparator> {
    @Override
    public int compare(StudentComparator s1, StudentComparator s2) {
      return s1.roll - s2.roll;
    }
  }
  public static void main(String[] args) {
    ArrayList<StudentComparator> al = new ArrayList<>();
    al.add(new StudentComparator(3, "Alice", 85.5)); 
    al.add(new StudentComparator(1, "Bob", 90.0));
    al.add(new StudentComparator(2, "Charlie", 78.0));
    System.out.println(al);
    sortHelper sh = new sortHelper();
    Collections.sort(al, sh);
    System.out.println("After sorting: " + al);
  }
}
