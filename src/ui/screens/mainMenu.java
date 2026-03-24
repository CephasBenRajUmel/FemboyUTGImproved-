package ui.screens;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class mainMenu {
    private BufferedImage image;
    public mainMenu(){
        try{
            image = ImageIO.read(new File("assets/images/Background/gameBackground_day.png"));
        }catch(Exception e){
            System.out.println("mainMenu.java error");
        }
    }
    public void update(){

    }
    public void render(Graphics g){
        g.drawImage(image, 0, 0, null);
    }
}
