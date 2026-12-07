package com.pyhsics.app;

public class State {
    public double sx, sy; // displacement
    public double vx, vy; // velocity
    public double ax, ay; // acceleration

    public State() {
        this(0, 0, 0, 0, 0, 0);
    }

    public State(double sx, double sy,
                 double vx, double vy,
                 double ax, double ay) {
        this.sx = sx;
        this.sy = sy;
        this.vx = vx;
        this.vy = vy;
        this.ax = ax;
        this.ay = ay;
    }

    public State add(State other) {
        return new State(
                this.sx + other.sx,
                this.sy + other.sy,
                this.vx + other.vx,
                this.vy + other.vy,
                this.ax + other.ax,
                this.ay + other.ay
        );
    }
}