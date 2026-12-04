import java.util.*;
class Student extends Object{
  int id;
  String name;
   Student(int id, String name) {
    this.id = id;
    this.name = name;
  }
 
  @Override 
  public boolean equals(Object obj){
    Student s = (Student)obj;
    if(this.id == s.id && this.name.equals(s.name)){
      return true;
    }
    return false;
  }

  @Override 
  public int hashCode() {
    return Objects.hash(id, name);
  }

  @Override
  public String toString() {
    return id + " "+ name;
  }
}

public class HasSet {
  public static void main(String[] args) {
    Student s1 = new Student(10,"Nani");
    Student s2 = new Student(12,"Durga");
    Student s3 = new Student(10,"Nani");

    System.out.println(s1.equals(s2));
    System.out.println(s1.equals(s3));
    
    HashSet<Student> hs = new HashSet<>();
    hs.add(s1);
    hs.add(s2);
    hs.add(s3);
    System.out.println(hs);
  }
}
