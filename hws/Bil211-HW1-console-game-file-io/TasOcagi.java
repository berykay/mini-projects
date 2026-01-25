public class TasOcagi extends UretimBinasi{

  TasOcagi(){

  }


  public void uretim(Oyuncu o){
    o.setTas(o.getTas()+3);
  }



  public static int kur(Oyuncu o, UretimBinasi[] uretimBinalari){

    boolean check = kontrol(o);

    if (check){
      o.setOdun(o.getOdun()-3);
      o.setTas(o.getTas()-10);
      uretimBinalari[4] = new TasOcagi();
      return 1;
    }else{
      return 0;
    }
  }

  private static boolean kontrol(Oyuncu o){
    if (o.getUretimBinasi(4) instanceof TasOcagi)
      return false;
    if (o.getOdun()<3 || o.getTas()<10)
      return false;
    return true;
  }


}
