public class ExperimentalRemoteControlCar implements RemoteControlCar {
    private int dTravelled = 0;
    @Override
    public void drive() {
        dTravelled += 20;
    }
    @Override
    public int getDistanceTravelled() {
        return dTravelled;
    }
}