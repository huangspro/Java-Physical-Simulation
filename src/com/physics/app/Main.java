package com.physics.app;

import javax.swing.*;

public class Main {

    public static int frequence = 60;

    public static void main(String args[]) {

        JFrame frame = new JFrame("Physics Simulation");

        World world = new World();

        frame.setContentPane(world);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        world.add(new Circle(
                1, 1,
                new S(0, 0),
                new V(10, 20),
                new A(0, 0),
                10));
        world.add(new Rectangle(
                1, 1,
                new S(0, 100),
                new S(500, 150),
                new V(0, 0),
                new A(0, 0)
                ));

        world.init();

        double dt = 0.01;

        Timer timer = new Timer(1000 / frequence, e -> {
            world.step(dt);
        });

        timer.start();
    }
}