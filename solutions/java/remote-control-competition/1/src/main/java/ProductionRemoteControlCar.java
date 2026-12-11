public class ProductionRemoteControlCar
        implements RemoteControlCar, Comparable<ProductionRemoteControlCar> {
    private int dTravelled = 0;
    private int numberOfVictories = 0;
    @Override
    public void drive() {
        dTravelled += 10;
    }
    @Override
    public int getDistanceTravelled() {
        return dTravelled;
    }
    public void setNumberOfVictories(int victories) {
        this.numberOfVictories = victories;
    }
    public int getNumberOfVictories() {
        return numberOfVictories;
    }
    @Override
    public int compareTo(ProductionRemoteControlCar other) {
        return Integer.compare(other.numberOfVictories, this.numberOfVictories);
    }
}