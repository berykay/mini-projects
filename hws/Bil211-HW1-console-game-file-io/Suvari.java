public class Suvari extends Asker{



  Suvari(){
    super(40,40);
  }

  public static int askerUretme(Oyuncu o){
    if (o.getAltin()>2 && o.getOdun()>2){
      o.setAltin(o.getAltin()-2);
      o.setOdun(o.getOdun()-2);
      o.getSuvariler().add(new Suvari());
        return 1;
    }
    return 0;


  }

}
