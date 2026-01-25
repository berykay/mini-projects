public class Kale extends SavunmaBinasi{
  Kale(){
    super(100,150);
  }

  public static int kur(Oyuncu o){
    if (kontrol(o)){
      for (int i=2; i<4; i++){
        if (o.savunmaBinasiCheck(i)){
          o.setAltin(o.getAltin()-5); o.setTas(o.getTas()-40); o.setOdun(o.getOdun()-15);
          o.savunmaBinasiEkle(i);
          return 1;
        }

      }
    }
      return 0;
  }

  private static boolean kontrol(Oyuncu o){
    if (o.getAltin()<5 || o.getTas()<40 || o.getOdun()<15)
      return false;
    return true;
  }

}
