package com.physics.app;
import javax.swing.JPanel;
import java.awt.*;

public class Body {
    public double cor;
    public double mass;
    public String name;
    public boolean fixed = false;

    public S s;
    public V v;
    public A a;

    public Body(String name, double cor, double mass,
                S s, V v, A a) {
        this.name = name;
        this.cor = cor;
        this.mass = mass;
        this.s = s;
        this.v = v;
        this.a = a;
    }

    public void step(double t) {
        if (!fixed) {
            s.x += v.x * t + 0.5 * a.x * t * t;
            s.y += v.y * t + 0.5 * a.y * t * t;

            v.x += a.x * t;
            v.y += a.y * t;
        }
    }

    public void draw(Graphics2D g) {
    }
}