import java.util.*;
import java.io.*;
public class Soru1{
  static Scanner keyboard = new Scanner(System.in);
  static boolean siraNo=true;
  static String girdiSayi="";
  static boolean girdiSayiCheck = false;
  static int tur=1;
  static Oyuncu o1;
  static Oyuncu o2;
  static PrintWriter out =null;
  static boolean loading =false;
  static ObjectOutputStream oos =null;

  public static void main(String[] args){
    if (args.length!=0){
      if (args[0].contains("."))
        loading =true;
      else if(!sayiKontrol(args[0]))
        return;
      else{
        girdiSayiCheck = true;
        girdiSayi=args[0];
      }
    }
    Oyuncu siraOyuncu;
    Oyuncu rakipOyuncu;
    String dosyaIsmi;
    String input;
    int check=0;
    if (loading==false){
      o1 = new Oyuncu();
      o2 = new Oyuncu();
    }else{
      if(args[0].contains("txt")){
        dosyaOku(args[0]);
        siraNo=!siraNo;
      }
      else if(args[0].contains(".bil211")){
        binaryDosyaOku(args[0]);
        siraNo=!siraNo;
      }
    }
    while(o1.getCan()>0 && o2.getCan()>0){
      siraOyuncu = (siraNo==true)? o1:o2;
      rakipOyuncu = (siraOyuncu==o1)? o2:o1;
      if(loading==false)
        UretimBinasi.turBasiUretim(siraOyuncu);
      loading=false;
      check = 0;
      if(siraNo==false){
        input = sira();
        while (check==0){
          if (input.equals("0")){
            break;
          }else if (input.equals("1")){
            check = AltinMadeni.kur(siraOyuncu, siraOyuncu.getUretimBinalari());
          }else if (input.equals("2")){
            check = TasOcagi.kur(siraOyuncu, siraOyuncu.getUretimBinalari());
          }else if (input.equals("3")){
            check = OdunUretimYeri.kur(siraOyuncu, siraOyuncu.getUretimBinalari());
          }else if (input.equals("4")){
            check = Kule.kur(siraOyuncu);
          }else if (input.equals("5")){
            check = Kale.kur(siraOyuncu);
          }else if (input.equals("6")){
            check = Piyade.askerUretme(siraOyuncu);
          }else if (input.equals("7")){
            check = Okcu.askerUretme(siraOyuncu);
          }else if (input.equals("8")){
            check = Suvari.askerUretme(siraOyuncu);
          }else if (input.equals("9")){
            check = saldiriKontrol(siraOyuncu);
            if(check==1){
              saldiri(siraOyuncu,rakipOyuncu);
            }
          }else if (input.equals("b")){
            System.out.println("Oyunun kaydedileceği dosyanın adını giriniz");
            try {
              oos = new ObjectOutputStream(new FileOutputStream(keyboard.next()+".bil211"));
              binaryDosyaYazdir(o1);
              binaryDosyaYazdir(o2);
              oos.close();

              }
              catch (FileNotFoundException e) {
                e.printStackTrace();
              }
              catch (IOException e) {
                e.printStackTrace();
              }finally{
                System.exit(0);
              }
          }else if (input.equals("m")){
            System.out.println("Oyunun kaydedileceği dosyanın adını giriniz");
            try{
              dosyaIsmi= keyboard.next()+".txt";
              out = new PrintWriter(new FileOutputStream(dosyaIsmi));
            }
            catch(FileNotFoundException e){
              System.out.println("dosya bulunamadı");
            }
            dosyaYazdir(o1);
            dosyaYazdir(o2);
            out.close();
            System.exit(0);
          }
          if (check==0){
            if (!girdiSayiCheck){
              System.out.println("Hatalı Hamle. Lütfen başka hamle seçiniz");
              input = keyboard.next();
            }
            else
              input = sira();
          }
        }
      }else{
        if(tur%2==1){
          if (AltinMadeni.kur(siraOyuncu, siraOyuncu.getUretimBinalari())==1);
          else if(TasOcagi.kur(siraOyuncu, siraOyuncu.getUretimBinalari())==1);
          else if(OdunUretimYeri.kur(siraOyuncu, siraOyuncu.getUretimBinalari())==1);
          else if(Kale.kur(siraOyuncu)==1);
          else if(Kule.kur(siraOyuncu)==1);
          else if(Suvari.askerUretme(siraOyuncu)==1);
          else if(Okcu.askerUretme(siraOyuncu)==1);
          else if(Piyade.askerUretme(siraOyuncu)==1);
        }else{
          if (saldiriKontrol(siraOyuncu)==1)
            saldiri(siraOyuncu,rakipOyuncu);
          else{
            if (AltinMadeni.kur(siraOyuncu, siraOyuncu.getUretimBinalari())==1);
            else if(TasOcagi.kur(siraOyuncu, siraOyuncu.getUretimBinalari())==1);
            else if(OdunUretimYeri.kur(siraOyuncu, siraOyuncu.getUretimBinalari())==1);
            else if(Kale.kur(siraOyuncu)==1);
            else if(Kule.kur(siraOyuncu)==1);
            else if(Suvari.askerUretme(siraOyuncu)==1);
            else if(Okcu.askerUretme(siraOyuncu)==1);
            else if(Piyade.askerUretme(siraOyuncu)==1);
            tur++;
          }
        }
        siraNo=!siraNo;
      }

    }
    System.out.println((o1.getCan()>0)? "Kaybettiniz...":"Kazandınız!");

  }


