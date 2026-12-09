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
    public void draw(Graphics2D g) {
        g.setColor(Color.RED);

        g.drawOval(
                (int) (s.x - r),
                (int) (s.y - r),
                (int) (r * 2),
                (int) (r * 2));
    }
}