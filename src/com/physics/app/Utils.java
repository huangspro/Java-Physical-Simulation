package com.pyhsics.app;

public class Utils {
    public Utils() {
    }

    public boolean check_circle_rectangle(Body c, Body r) {

    }

    public boolean check_circle_circle(Body c1, Body c2) {

    }

    public boolean check_rectangle_rectangle(Body c, Body r) {

    }

    public boolean check_collision(Body b1, Body b2) {
        if (b1 instanceof Circle && b2 instanceof Circle) {
            return check_circle_circle(b1, b2);
        }

        if (b1 instanceof Circle && b2 instanceof Rectangle) {
            return check_circle_rectangle(b1, b2);
        }

        if (b1 instanceof Rectangle && b2 instanceof Circle) {
            return check_circle_rectangle(b2, b1);
        }

        if (b1 instanceof Rectangle && b2 instanceof Rectangle) {
            return check_rectangle_rectangle((Rectangle) b1, b2);
        }

        return false;
    }
}

