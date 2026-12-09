
package com.physics.app;

import javax.swing.*;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int w = 800, h = 600;
        World world = new World();

        JFrame frame = new JFrame("Physics Simulation");
        frame.setSize(w, h);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(world);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // 创建墙壁
        Rectangle[] walls = {
                new Rectangle(1, 0, new S(0, 0), new S(w, 20), new V(0, 0), new A(0, 0)),
                new Rectangle(1, 0, new S(0, h - 20), new S(w, h), new V(0, 0), new A(0, 0)),
                new Rectangle(1, 0, new S(0, 0), new S(20, h), new V(0, 0), new A(0, 0)),
                new Rectangle(1, 0, new S(w - 20, 0), new S(w, h), new V(0, 0), new A(0, 0))
        };

        for (Rectangle wall : walls) {
            wall.fixed = true;
            world.add(wall);
        }

        Random r = new Random();

        // 创建随机物体
        for (int i = 0; i < 20; i++) {
            double x = 30 + r.nextDouble() * 700;
            double y = 30 + r.nextDouble() * 500;
            V v = new V(r.nextDouble() * 10 - 5, r.nextDouble() * 10 - 5);
            A a = new A(0, 0);

            if (i < 10) {
                world.add(new Rectangle(1, 0.8,
                        new S(x, y), new S(x + 30, y + 30), v, a));
            } else {
                world.add(new Circle(0.9, 3,
                        new S(x, y), v, a, 15));
            }
        }

        world.init();

        int f = 600;
        // 启动模拟
        new Timer(1000 / f, e -> {
            world.step(1000 / f);
            world.repaint();
        }).start();
    }
}
