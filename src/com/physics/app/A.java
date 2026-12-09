package com.physics.app;

public class A {
    public double x;
    public double y;

    public A() {
        this(0, 0);
    }

    public A(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public A add(A other) {
        return new A(
                this.x + other.x,
                this.y + other.y
        );
    }
}