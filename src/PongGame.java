import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.Random;

public class PongGame extends JPanel implements MouseMotionListener {
    static final int WINDOW_WIDTH = 640, WINDOW_HEIGHT = 480;
    private Ball gameBall;
    private Paddle userPaddle, pcPaddle;

    private int userScore, pcScore;
    private int bounceCount;

    private int userMouseY;

    private boolean isFinished;

    public PongGame(){
        // Define the ball and paddles
        gameBall = new Ball(300, 200, 3, 3, 3, Color.YELLOW, 10);
        userPaddle = new Paddle(10, 200, 75, 3, Color.BLUE);
        pcPaddle = new Paddle(610, 200, 75, 3, Color.RED);

        userMouseY = 0;

        userScore = 0;
        pcScore = 0;
        bounceCount = 0;

        isFinished = false;

        addMouseMotionListener(this);
    }
    
    public void paintComponent(Graphics g){
        // Fill the background
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WINDOW_WIDTH, WINDOW_HEIGHT);

        // Draw the ball
        gameBall.paint(g);

        // Draw the paddles
        userPaddle.paint(g);
        pcPaddle.paint(g);

        g.setColor(Color.WHITE);
        g.drawString("User - [ " + userScore + " ] /// pcScore - [ " + pcScore + " ]", 250, 20);

        if (isFinished){
            g.drawString("Game over!", 250, 50);
            if (userScore > pcScore){
                g.drawString("You \"won.\"", 250, 70);
            }
            else {
                g.drawString("You clearly lost.", 250, 70);
            }

            try {
                Thread.sleep(1500);
            }
            catch (Exception e){
                e.printStackTrace();
            }

            System.out.println("Happy ending? There's no happy ending.\n");
            System.out.println("Fatal Error! Evil Pong has crashed.\n");
            System.exit(666);
        }

        Toolkit.getDefaultToolkit().sync();
    }

    public void gameLogic(){
        gameBall.moveBall();

        // Check for hitting the edges
        gameBall.bounceOffEdges(0, WINDOW_HEIGHT);

        userPaddle.moveTowards(userMouseY);
        pcPaddle.moveTowards(gameBall.getY());

        // Check for collision
        boolean collisionDetected = userPaddle.checkCollision(gameBall) || pcPaddle.checkCollision(gameBall);
        if (collisionDetected){
            gameBall.reverseX();
            bounceCount++;
        }

        // Check for scoring
        if (gameBall.getX() < 0){
            pcScore++;
            reset();
        }
        else if (gameBall.getX() > WINDOW_WIDTH){
            userScore++;
            reset();
        }

        // After three bounces, increase difficulty.
        // If maximum speed is reached, make paddles smallers.
        if (bounceCount == 3){
            bounceCount = 0;
            if ((gameBall.getSpeed() % 2) == 0){
                pcPaddle.setSpeed(pcPaddle.getSpeed() + 1);
            }
            boolean continueIncreasingSpeed = gameBall.increaseSpeed();
            System.out.println("Increasing speed to: " + gameBall.getSpeed());
            if (!continueIncreasingSpeed){
                boolean continueDecreasingWidth = userPaddle.smallerPaddle();
                if (continueDecreasingWidth){
                    System.out.println("Decreased width to: " + userPaddle.getHeight());
                    reset();
                }
                else {
                    isFinished = true;
                }
            }
        }
    }

    public void reset(){
        try {
            Thread.sleep(1000);
        }
        catch (Exception e){
            e.printStackTrace();
        }

        // Choose a random starting place
        int bounds = 100;
        int half_bounds = (bounds >> 1);
        Random rand = new Random();

        int newX = rand.nextInt(WINDOW_WIDTH - bounds);
        newX += half_bounds;
        int newY = rand.nextInt(WINDOW_HEIGHT - bounds);
        newY += half_bounds;

        gameBall.setX(newX);
        gameBall.setY(newY);
        //gameBall.setCx(3);
        //gameBall.setCy(3);
        //gameBall.setSpeed(3);
    }

    @Override
    public void mouseDragged(MouseEvent e){

    }

    @Override
    public void mouseMoved(MouseEvent e){
        userMouseY = e.getY();
    }
}