public class Okcu extends Asker{
  private static int okcuYakinSaldiri=5;

  Okcu(){
    super(5,8);
  }

  public static int askerUretme(Oyuncu o){
    if (o.getAltin()>1 && o.getOdun()>5){
      o.setAltin(o.getAltin()-1);
      o.setOdun(o.getOdun()-5);
      o.getOkcular().add(new Okcu());
        return 1;
    }
    return 0;
  }

  public static int getOkcuYakinSaldiri(){
    return okcuYakinSaldiri;
  }






}
