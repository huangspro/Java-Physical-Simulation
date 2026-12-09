package com.physics.app;

public class S {
    public double x;
    public double y;

    public S() {
        this(0, 0);
    }

    public S(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public S add(S other) {
        return new S(
                this.x + other.x,
                this.y + other.y
        );
    }
}