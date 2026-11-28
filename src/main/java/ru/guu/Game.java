package ru.guu;

import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import java.util.*;

public class Game {
    public static final int WIDTH=800, HEIGHT=600;
    private static final int SIZE=30, STEP=20;
    private double x=WIDTH/2.0-SIZE/2.0, y=HEIGHT/2.0-SIZE/2.0;
    private final Rectangle player=new Rectangle(SIZE,SIZE,Color.BLUE);
    private final List<Rectangle> obstacles=new ArrayList<>();
    private final Random random=new Random();
    private int score=0, collisions=0;

    public Game() {
        player.setX(x); player.setY(y); createObstacles();
    }
    private void createObstacles() {
        int attempts=0;
        while(obstacles.size()<8 && attempts<500) {
            attempts++;
            double ox=random.nextInt(WIDTH-35), oy=random.nextInt(HEIGHT-35);
            if(Math.abs(ox-x)<65 && Math.abs(oy-y)<65) continue;
            Rectangle r=new Rectangle(30,30,Color.RED);
            r.setX(ox); r.setY(oy); obstacles.add(r);
        }
    }
    public Rectangle getPlayer(){ return player; }
    public List<Rectangle> getObstacles(){ return obstacles; }
    public int getScore(){ return score; }
    public int getCollisions(){ return collisions; }

    public void handleKeyPress(KeyCode key) {
        double oldX=x, oldY=y;
        if(key==KeyCode.UP) y=Math.max(0,y-STEP);
        else if(key==KeyCode.DOWN) y=Math.min(HEIGHT-SIZE,y+STEP);
        else if(key==KeyCode.LEFT) x=Math.max(0,x-STEP);
        else if(key==KeyCode.RIGHT) x=Math.min(WIDTH-SIZE,x+STEP);
        if(x==oldX && y==oldY) return;
        player.setX(x); player.setY(y);
        for(Rectangle obstacle:obstacles) {
            if(player.getBoundsInParent().intersects(obstacle.getBoundsInParent())) {
                collisions++; reset(); return;
            }
        }
        score++;
    }
    public void reset() {
        x=WIDTH/2.0-SIZE/2.0; y=HEIGHT/2.0-SIZE/2.0;
        player.setX(x); player.setY(y); score=0;
    }
    public void restart(){ reset(); }
}
