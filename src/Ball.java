import javax.swing.*;
import java.awt.*;

public class Ball {
    private int x, y, cx, cy, speed, size;
    private Color color;

    static final int MAX_SPEED = 5;

    public Ball(int x, int y, int cx, int cy, int speed, Color color, int size){
        this.x = x;
        this.y = y;
        this.cx = cx;
        this.cy = cy;
        this.speed = speed;
        this.color = color;
        this.size = size;
    }

    public int getX(){
        return x;
    }

    public int getY(){
        return y;
    }

    public int getSize(){
        return size;
    }

    public int getSpeed(){
        return speed;
    }

    public void setX(int x){
        this.x = x;
    }
    
    public void setY(int y){
        this.y = y;
    }
    
    public void setCx(int cx){
        this.cx = cx;
    }

    public void setCy(int cy){
        this.cy = cy;
    }

    public void setSpeed(int speed){
        this.speed = speed;
    }

    // Paint the ball on the screen
    public void paint(Graphics g){
        g.setColor(color);
        g.fillOval(x, y, size, size);
    }

    public void moveBall(){
        x += cx;
        y += cy;
    }

    public void bounceOffEdges(int top, int bottom){
        // If the ball's y-coordinate is past the edge of the screen, turn around.
        if ((y > (bottom - size)) || (y < top)){
            reverseY();
        }
    }

    public void reverseY(){
        cy *= -1;
    }

    public void reverseX(){
        cx *= -1;
    }

    public boolean increaseSpeed(){
        if (speed < MAX_SPEED){
            speed++;

            cx = (cx / Math.abs(cx) * speed);
            cy = (cy / Math.abs(cy) * speed);

            return true; // Return true if the speed was increased
        }
        
        return false; // If the speed was not increased, return false.
    }
}