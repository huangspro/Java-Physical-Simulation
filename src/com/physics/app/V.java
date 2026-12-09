package com.physics.app;

public class V {
    public double x;
    public double y;

    public V() {
        this(0, 0);
    }

    public V(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public V add(V other) {
        return new V(
                this.x + other.x,
                this.y + other.y
        );
    }
}