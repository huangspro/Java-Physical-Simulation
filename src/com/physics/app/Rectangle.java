package com.physics.app;

import java.awt.*;

public class Rectangle extends Body {

    public S left_top;
    public S right_bottom;

    public double h, w;

    public Rectangle(double cor, double mass, S left_top, S right_bottom, V v, A a) {

        super("Rectangle", cor, mass, new S((left_top.x + right_bottom.x) / 2, (left_top.y + right_bottom.y) / 2), v,
                a);

        this.left_top = left_top;
        this.right_bottom = right_bottom;

        this.h = right_bottom.y - left_top.y;
        this.w = right_bottom.x - left_top.x;
    }

    @Override
    public void draw(Graphics2D g) {

        g.setColor(Color.BLUE);

        g.drawRect((int) left_top.x, (int) left_top.y, (int) w, (int) h);
    }

    @Override
    public void step(double t) {

        double oldX = s.x;
        double oldY = s.y;

        super.step(t);

        double dx = s.x - oldX;
        double dy = s.y - oldY;

        left_top.x += dx;
        left_top.y += dy;

        right_bottom.x += dx;
        right_bottom.y += dy;
    }
}