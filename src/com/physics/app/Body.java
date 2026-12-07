package com.pyhsics.app;


package com.pyhsics.app;

package com.pyhsics.app;

public class Body {
    public double cor; // coefficient of restitution
    public double mass;
    public String name;
    public boolean fixed = false;

    public State state;

    public Body(String name, double cor, double mass, State state) {
        this.name = name;
        this.cor = cor;
        this.mass = mass;
        this.state = state;
    }

    public void show() {
    }

    public void erase() {
    }

    public void step(double t) {
        if (!this.fixed) {
            // displacement: s = s0 + vt + 1/2 at²
            this.state.sx += this.state.vx * t
                    + 0.5 * this.state.ax * t * t;

            this.state.sy += this.state.vy * t
                    + 0.5 * this.state.ay * t * t;

            // velocity: v = v0 + at
            this.state.vx += this.state.ax * t;
            this.state.vy += this.state.ay * t;
        }
    }
}

package com.pyhsics.app;

public class Circle extends Body {

    public Circle(double cor, double mass, State state) {
        super("Circle", cor, mass, state);
    }

    @Override
    public void erase() {
        super.erase();
    }

    @Override
    public void show() {
        super.show();
    }
}

package com.pyhsics.app;

public class Rectangle extends Body {
    public State left_top;
    public State right_bottom;

    public Rectangle(double cor, double mass,
                     State left_top, State right_bottom) {

        super("Rectangle", cor, mass,
                new State(
                        (left_top.sx + right_bottom.sx) / 2,
                        (left_top.sy + right_bottom.sy) / 2,
                        0, 0, 0, 0
                ));

        this.left_top = left_top;
        this.right_bottom = right_bottom;
    }

    @Override
    public void erase() {
        super.erase();
    }

    @Override
    public void show() {
        super.show();
    }
}

package com.pyhsics.app;

public class Ground extends Rectangle {

    public Ground(double cor, State left_top, State right_bottom) {
        super(cor, 0, left_top, right_bottom);

        this.fixed = true;
    }

    @Override
    public void erase() {
        super.erase();
    }

    @Override
    public void show() {
        super.show();
    }
}