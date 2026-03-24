package game;

import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;

public class game implements Runnable{
    private gameWindow window;
    private gameManager manager;
    private Thread thread;
    private boolean running = false;

    public game(){
        window = new gameWindow("FemboyUTG", 1024, 768);
        manager = new gameManager();
    }

    public void start(){ //Make the gun run in threads so noo weird preezes while other logic runs
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    @Override
    public void run() {
        Canvas canvas = window.getCanvas();
        canvas.createBufferStrategy(3); //Buffers and draws before updates
        BufferStrategy bs = canvas.getBufferStrategy();

        while (running) { //Might be hogging resources, Maybe limit or fix?
            update();
            render(bs);
        }
    }

    private void update() {
        manager.update();
    }
    private void render(BufferStrategy bs) {
        Graphics g = bs.getDrawGraphics();
        g.clearRect(0, 0, 1024, 768); //Clears screen
        manager.render(g); //Draw image over g (Buffered Graphics or bs.getDrawGraphics)

        g.dispose(); //Dispose of resource
        bs.show(); //Display buffered results
        // drawing logic
    }
}
