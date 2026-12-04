import java.io.*;
public class FileReaderWriter {
  public static void main(String[] args)  {
    String path1 = "D:\\FileHandle\\Input.txt";
    String path2 = "D:\\FileHandle\\Output.txt";
    FileReader fr = null;
    FileWriter fw = null;
    try {
      fr = new FileReader(path1);
      fw = new FileWriter(path2);
      int data;
      while((data = fr.read()) != -1) {
        fw.write(data);
      }
      System.out.println("File copied successfully");
    } catch (IOException e) {
      e.printStackTrace();
    } finally {
      try {
        if(fr != null) fr.close();
        if(fw != null) fw.close();
      } catch (IOException e) {
        e.printStackTrace();
      }
    }
  }
}

