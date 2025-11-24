import java.awt.*;

public class Paddle {
    private int height, x, y, speed;
    private Color color;

    static final int PADDLE_WIDTH = 15;
    static final int MIN_HEIGHT = 3;

    public Paddle(int x, int y, int height, int speed, Color color){
        this.x = x;
        this.y = y;
        this.height = height;
        this.speed = speed;
        this.color = color;
    }

    public int getSpeed(){
        return speed;
    }

    public int getHeight(){
        return height;
    }

    public void setSpeed(int speed){
        this.speed = speed;
    }

    public void paint(Graphics g){
        g.setColor(color);
        g.fillRect(x, y, PADDLE_WIDTH, height);
    }

    public void moveTowards(int moveToY){
        int centerY = y + (height >> 1);

        // Do we need to move?
        if (Math.abs(centerY - moveToY) > speed){
            // If the paddle's centre is too far down...
            if (centerY > moveToY){
                y -= speed; // ... move the paddle up
            }

            // If the paddle's centre is too far up...
            if (centerY < moveToY){
                y += speed; // ... move the paddle down
            }
        }
    }

    public boolean checkCollision(Ball b){
        int rightX = x + PADDLE_WIDTH;
        int bottomY = y + height;

        if (b.getX() > (x - b.getSize()) && b.getX() < rightX){
            if (b.getY() > y && b.getY() < bottomY){
                return true;
            }
        }
        
        return false;
    }

    public boolean smallerPaddle(){
        if (height > (MIN_HEIGHT + 1)){
            height -= 5;
            if (height <= 0){
                return false;
            }
            return true; // If true, redraw map.
        }

        return false;
    }
    
}