public class AltinMadeni extends UretimBinasi{


  AltinMadeni(){

  }


  public void uretim(Oyuncu o){
    o.setAltin(o.getAltin()+2);
  }



  public static int kur(Oyuncu o, UretimBinasi[] uretimBinalari){


    if (kontrol(o)){
      o.setOdun(o.getOdun()-5);
      o.setTas(o.getTas()-20);
      uretimBinalari[3] = new AltinMadeni();
      return 1;
    }else{
      return 0;
    }
  }

  private static boolean kontrol(Oyuncu o){
    if (o.getUretimBinasi(3) instanceof AltinMadeni)
      return false;
    if (o.getOdun()<5 || o.getTas()<20)
      return false;
    return true;
  }


}
