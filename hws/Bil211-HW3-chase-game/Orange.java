import java.awt.Color;

public class Orange extends Enemy{
    public Orange(Color color, int posX,int posY,int velX,int velY, int delay,Player player){
        super(color,posX,posY,velX,velY,delay,player);
    }
    public void move(){
        if(getPosX()!=getPlayer().getPosX()){
            if(getPlayer().getPosX()>getPosX()){
                setPosX(getPosX()+getVelX());
                setRect(getPosX(),getPosY(),10,10);
            }else{
                setPosX(getPosX()-getVelX());
                setRect(getPosX(),getPosY(),10,10);
            }
        }else{
            if(getPlayer().getPosY()>getPosY()){
                setPosY(getPosY()+getVelY());
                setRect(getPosX(),getPosY(),10,10);
            }else if(getPlayer().getPosY()<getPosY()){
                setPosY(getPosY()-getVelY());
                setRect(getPosX(),getPosY(),10,10);
            }
        }
    }

    @Override
    public void run() {
        while(gameStatus){
            try{
                Thread.sleep(1250);
                move();
            }catch(InterruptedException e){
                e.printStackTrace();
            }
            
        }
    }
    
}