  private static String sira(){
    if (!girdiSayiCheck){
      System.out.println(o1);
      System.out.println(o2);
      System.out.println((siraNo==true)? "Sıra 1. oyuncu":"Sıra 2. oyuncu");
      System.out.println("Yapılacak hamleyi seçiniz");
      System.out.println("0- Pas");
      System.out.println("1- Altın madeni kurma");
      System.out.println("2- Taş ocağı kurma");
      System.out.println("3- Odun üretim yeri kurma");
      System.out.println("4- Kule yapma");
      System.out.println("5- Kale yapma");
      System.out.println("6- 1 piyade üretme");
      System.out.println("7- 1 okçu üretme");
      System.out.println("8- 1 süvari üretme");
      System.out.println("9- Saldırı");
      System.out.println("m- Oyunu metin dosyası olarak kaydet");
      System.out.println("b- Oyunu binary dosya olarak kaydet");
      siraNo=!siraNo;
      tur++;
    }
    if (girdiSayi.length()>0 && girdiSayiCheck){
      siraNo=!siraNo;
      tur++;
      if(girdiSayi.length()==1){
        girdiSayiCheck = false;
        return girdiSayi;
      }
      else{
        String temp =String.valueOf(girdiSayi.charAt(0));
        girdiSayi = girdiSayi.substring(1);
        return temp;
      }
    }
    return keyboard.next();
  }

  private static void saldiri(Oyuncu o1,Oyuncu rakip){
    Saldiri.saldirma(o1,rakip);
  }

  private static int saldiriKontrol(Oyuncu o){
      if(o.askerKontrol())
        return 1;
      return 0;
  }

  private static boolean sayiKontrol(String s){
        try{
            Double.parseDouble(s);
            return true;
        }catch (Exception e){
            return false;
        }
    }

