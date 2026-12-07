package com.pyhsics.app;

import java.util.ArrayList;
import com.physics.app.Body;

public World{
    public ArrayList<Body> bodies = new ArrayList<>();

    public add(Body body){
        this.Body.add(body);
    }

    public step(){
        for(Body body : this.bodys){
            check_collision();
            body.erase();
            body.step();
            body.show();
        }
    }

    public void check_collision(){
        for(Body i : bodies){
            for(Body j : bodies){
                if(i == j)continue;
                Utils.check_collision(i, j);
            }
        }
    }
}