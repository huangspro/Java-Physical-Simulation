package com.physics.app;

import javax.swing.*;
import java.awt.*;


public class Main {

    public static void main(String args[]) {
        double STEP_GAP = 0.001;
        JFrame frame = new JFrame("Physics Simulation");
        Panel panel = new Panel();
        

        World phy = new World(frame, panel);
        phy.add(new Circle(1, 1, new S(500,500), new V(10,10), new A(0,0), 10));
        for (int i = 0; i <= 10; i++) {
            phy.step(STEP_GAP);
            panel.repaint();
            System.out.println("frame" + i);
        }
    }
}