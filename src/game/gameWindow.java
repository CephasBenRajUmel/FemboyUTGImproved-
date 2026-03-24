package game;

import javax.swing.JFrame;
import java.awt.Canvas;
import java.awt.Dimension;
/*
This is literally just the blank JFrame Window for the Game
Don't ask why its in a seperate Java File its "Cleaner" Okay???
*/
public class gameWindow {
    private JFrame mainFrame;
    private Canvas canvas;

    public gameWindow(String title, int width, int height){
        mainFrame = new JFrame(title);
        canvas = new Canvas();
        Dimension dimension = new Dimension(width, height);
        canvas.setPreferredSize(dimension);
        canvas.setMaximumSize(dimension);
        canvas.setMinimumSize(dimension);

        mainFrame.add(canvas);
        mainFrame.pack();

        mainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mainFrame.setResizable(true);
        mainFrame.setVisible(true);
    }

    public Canvas getCanvas(){ //Canvas 
        return canvas;
    }
}
