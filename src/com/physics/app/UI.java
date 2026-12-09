package com.physics.app;


import javax.swing.*;
import java.awt.*;



public class UI {
    public static void drawCircle(Graphics g, Circle c) {
        g.setColor(Color.RED);

        g.drawOval(
                (int) Math.round(c.s.x - c.r),
                (int) Math.round(c.s.y - c.r),
                (int) Math.round(c.r * 2),
                (int) Math.round(c.r * 2)
        );
    }

    public static void drawRectangle(Graphics g, Rectangle rectangle) {
        g.setColor(Color.BLUE);

        int x = (int) rectangle.left_top.x;
        int y = (int) rectangle.left_top.y;

        int width = (int) (rectangle.right_bottom.x - rectangle.left_top.x);
        int height = (int) (rectangle.right_bottom.y - rectangle.left_top.y);

        g.drawRect(x, y, width, height);
    }

}