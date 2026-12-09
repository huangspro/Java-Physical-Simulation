
package com.physics.app;

import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;
import java.awt.*;

public class World extends JPanel {

    public boolean gravity = true;
    public ArrayList<Body> bodies = new ArrayList<>();


    private final int width;
    private final int height;

    private final int fps = 600;
    private Timer timer;

    public World(int width, int height) {
        this.width = width;
        this.height = height;

        setPreferredSize(new Dimension(width, height));
        setBackground(Color.WHITE);

        init();
    }

    // 添加物体
    public void add(Body body) {
        bodies.add(body);
    }

    // 初始化世界
    public void init() {
        bodies.clear();

        createWalls();
        createRandomBodies();

        if (gravity) {
            for (Body body : bodies) {
                body.a.y = 0;
            }
        }
    }

    // 创建墙壁
    private void createWalls() {
        Rectangle[] walls = {
            new Rectangle(1, 0,
                    new S(0, 0), new S(width, 10),
                    new V(0, 0), new A(0, 0)),

            new Rectangle(1, 0,
                    new S(0, height - 10), new S(width, height),
                    new V(0, 0), new A(0, 0)),

            new Rectangle(1, 0,
                    new S(0, 0), new S(10, height),
                    new V(0, 0), new A(0, 0)),

            new Rectangle(1, 0,
                    new S(width - 10, 0), new S(width, height),
                    new V(0, 0), new A(0, 0))
        };

        for (Rectangle wall : walls) {
            wall.fixed = true;
            add(wall);
        }
    }

    // 创建随机物体
    private void createRandomBodies() {
        Random r = new Random();

        for (int i = 0; i < 20; i++) {
            double x = 30 + r.nextDouble() * (width - 100);
            double y = 30 + r.nextDouble() * (height - 100);

            V v = new V(
                    r.nextDouble() * 10 - 5,
                    r.nextDouble() * 10 - 5
            );

            A a = new A(0, 0);

            if (i < 10) {
                add(new Rectangle(
                        1, 0.8,
                        new S(x, y),
                        new S(x + 30, y + 30),
                        v, a
                ));
            } else {
                add(new Circle(
                        0.9, 3,
                        new S(x, y),
                        v, a, 15
                ));
            }
        }
    }

    // 启动模拟
    public void start() {
        if (timer != null && timer.isRunning()) {
            return;
        }

        timer = new Timer(1000 / fps, e -> {
            step(1000.0 / fps);
        });

        timer.start();
    }

    // 暂停模拟
    public void stop() {
        if (timer != null) {
            timer.stop();
        }
    }

    // 物理更新
    public void step(double t) {
        check_collision();

        for (Body body : bodies) {
            body.step(t);
        }

        repaint();
    }

    // 碰撞检测
    public void check_collision() {
        for (int i = 0; i < bodies.size(); i++) {
            for (int j = i + 1; j < bodies.size(); j++) {
                Utils.check_collision(
                        bodies.get(i),
                        bodies.get(j)
                );
            }
        }
    }

    // 绘制世界
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        for (Body body : bodies) {
            body.draw(g2);
        }

        // Debug 信息
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 16));

        g2.drawString("fps: " + fps, 20, 30);
        g2.drawString("Bodies: " + bodies.size(), 20, 55);
        g2.drawString("Gravity: " + gravity, 20, 80);

        g2.dispose();
    }
}
