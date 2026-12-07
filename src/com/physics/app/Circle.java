package com.pyhsics.app;

public class Circle extends Body {
    public double r;

    public Circle(double cor, double mass,
                  S s, V v, A a, double r) {
        super("Circle", cor, mass, s, v, a);
        this.r = r;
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