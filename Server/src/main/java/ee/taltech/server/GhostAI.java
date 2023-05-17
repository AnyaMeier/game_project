package ee.taltech.server;

import java.util.Comparator;
import java.util.Timer;
import java.util.TimerTask;

import static java.lang.Math.*;

public class GhostAI {

    private float current_x = 300;
    private float current_y = 2700;

    private float previous_x = 300;
    private float previous_y = 2700;
    private Timer timer;
    private String animationMovement = "flyingRight";

    private ServerLogic serverLogic;

    private SurvivorData survivorWithMostCandles;

    public GhostAI(ServerLogic serverLogic) {
        this.serverLogic = serverLogic;
    }

    private void calculatePath() {
        if (serverLogic.isGameIsOn()) {
            survivorWithMostCandles = serverLogic.findSurvivorWithMostCandles();
            double distance = Math.sqrt(Math.pow((survivorWithMostCandles.getY() - current_y), 2)
                    + Math.pow((survivorWithMostCandles.getX() - current_x), 2));
            if (distance > 1) {
                double angle = atan((survivorWithMostCandles.getY() - current_y)
                        / (survivorWithMostCandles.getX() - current_x));
                previous_x = current_x;
                if (survivorWithMostCandles.getX() >= current_x) {
                    current_x = (float) (current_x + Math.cos(angle));
                    current_y = (float) (current_y + Math.sin(angle));
                } else {
                    current_x = (float) (current_x - Math.cos(angle));
                    current_y = (float) (current_y - Math.sin(angle));
                }

                if (previous_x <= current_x) {
                    animationMovement = "flyingRight";
                } else {
                    animationMovement = "flyingLeft";
                }
            } else if (previous_x <= current_x) {
                animationMovement = "attackingRight";
                serverLogic.killPlayer(survivorWithMostCandles.getId());
            } else {
                animationMovement = "attackingLeft";
                serverLogic.killPlayer(survivorWithMostCandles.getId());
            }
            serverLogic.sendGhostData(current_x, current_y, animationMovement);
        }
    }


    public void startGhost() {
        timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                calculatePath();
            }
        };
        timer.scheduleAtFixedRate(task, 25, 25);
    }

    public void stopGhost() {
        current_x = 300;
        current_y = 2700;
        if (timer != null) {
            timer.cancel();
        }
    }
}
