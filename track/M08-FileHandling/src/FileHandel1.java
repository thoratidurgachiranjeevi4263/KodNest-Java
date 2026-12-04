import java.io.*;

public class FileHandel1 {
  public static void main(String[] args) throws Exception {
    String path1 = "D:\\FileHandle\\Input.txt";
    String path2 = "D:\\FileHandle\\Output.txt";
    FileInputStream fis = new FileInputStream(path1);
    FileOutputStream fos = new FileOutputStream(path2);
    int data;
    while((data = fis.read()) != -1) {
      fos.write(data);
    }
  System.out.println("File copied successfully");
  fis.close();
  fos.close();
  }
}
