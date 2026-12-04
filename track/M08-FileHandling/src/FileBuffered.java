import java.io.*;
public class FileBuffered {
  public static void main(String[] args) {
    String path1 = "D:\\FileHandle\\Input.txt";
    String path2 = "D:\\FileHandle\\Output.txt";
    FileReader fr = null;
    FileWriter fw = null;
    BufferedReader br = null;
    BufferedWriter bw = null;
    try {
      fr = new FileReader(path1);
      fw = new FileWriter(path2);
      br = new BufferedReader(fr);
      bw = new BufferedWriter(fw);
      String data;
      while((data = br.readLine()) != null) {
        bw.write(data);
      } 
      System.out.println("File copied successfully");
    }catch(IOException e) {
        e.printStackTrace();
      } finally {
        try {
          if(br != null) br.close();
          if(bw != null) bw.close();
          if(fr !=null) fr.close();
          if(fw !=null) fw.close();
        } catch(IOException e) {
          e.printStackTrace();
        }
      }
    }
  }
