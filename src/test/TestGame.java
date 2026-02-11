package test;

import gui.MainGUI;

public class TestGame {
    public static void main(String[] args){
        MainGUI gameGUI = new MainGUI("Hero of Sidus");

        Thread gameThread = new Thread(gameGUI);
        gameThread.start();
    }
}
