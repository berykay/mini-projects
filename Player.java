import java.awt.*;
class Player extends GameObject{
    private Enemy blue,green,red,orange;
    public boolean flagRight,flagLeft,flagDown,flagUp;
    public boolean movedRight=false, movedLeft=false,movedDown=false,movedUp=false;
    public Player(Color color, int posX, int posY, int velX, int velY, int delay) {
        super(color, posX, posY, velX, velY, delay);
    }
    
    public void setBlue(Enemy blue){
        this.blue = blue;
    }
    public Enemy getBlue(){
        return this.blue;
    }
    
    public void setGreen(Enemy green){
        this.green = green;
    }
    public Enemy getGreen(){
        return this.green;
    }
    
    public void setRed(Enemy red){
        this.red = red;
    }
    public Enemy getRed(){
        return this.red;
    }

    public void setOrange(Enemy orange){
        this.orange = orange;
    }
    public Enemy getOrange(){
        return this.orange;
    }

    public void move(){   

        if(flagRight && getPosX()<490 && !movedRight){
            movedRight = true;
            setPosX(getPosX()+getVelX());
            setRect(getPosX(), getPosY(), 10, 10);
        }
        if(flagLeft && getPosX()>0 && !movedLeft){
            movedLeft = true;
            setPosX(getPosX()-getVelX());
            setRect(getPosX(), getPosY(), 10, 10);
        }
        if(flagDown && getPosY()<490 && !movedDown){
            movedDown = true;
            setPosY(getPosY()+getVelY());
            setRect(getPosX(), getPosY(), 10, 10);
        }
        if(flagUp && getPosY()>0 && !movedUp){
            movedUp = true;
            setPosY(getPosY()-getVelY());
            setRect(getPosX(), getPosY(), 10, 10);
        }
    }
}