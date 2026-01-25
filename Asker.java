public abstract class Asker{
  private int can;
  private int vurusGucu;

  Asker(int can, int vurusGucu){
    this.can=can;
    this.vurusGucu=vurusGucu;
  }

  public int getHasar(){
    return vurusGucu;
  }

  public int getCan(){
    return this.can;
  }

  public void setCan(int newCan){
    this.can=newCan;
  }

}
