import java.io.*;
import java.util.*;
public class Soru2{
  public static void main(String[] args){
    if (args[0].contains("S"))
      ilkKisim(args[1],args[2]);
    else if(args[0].contains("A"))
      ikinciKisim(args[1],args[2]);
    else if(args[0].contains("R"))
      ucuncuKisim(args[1],Integer.parseInt(args[2]),Integer.parseInt(args[3]));
  }

  private static void ilkKisim(String dosyaAdi, String outDosyaAdi){
    Scanner in =null;
    String s="";
    try {
      RandomAccessFile f = new RandomAccessFile(outDosyaAdi,"rw");
      in = new Scanner(new FileInputStream(dosyaAdi));
      String x = (in.next());

      for (int i=0; i<x.length() ;i+=2){
        s=Integer.toString(x.charAt(i)-'0')+""+Integer.toString(x.charAt(i+1)-'0');
        f.writeByte(Integer.parseInt(s));
      }
      f.close();
      in.close();
    }
    catch (FileNotFoundException e) {
      System.out.println(e.getMessage());
    }
    catch (IOException e) {
      System.out.println(e.getMessage());
    }

  }

  private static void ikinciKisim(String dosyaAdi, String outDosyaAdi){
    try {
      RandomAccessFile f = new RandomAccessFile(dosyaAdi,"rw");
      PrintWriter out = new PrintWriter(new FileOutputStream(outDosyaAdi));
      int temp;
      try{
        while(true){
          temp=(int)f.readByte();
          out.print(temp/10);
          out.print(temp%10);

        }
      }
      catch(EOFException e){
        f.close();
        out.close();
      }

    }
    catch (FileNotFoundException e) {
      System.out.println(e.getMessage());
    }
    catch (IOException e) {
      System.out.println(e.getMessage());
    }
  }

  private static void ucuncuKisim(String dosyaAdi, int ilkDeger, int sonDeger){
    int x=0;
    String s="";
    try {
      RandomAccessFile f = new RandomAccessFile(dosyaAdi,"rw");
      try{
        while(true){
          int i = (int)f.readByte();
          if(ilkDeger==(i/10)){
            f.seek(x);
            s=(sonDeger)+""+(i%10);
            f.writeByte(Integer.parseInt(s));
          }else if(ilkDeger==(i%10)){
            f.seek(x);
            s=(i/10)+""+(sonDeger);
            f.writeByte(Integer.parseInt(s));
          }
          x++;
        }
      }
      catch(EOFException e){
        f.close();
      }

    }
    catch (FileNotFoundException e) {
      System.out.println(e.getMessage());
    }
    catch (IOException e) {
      System.out.println(e.getMessage());
    }
  }

}
