public class OdunUretimYeri extends UretimBinasi{

  OdunUretimYeri(){

  }


  public void uretim(Oyuncu o){
    o.setOdun(o.getOdun()+5);
  }



  public static int kur(Oyuncu o, UretimBinasi[] uretimBinalari){

    boolean check = kontrol(o);

    if (check){
      o.setOdun(o.getOdun()-10);
      uretimBinalari[5] = new OdunUretimYeri();
      return 1;
    }else{
      //setInput
      return 0;
    }
  }

  private static boolean kontrol(Oyuncu o){
    if (o.getUretimBinasi(5) instanceof OdunUretimYeri)
      return false;
    if (o.getOdun()<10)
      return false;
    return true;
  }



}
