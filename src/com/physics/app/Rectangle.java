package com.pyhsics.app;

public class Rectangle extends Body {
    public S left_top;
    public S right_bottom;

    public double h, w;

    public Rectangle(double cor, double mass,
                     S left_top, S right_bottom,
                     V v, A a) {

        super("Rectangle", cor, mass,
                new S(
                        (left_top.x + right_bottom.x) / 2,
                        (left_top.y + right_bottom.y) / 2
                ),
                v,
                a
        );

        this.left_top = left_top;
        this.right_bottom = right_bottom;

        this.h = left_top.y - right_bottom.y;
        this.w = right_bottom.x - left_top.x;
    }

    @Override
    public void erase() {
        super.erase();
    }

    @Override
    public void show() {
        super.show();
    }
}