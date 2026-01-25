public class Piyade extends Asker{

  Piyade(){
    super(10,10);
  }

  public static int askerUretme(Oyuncu o){
    if (o.getAltin()>1 && o.getOdun()>2){
      o.setAltin(o.getAltin()-1);
      o.setOdun(o.getOdun()-2);
      o.getPiyadeler().add(new Piyade());
        return 1;
    }
    return 0;



  }
}
