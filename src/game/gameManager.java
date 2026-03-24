package game;

import java.awt.Graphics;

import ui.screens.*;
public class gameManager {
    //Handles Switch between States and updating the game
    private gameState state;
    private mainMenu mainMenu;

    public gameManager(){
        state = gameState.MENU;
        mainMenu = new mainMenu();
    }

    public void setState(gameState newState){
        state = newState;
    }
    public gameState getState(){
        return state;
    }
    public void update(){
        switch (state) {
            case MENU:
                mainMenu.update();
                break;
            case PLAYING:
                
                break;
            case GAMEOVER:
                
                break;
        }
    }

    public void render(Graphics g){
        switch (state) {
            case MENU:
                mainMenu.render(g);
                break;
            case PLAYING:
                
                break;
            case GAMEOVER:
                
                break;
        }
    }   
}
