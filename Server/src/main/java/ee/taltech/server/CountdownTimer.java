package ee.taltech.server;

import java.util.Timer;
import java.util.TimerTask;

public class CountdownTimer {
    private static int interval;
    private static Timer timer;
    private ServerLogic serverLogic;

    public CountdownTimer(ServerLogic serverLogic) {
        this.serverLogic = serverLogic;
    }


    public void startTimer() {
        interval = 180;
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                setInterval();
            }
        }, 1000, 1000);
    }

    private void setInterval() {
        this.serverLogic.updateTime(interval);
        if (interval == 0) {
            timer.cancel();
        }
        interval--;
    }

}
