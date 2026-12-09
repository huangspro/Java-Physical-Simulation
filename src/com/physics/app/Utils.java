package com.physics.app;

public class Utils {

    public Utils() {
    }

    public static double dis(double x1, double y1, double x2, double y2) {
        return Math.hypot(x1 - x2, y1 - y2);
    }

    public static double dis(Body b1, Body b2) {
        double x1 = b1.s.x;
        double y1 = b1.s.y;
        double x2 = b2.s.x;
        double y2 = b2.s.y;

        return Math.hypot(x1 - x2, y1 - y2);
    }

    public static boolean check_circle_rectangle(Body c, Body r) {
        Circle circle = (Circle) c;
        Rectangle rectangle = (Rectangle) r;

        // Find the closest point on rectangle
        double closestX = Math.max(
                rectangle.left_top.x,
                Math.min(circle.s.x, rectangle.right_bottom.x)
        );

        double closestY = Math.max(
                rectangle.right_bottom.y,
                Math.min(circle.s.y, rectangle.left_top.y)
        );

        // Vector from circle center to closest point
        double dx = closestX - circle.s.x;
        double dy = closestY - circle.s.y;

        double distance = Math.hypot(dx, dy);

        // Check collision
        if (distance > circle.r) {
            return false;
        }

        // Collision normal: circle -> rectangle
        double nx, ny;

        if (distance > 1e-9) {
            nx = dx / distance;
            ny = dy / distance;
        } else {
            // Circle center is inside rectangle or exactly on its boundary.
            // Find the nearest rectangle edge.
            double left = circle.s.x - rectangle.left_top.x;
            double right = rectangle.right_bottom.x - circle.s.x;
            double bottom = circle.s.y - rectangle.right_bottom.y;
            double top = rectangle.left_top.y - circle.s.y;

            double min = Math.min(
                    Math.min(left, right),
                    Math.min(bottom, top)
            );

            if (min == left) {
                nx = -1;
                ny = 0;
            } else if (min == right) {
                nx = 1;
                ny = 0;
            } else if (min == bottom) {
                nx = 0;
                ny = -1;
            } else {
                nx = 0;
                ny = 1;
            }
        }

        // Relative velocity
        double dvx = rectangle.v.x - circle.v.x;
        double dvy = rectangle.v.y - circle.v.y;

        // Relative velocity along normal
        double vn = dvx * nx + dvy * ny;

        // Already separating
        if (vn >= 0) {
            return true;
        }

        // Inverse mass
        double invMass1 = circle.fixed ? 0 : 1 / circle.mass;
        double invMass2 = rectangle.fixed ? 0 : 1 / rectangle.mass;

        double invMassSum = invMass1 + invMass2;

        if (invMassSum == 0) {
            return true;
        }

        // Coefficient of restitution
        double e = Math.min(circle.cor, rectangle.cor);

        // Calculate impulse
        double j = -(1 + e) * vn / invMassSum;

        // Update circle velocity
        if (!circle.fixed) {
            circle.v.x -= j * nx * invMass1;
            circle.v.y -= j * ny * invMass1;
        }

        // Update rectangle velocity
        if (!rectangle.fixed) {
            rectangle.v.x += j * nx * invMass2;
            rectangle.v.y += j * ny * invMass2;
        }

        return true;
    }

    public static boolean check_circle_circle(Body c1, Body c2) {
        Circle circle1 = (Circle) c1;
        Circle circle2 = (Circle) c2;

        // Check collision
        if (circle1.r + circle2.r >= dis(c1, c2)) {

            // Collision normal
            double dx = circle2.s.x - circle1.s.x;
            double dy = circle2.s.y - circle1.s.y;

            double distance = Math.hypot(dx, dy);

            // Avoid division by zero
            if (distance == 0) {
                return true;
            }

            double nx = dx / distance;
            double ny = dy / distance;

            // Relative velocity
            double dvx = circle2.v.x - circle1.v.x;
            double dvy = circle2.v.y - circle1.v.y;

            // Relative velocity along collision normal
            double vn = dvx * nx + dvy * ny;

            // Already separating
            if (vn >= 0) {
                return true;
            }

            // Coefficient of restitution
            double e = Math.min(circle1.cor, circle2.cor);

            // Calculate impulse
            double j = -(1 + e) * vn
                    / (1 / circle1.mass + 1 / circle2.mass);

            // Update velocities
            circle1.v.x -= j * nx / circle1.mass;
            circle1.v.y -= j * ny / circle1.mass;

            circle2.v.x += j * nx / circle2.mass;
            circle2.v.y += j * ny / circle2.mass;

            return true;
        }

        return false;
    }

    public static boolean check_rectangle_rectangle(Body c, Body r) {
        if (c instanceof Rectangle
                && r instanceof Rectangle
                && ((Rectangle) c).left_top.x <= ((Rectangle) r).right_bottom.x
                && ((Rectangle) c).right_bottom.x >= ((Rectangle) r).left_top.x
                && ((Rectangle) c).left_top.y >= ((Rectangle) r).right_bottom.y
                && ((Rectangle) c).right_bottom.y <= ((Rectangle) r).left_top.y) {

            Rectangle rect1 = (Rectangle) c;
            Rectangle rect2 = (Rectangle) r;

            // Calculate overlap
            double overlapX = Math.min(
                    rect1.right_bottom.x,
                    rect2.right_bottom.x
            ) - Math.max(
                    rect1.left_top.x,
                    rect2.left_top.x
            );

            double overlapY = Math.min(
                    rect1.left_top.y,
                    rect2.left_top.y
            ) - Math.max(
                    rect1.right_bottom.y,
                    rect2.right_bottom.y
            );

            // Collision normal
            double nx = 0;
            double ny = 0;

            // Select the minimum penetration axis
            if (overlapX < overlapY) {
                nx = rect1.s.x < rect2.s.x ? 1 : -1;
            } else {
                ny = rect1.s.y < rect2.s.y ? 1 : -1;
            }

            // Relative velocity
            double dvx = rect2.v.x - rect1.v.x;
            double dvy = rect2.v.y - rect1.v.y;

            double vn = dvx * nx + dvy * ny;

            // Already separating
            if (vn >= 0) {
                return true;
            }

            // Inverse mass
            double invMass1 = rect1.fixed ? 0 : 1 / rect1.mass;
            double invMass2 = rect2.fixed ? 0 : 1 / rect2.mass;

            double invMassSum = invMass1 + invMass2;

            if (invMassSum == 0) {
                return true;
            }

            // Coefficient of restitution
            double e = Math.min(rect1.cor, rect2.cor);

            // Calculate impulse
            double j = -(1 + e) * vn / invMassSum;

            // Update velocities
            if (!rect1.fixed) {
                rect1.v.x -= j * nx * invMass1;
                rect1.v.y -= j * ny * invMass1;
            }

            if (!rect2.fixed) {
                rect2.v.x += j * nx * invMass2;
                rect2.v.y += j * ny * invMass2;
            }

            return true;
        }

        return false;
    }

    public static boolean check_collision(Body b1, Body b2) {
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