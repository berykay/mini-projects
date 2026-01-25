public abstract class SavunmaBinasi{

  private int can;
  private int vurusGucu;

  SavunmaBinasi(int can, int vurusGucu){
    this.can=can;
    this.vurusGucu=vurusGucu;
  }

  public int getCan(){
      return this.can;
  }

  public void setCan(int hasar){
      this.can-=hasar;
  }



}
