
package com.physics.app;

public class Utils {

    public static double dis(double x1, double y1, double x2, double y2) {
        return Math.hypot(x1 - x2, y1 - y2);
    }

    public static double dis(Body a, Body b) {
        return dis(a.s.x, a.s.y, b.s.x, b.s.y);
    }

    public static boolean check_circle_rectangle(Body c, Body r) {
        if (!(c instanceof Circle) || !(r instanceof Rectangle)) return false;

        Circle a = (Circle) c;
        Rectangle b = (Rectangle) r;

        double x = Math.max(b.left_top.x, Math.min(a.s.x, b.right_bottom.x));
        double y = Math.max(b.left_top.y, Math.min(a.s.y, b.right_bottom.y));
        double dx = x - a.s.x, dy = y - a.s.y;
        double d2 = dx * dx + dy * dy;

        if (d2 > a.r * a.r) return false;

        double nx, ny, p;

        if (d2 > 1e-18) {
            double d = Math.sqrt(d2);
            nx = dx / d;
            ny = dy / d;
            p = a.r - d;
        } else {
            double l = a.s.x - b.left_top.x;
            double r2 = b.right_bottom.x - a.s.x;
            double t = a.s.y - b.left_top.y;
            double bt = b.right_bottom.y - a.s.y;
            double m = Math.min(Math.min(l, r2), Math.min(t, bt));

            nx = m == l ? -1 : m == r2 ? 1 : 0;
            ny = m == t ? -1 : m == bt ? 1 : 0;
            p = a.r + m;
        }

        double i1 = a.fixed ? 0 : 1.0 / a.mass;
        double i2 = b.fixed ? 0 : 1.0 / b.mass;
        double sum = i1 + i2;

        if (sum == 0) return true;

        double vn = (b.v.x - a.v.x) * nx + (b.v.y - a.v.y) * ny;

        if (vn < -0.001) {
            double j = -(1 + Math.min(a.cor, b.cor)) * vn / sum;
            if (!a.fixed) {
                a.v.x -= j * nx * i1;
                a.v.y -= j * ny * i1;
            }
            if (!b.fixed) {
                b.v.x += j * nx * i2;
                b.v.y += j * ny * i2;
            }
        }

        double correction = Math.max(p - 0.01, 0) * 0.8 / sum;

        if (!a.fixed) {
            a.s.x -= correction * nx * i1;
            a.s.y -= correction * ny * i1;
        }
        if (!b.fixed) {
            b.s.x += correction * nx * i2;
            b.s.y += correction * ny * i2;
        }

        return true;
    }

    public static boolean check_circle_circle(Body c1, Body c2) {
        Circle a = (Circle) c1, b = (Circle) c2;

        double dx = b.s.x - a.s.x, dy = b.s.y - a.s.y;
        double rs = a.r + b.r;
        double d2 = dx * dx + dy * dy;

        if (d2 > rs * rs) return false;

        double d = Math.sqrt(d2);
        double nx = d > 1e-8 ? dx / d : 1;
        double ny = d > 1e-8 ? dy / d : 0;

        double vn = (b.v.x - a.v.x) * nx + (b.v.y - a.v.y) * ny;

        double i1 = 1.0 / a.mass, i2 = 1.0 / b.mass;

        if (vn < 0) {
            double j = -(1 + Math.min(a.cor, b.cor)) * vn / (i1 + i2);
            a.v.x -= j * nx * i1;
            a.v.y -= j * ny * i1;
            b.v.x += j * nx * i2;
            b.v.y += j * ny * i2;
        }

        double correction = Math.max(rs - d - 0.01, 0) * 0.8 / (i1 + i2);

        a.s.x -= correction * nx * i1;
        a.s.y -= correction * ny * i1;
        b.s.x += correction * nx * i2;
        b.s.y += correction * ny * i2;

        return true;
    }

    public static boolean check_rectangle_rectangle(Body c, Body r) {
        if (!(c instanceof Rectangle) || !(r instanceof Rectangle)) return false;

        Rectangle a = (Rectangle) c, b = (Rectangle) r;

        double ox = Math.min(a.right_bottom.x, b.right_bottom.x)
                - Math.max(a.left_top.x, b.left_top.x);
        double oy = Math.min(a.right_bottom.y, b.right_bottom.y)
                - Math.max(a.left_top.y, b.left_top.y);

        if (ox <= 0 || oy <= 0) return false;

        double nx = ox < oy ? (b.s.x > a.s.x ? 1 : -1) : 0;
        double ny = ox < oy ? 0 : (b.s.y > a.s.y ? 1 : -1);

        double i1 = a.fixed ? 0 : 1.0 / a.mass;
        double i2 = b.fixed ? 0 : 1.0 / b.mass;
        double sum = i1 + i2;

        if (sum == 0) return true;

        double vn = (b.v.x - a.v.x) * nx + (b.v.y - a.v.y) * ny;

        if (vn < 0) {
            double j = -(1 + Math.min(a.cor, b.cor)) * vn / sum;
            if (!a.fixed) {
                a.v.x -= j * nx * i1;
                a.v.y -= j * ny * i1;
            }
            if (!b.fixed) {
                b.v.x += j * nx * i2;
                b.v.y += j * ny * i2;
            }
        }

        double correction = Math.max(Math.min(ox, oy) - 0.001, 0) / sum;

        if (!a.fixed) {
            a.s.x -= nx * correction * i1;
            a.s.y -= ny * correction * i1;
        }
        if (!b.fixed) {
            b.s.x += nx * correction * i2;
            b.s.y += ny * correction * i2;
        }

        return true;
    }

    public static boolean check_collision(Body a, Body b) {
        if (a instanceof Circle && b instanceof Circle)
            return check_circle_circle(a, b);

        if (a instanceof Circle && b instanceof Rectangle)
            return check_circle_rectangle(a, b);

        if (a instanceof Rectangle && b instanceof Circle)
            return check_circle_rectangle(b, a);

        if (a instanceof Rectangle && b instanceof Rectangle)
            return check_rectangle_rectangle(a, b);

        return false;
    }
}
