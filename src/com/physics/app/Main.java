package com.pyhsics.app;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main (String args[]){
        JFrame frame = new JFrame("Physics Simulation");
        Panel panel = new Panel();

        World phy = new World(frame, panel);
        for (int i = 0; i <= 10; i++) {
            panel.repaint();
        }
    }
}