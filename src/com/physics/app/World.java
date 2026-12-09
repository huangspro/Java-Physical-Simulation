package com.physics.app;

import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;


public class World {
    public boolean gravity = true;
    public ArrayList<Body> bodies = new ArrayList<>();
    public JFrame frame;
    public Panel panel;

    public World(JFrame frame, Panel panel) {
        this.frame = frame;
        this.panel = panel;

        this.frame.add(this.panel);
        this.frame.setSize(800, 600);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setLocationRelativeTo(null);
        this.frame.setVisible(true);
        System.out.println("World ready");
    }

    public void add(Body body) {
        this.bodies.add(body);
        System.out.println("add " + body.name);
    }

    public void init() {
        if (this.gravity) for (Body body : this.bodies) body.a.y = 9.8;
    }

    public void step(double t) {
        for (Body body : this.bodies) {
            check_collision();
            this.panel.repaint();
            body.step(t);
        }
    }


    public void check_collision() {
        for (Body i : bodies) {
            for (Body j : bodies) {
                if (i == j) continue;
                Utils.check_collision(i, j);
            }
        }
    }
}