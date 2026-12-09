public class CarsAssemble {
    private int CARS_PER_HOUR = 221;
    private int speed = 1;
    private double sRate = 0.0;
    
    public double productionRatePerHour(int speed) {
        if (speed >= 1 && speed <= 4) {
            sRate = 1.0;
        } else if (speed > 4 && speed <= 8) {
            sRate = 0.9;
        } else if (speed == 9) {
            sRate = 0.8;
        } else if (speed == 10) {
            sRate = 0.77;
        } else sRate = 0.0;
        return CARS_PER_HOUR * speed * sRate;
    }
    public int workingItemsPerMinute(int speed) {
        return (int) Math.floor(productionRatePerHour(speed) / 60);
    }
}