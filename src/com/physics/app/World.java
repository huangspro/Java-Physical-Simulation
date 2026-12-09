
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
        listen();
        init();
    }

    public void listen() {
        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                if (e.getButton() == java.awt.event.MouseEvent.BUTTON1) {
                    // 左键创建 Circle
                    createCircle(e.getX(), e.getY());
                } else if (e.getButton() == java.awt.event.MouseEvent.BUTTON3) {
                    // 右键创建 Rectangle
                    createRectangle(e.getX(), e.getY());
                }
            }
        });
    }

    // 添加物体
    public void add(Body body) {
        bodies.add(body);
    }

    // 初始化世界
    public void init() {
        bodies.clear();

        createWalls();

        if (gravity)
            for (Body body : bodies)
                body.a.y = this.gravity ? 0.0001 : 0;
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

    // 根据鼠标位置创建矩形
    private void createRectangle(double x, double y) {
        V v = new V(0, 0);

        A a = new A(0, gravity ? 0.0001 : 0);

        Rectangle rectangle = new Rectangle(1, 0.8, new S(x - 15, y - 15), new S(x + 15, y + 15), v, a);

        add(rectangle);
        repaint();
    }

    // 根据鼠标位置创建圆形
    private void createCircle(double x, double y) {

        V v = new V(0, 0);

        A a = new A(0, gravity ? 0.0001 : 0);

        Circle circle = new Circle(1, 3, new S(x, y), v, a, 15);

        add(circle);
        repaint();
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
                        bodies.get(j));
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
        g2.drawString("Bodies: " + (bodies.size() - 4), 20, 55);
        g2.drawString("Gravity: " + gravity, 20, 80);

        g2.dispose();
    }
}
