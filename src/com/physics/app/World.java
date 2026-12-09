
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
        for (int i = 0; i < bodies.size(); i++) {
            for (int j = i + 1; j < bodies.size(); j++) {
                Utils.check_collision(bodies.get(i), bodies.get(j));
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
