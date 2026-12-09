package com.physics.app;

import java.util.ArrayList;
import javax.swing.*;
import java.awt.*;

public class World extends JPanel {

    public boolean gravity = true;
    public ArrayList<Body> bodies = new ArrayList<>();

    public World() {
        setBackground(Color.WHITE);
    }

    public void add(Body body) {
        bodies.add(body);
        System.out.println("add " + body.name);
        repaint();
    }

    public void init() {
        if (gravity) {
            for (Body body : bodies) {
                body.a.y = 0;
            }
        }
    }

    public void step(double t) {
        check_collision();

        for (Body body : bodies) {
            body.step(t);
        }

        repaint();
    }

    public void check_collision() {
        for (Body i : bodies) {
            for (Body j : bodies) {
                if (i == j)
                    continue;
                Utils.check_collision(i, j);
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        for (Body body : bodies) {
            body.draw(g2);
        }

        g2.dispose();
    }
}