  private static void dosyaYazdir(Oyuncu o){
    out.print("Can: "+o.getOyuncuCan());
    out.print(" ,A: "+o.getAadet());
    out.print(" ,T: "+o.getTadet());
    out.print(" ,O: "+o.getOadet());
    out.print(" ,a: "+o.getAltin());
    out.print(" ,t: "+o.getTas());
    out.print(" ,o: "+o.getOdun());
    out.print(" ,Kule: "+o.kuleAdet());
    out.print(" ,Kale: "+o.kaleAdet());
    out.print(" ,piyade: "+o.getPiyadeler().size());
    out.print(" ,okçu: "+o.getOkcular().size());
    out.print(" ,süvari: "+o.getSuvariler().size());
    if (o.getPiyadeler().size()>0)
      out.print(" ,piyadeCan: "+o.getPiyade(0).getCan());
    else
      out.print(" ,piyadeCan: 0");
    if (o.getOkcular().size()>0)
      out.print(" ,okçuCan: "+o.getOkcu(0).getCan());
    else
      out.print(" ,okçuCan: 0");
    if (o.getSuvariler().size()>0)
      out.print(" ,süvariCan: "+o.getSuvari(0).getCan());
    else
      out.print(" ,süvariCan: 0");
    for (int i=0; i<2; i++)
      if(!o.savunmaBinasiCheck(i)){
        out.print(" ,kuleCan: "+o.getSavunmaBinasi(i).getCan());
        break;
      }else if(i==1)
        out.print(" ,kuleCan: 0");
    for (int i=2; i<4; i++)
      if(!o.savunmaBinasiCheck(i)){
        out.print(" ,kaleCan: "+o.getSavunmaBinasi(i).getCan());
        break;
      }else if(i==3)
        out.print(" ,kaleCan: 0");
    out.println();
  }
  private static void binaryDosyaYazdir(Oyuncu o) throws IOException{
    oos.writeInt(o.getOyuncuCan());
    oos.writeInt(o.getAadet());
    oos.writeInt(o.getTadet());
    oos.writeInt(o.getOadet());
    oos.writeInt(o.getAltin());
    oos.writeInt(o.getTas());
    oos.writeInt(o.getOdun());
    oos.writeInt(o.kuleAdet());
    oos.writeInt(o.kaleAdet());
    oos.writeInt(o.getPiyadeler().size());
    oos.writeInt(o.getOkcular().size());
    oos.writeInt(o.getSuvariler().size());
    if (o.getPiyadeler().size()>0)
      oos.writeInt(o.getPiyade(0).getCan());
    else
      oos.writeInt(0);
    if (o.getOkcular().size()>0)
      oos.writeInt(o.getOkcu(0).getCan());
    else
      oos.writeInt(0);
    if (o.getSuvariler().size()>0)
      oos.writeInt(o.getSuvari(0).getCan());
    else
      oos.writeInt(0);
    for (int i=0; i<2; i++)
      if(!o.savunmaBinasiCheck(i)){
        oos.writeInt(o.getSavunmaBinasi(i).getCan());
        break;
      }else if(i==1)
        oos.writeInt(0);
    for (int i=2; i<4; i++)
      if(!o.savunmaBinasiCheck(i)){
        oos.writeInt(o.getSavunmaBinasi(i).getCan());
        break;
      }else if(i==3)
        oos.writeInt(0);
  }

  private static void dosyaOku(String girilenDosyaAdi){
    ArrayList<Integer> sayilar = new ArrayList<>();
    Scanner in = null;
    try{
      in = new Scanner(new FileInputStream(girilenDosyaAdi));
    }
    catch(FileNotFoundException e){
      System.out.println(e.getMessage());
      in.close();
      System.exit(0);
    }
    while(in.hasNext()){
      if(in.hasNextInt())
        sayilar.add(Integer.parseInt(in.next()));
      else
        in.next();
    }
    o1 = new Oyuncu(sayilar.get(0),sayilar.get(1),sayilar.get(2),sayilar.get(3),sayilar.get(4),sayilar.get(5),sayilar.get(6),sayilar.get(7),sayilar.get(8),sayilar.get(9),sayilar.get(10),sayilar.get(11),sayilar.get(12),sayilar.get(13),sayilar.get(14),sayilar.get(15),sayilar.get(16));
    o2 = new Oyuncu(sayilar.get(17),sayilar.get(18),sayilar.get(19),sayilar.get(20),sayilar.get(21),sayilar.get(22),sayilar.get(23),sayilar.get(24),sayilar.get(25),sayilar.get(26),sayilar.get(27),sayilar.get(28),sayilar.get(29),sayilar.get(30),sayilar.get(31),sayilar.get(32),sayilar.get(33));

    in.close();
  }

  private static void binaryDosyaOku(String girilenDosyaAdi){
    try{
      ObjectInputStream in = new ObjectInputStream(new FileInputStream(girilenDosyaAdi));
      o1 = new Oyuncu(in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt());
      o2 = new Oyuncu(in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt(),in.readInt());

      in.close();
    }
    catch (IOException e) {
      e.printStackTrace();
      }
  }

}
