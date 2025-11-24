import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main {
    static JFrame f = new JFrame("Pong");

    public static void main(String[] args){
        // Open the window
        f.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        f.setSize(650, 495); 

        // Define the background
        PongGame game = new PongGame();
        f.add(game);
        f.setVisible(true);

        // Create the game's timer
        Timer timer = new Timer(33, new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                game.gameLogic(); // Perform the logic for the game

                game.repaint(); // Redraw the new screen
            }
        });

        timer.start(); // Begin timer
    }
}
