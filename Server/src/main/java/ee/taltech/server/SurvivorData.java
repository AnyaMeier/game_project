package ee.taltech.server;

public class SurvivorData {
    private int id;
    private float x;
    private float y;
    private float candlesCollected = 0;
    public SurvivorData(int id, float x, float y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }


    public float getCandlesCollected() {
        return candlesCollected;
    }

    public void incrementCollectedCandles() {
        this.candlesCollected++;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public int getId() {
        return id;
    }
}
