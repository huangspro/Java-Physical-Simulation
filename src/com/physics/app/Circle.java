package com.physics.app;
import javax.swing.*;
import java.awt.*;
public class Circle extends Body {
    public double r;

    public Circle(double cor, double mass,
                  S s, V v, A a, double r) {
        super("Circle", cor, mass, s, v, a);
        this.r = r;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        System.out.println("Drawing circle");
        UI.drawCircle(g, this);
    }
}