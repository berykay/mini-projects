public class Kule extends SavunmaBinasi{
  Kule(){
    super(50,50);
  }

  public static int kur(Oyuncu o){
    if (kontrol(o)){
      for (int i=0; i<2; i++){
        if (o.savunmaBinasiCheck(i)){
          o.setAltin(o.getAltin()-1); o.setTas(o.getTas()-20); o.setOdun(o.getOdun()-5);
          o.savunmaBinasiEkle(i);
          return 1;
        }

      }
    }
      return 0;
  }

  private static boolean kontrol(Oyuncu o){
    if (o.getAltin()<1 || o.getTas()<20 || o.getOdun()<5)
      return false;
    return true;
  }


}
