import java.awt.*;
public abstract class Enemy extends GameObject implements Runnable{
    public boolean gameStatus=true;
    private Player player;
    public Enemy(Color color, int posX,int posY,int velX,int velY, int delay,Player player){
        super(color, posX, posY, velX, velY,delay);
        setRect(posX,posY,10,10);
        this.player = player;
    }
    public void setPlayer(Player player){
        this.player = player;
    }
    public Player getPlayer(){
        return this.player;
    }
   
   public abstract void move();
}