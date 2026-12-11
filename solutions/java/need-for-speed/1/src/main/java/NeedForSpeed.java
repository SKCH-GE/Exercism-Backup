class NeedForSpeed {

    public int speed = 0;
    public int batteryDrain = 0;
    public int distance = 0;
    public int batteryCharge = 100;
    
    NeedForSpeed(int speed, int batteryDrain) {
        this.speed = speed;
        this.batteryDrain = batteryDrain;
    }

    public boolean batteryDrained() {
        return batteryCharge < batteryDrain;
    }

    public int distanceDriven() {
        return this.distance;
    }

    public void drive() {
        if (batteryCharge >= batteryDrain){
            this.distance = this.distance + this.speed;
            this.batteryCharge = this.batteryCharge - this.batteryDrain;
        }
    }

    public static NeedForSpeed nitro() {
        return new NeedForSpeed(50,4);
    }
}

class RaceTrack {
    private int distance;
    RaceTrack(int distance) {
        this.distance = distance;
    }

    public boolean canFinishRace(NeedForSpeed car) {
         int drivesNeeded = distance / car.speed;

    if (distance % car.speed != 0) {
        drivesNeeded++;
    }
        int batteryRemaining = car.batteryCharge - drivesNeeded*car.batteryDrain;
        return batteryRemaining >= 0;
    }
}
