import java.util.*;
public class Oyuncu{
  private static int oyuncuNo=1;
  private int oyuncuNoKontrol=oyuncuNo;
  private int can=100;
  private int altin=1;
  private int tas=5;
  private int odun=10;
  private UretimBinasi[] uretimBinalari = new UretimBinasi[6];
  private SavunmaBinasi[] savunmaBinalari = new SavunmaBinasi[4];
  private ArrayList<Suvari> suvariler = new ArrayList<>();
  private ArrayList<Piyade> piyadeler = new ArrayList<>();
  private ArrayList<Okcu> okcular = new ArrayList<>();




  public Oyuncu(){
    oyuncuNo++;
    UretimBinasi.baslangic(uretimBinalari);
  }

  public Oyuncu(int can, int altinM, int tasO, int OdunU, int altin, int tas, int odun, int kule, int kale, int piyade, int okcu, int suvari, int piyadeCan, int okcuCan, int suvariCan, int kuleCan, int kaleCan){
    oyuncuNo++;
    uretimBinalari[0] = new AltinMadeni();
    uretimBinalari[1] = new TasOcagi();
    uretimBinalari[2] = new OdunUretimYeri();
    this.can = can;
    this.altin = altin;
    this.tas = tas;
    this.odun = odun;
    if (altinM==2){
      uretimBinalari[3]=new AltinMadeni();
      if(oyuncuNo==1)
        this.altin-=4;
    }else{
      if(oyuncuNo==1)
        this.altin-=2;
    }
    if (tasO==2){
      uretimBinalari[4]=new TasOcagi();
      if(oyuncuNo==1)
        this.tas-=6;
    }else{
      if(oyuncuNo==1)
        this.tas-=3;
    }
    if (OdunU==2){
      uretimBinalari[5]=new OdunUretimYeri();
      if(oyuncuNo==1)
        this.odun-=20;
    }else{
      if(oyuncuNo==1)
        this.odun-=10;
    }
    if (kule==1)
      savunmaBinalari[0]=new Kule();
    if (kule==2){
      savunmaBinalari[0]=new Kule();
      savunmaBinalari[1]=new Kule();
    }
    if (kale==1)
      savunmaBinalari[2]=new Kale();
    if (kale==2){
      savunmaBinalari[2]=new Kale();
      savunmaBinalari[3]=new Kale();
    }
    for (int i=0 ; i<piyade; i++)
      piyadeler.add(new Piyade());
    for (int i=0 ; i<okcu; i++)
      okcular.add(new Okcu());
    for (int i=0 ; i<suvari; i++)
      suvariler.add(new Suvari());
    if (piyadeCan!=0)
      getPiyade(0).setCan(piyadeCan);
    if (okcuCan!=0)
      getOkcu(0).setCan(okcuCan);
    if (suvariCan!=0)
      getSuvari(0).setCan(suvariCan);
    if (kuleCan!=0 && kuleCan!=50)
      if(!savunmaBinasiCheck(0))
        getSavunmaBinasi(0).setCan(kuleCan);
      else
        getSavunmaBinasi(1).setCan(kaleCan);
    if (kaleCan!=0 && kaleCan!=150)
      if(!savunmaBinasiCheck(2))
        getSavunmaBinasi(2).setCan(kaleCan);
      else
        getSavunmaBinasi(3).setCan(kaleCan);
  }

  public int getOyuncuCan(){
    return this.can;
  }
  public int getAadet(){
    return ((uretimBinalari[3]==null)?1:2);
  }
  public int getTadet(){
    return ((uretimBinalari[4]==null)?1:2);
  }
  public int getOadet(){
    return ((uretimBinalari[5]==null)?1:2);
  }

  public String toString(){
    return (this.oyuncuNoKontrol+". Oyuncu: Can:"+this.can+" A:"+((uretimBinalari[3]==null)?1:2)+", T:"+((uretimBinalari[4]==null)?1:2)+", O:"+((uretimBinalari[5]==null)?1:2)+", a:"+this.altin+", t:"+this.tas+", o:"+this.odun+" Kule:"+kuleAdet()+", Kale:"+kaleAdet()+", piyade:"+piyadeler.size()+", okçu:"+okcular.size()+", süvari:"+suvariler.size());
  }

  public void askerOldur(ArrayList al,int j){
    al.remove(j);
  }

  public boolean askerKontrol(){
    if (suvariler.size()+piyadeler.size()>0)
      return true;
    return false;
  }

  public Okcu getOkcu(int i){
    return okcular.get(i);
  }

  public Piyade getPiyade(int i){
    return piyadeler.get(i);
  }

  public Suvari getSuvari(int i){
    return suvariler.get(i);
  }

  public UretimBinasi getUretimBinasi(int i){
    return uretimBinalari[i];
  }

  public UretimBinasi[] getUretimBinalari(){
    return uretimBinalari;
  }

  public SavunmaBinasi getSavunmaBinasi(int i){
    return savunmaBinalari[i];
  }

  public void kuleYik(int i){
    savunmaBinalari[i] = null;
  }

  public ArrayList<Suvari> getSuvariler(){
    return this.suvariler;
  }

  public ArrayList<Piyade> getPiyadeler(){
    return this.piyadeler;
  }

  public ArrayList<Okcu> getOkcular(){
    return this.okcular;
  }

  public int getCan(){
    return this.can;
  }

  public void setCan(int newCan){
    this.can = newCan;
  }


  public int getOdun(){
    return this.odun;
  }

  public void setOdun(int newOdun){
    this.odun = newOdun;
  }

  public int getTas(){
    return this.tas;
  }

  public void setTas(int newTas){
    this.tas = newTas;
  }

  public int getAltin(){
    return this.altin;
  }

  public void setAltin(int newAltin){
    this.altin = newAltin;
  }

  public UretimBinasi[] getUretimBinalari(UretimBinasi[] uretimBinalari){
    return this.uretimBinalari;
  }

  public void savunmaBinasiEkle(int i){
    if (i<2)
      savunmaBinalari[i] = new Kule();
    else
      savunmaBinalari[i] = new Kale();
  }

  public boolean savunmaBinasiCheck(int i){
    if (savunmaBinalari[i] == null)
      return true;
    else
      return false;
  }

  public int kuleAdet(){
    int adet=0;
    for (int i=0; i<2; i++)
      if(savunmaBinalari[i]!=null)
        adet++;
    return adet;
  }

  public int kaleAdet(){
    int adet=0;
    for (int i=2; i<4; i++)
      if(savunmaBinalari[i]!=null)
        adet++;
    return adet;
  }




}
