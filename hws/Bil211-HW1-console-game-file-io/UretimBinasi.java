public abstract class UretimBinasi{

  public abstract void uretim(Oyuncu o);

  public static void baslangic(UretimBinasi[] uretimBinalari){
    uretimBinalari[0] = new AltinMadeni();
    uretimBinalari[1] = new TasOcagi();
    uretimBinalari[2] = new OdunUretimYeri();
  }

  public static void turBasiUretim(Oyuncu o){//null durumu giderilecek
    for (int i=0; i<6; i++){
      if (o.getUretimBinasi(i)!=null)
        o.getUretimBinasi(i).uretim(o);
    }
  }






}
