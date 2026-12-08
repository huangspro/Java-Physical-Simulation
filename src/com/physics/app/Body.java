package com.pyhsics.app;

import javax.swing.*;
import java.awt.*;

public class Body extends JPanel {
    public double cor; // coefficient of restitution
    public double mass;
    public String name;
    public boolean fixed = false;

    public S s; // displacement
    public V v; // velocity
    public A a; // acceleration

    public Body(String name, double cor, double mass,
                S s, V v, A a) {
        this.name = name;
        this.cor = cor;
        this.mass = mass;

        this.s = s;
        this.v = v;
        this.a = a;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        UI.paint(g, this);
    }


    public void step(double t) {
        if (!this.fixed) {
            // displacement: s = s0 + vt + 1/2 at²
            this.s.x += this.v.x * t
                    + 0.5 * this.a.x * t * t;

            this.s.y += this.v.y * t
                    + 0.5 * this.a.y * t * t;

            // velocity: v = v0 + at
            this.v.x += this.a.x * t;
            this.v.y += this.a.y * t;
        }
    }
}


