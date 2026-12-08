package com.pyhsics.app;

import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;


public class World {
    public boolean gravity = true;
    public ArrayList<Body> bodies = new ArrayList<>();
    public JFrame frame;
    public Panel panel;

    public World(JFrame frame, PhysicsPanel panel) {
        frame.add(panel);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    public void add(Body body) {
        this.bodies.add(body);
    }

    public void init () {
        if (this.gravity) for (Body body : this.bodies) body.a.y = 9.8;
    }

    public void step() {
        for (Body body : this.bodies) {
            check_collision();
            this.panel.repaint();
            body.step();
            body.show();
        }
    }


    public void check_collision () {
        for (Body i : bodies) {
            for (Body j : bodies) {
                if (i == j) continue;
                Utils.check_collision(i, j);
            }
        }
    }
}