public class Lasagna {

    public int expectedMinutesInOven() {
        return 40;
    }

    public int remainingMinutesInOven(int currentTime) {
        return (expectedMinutesInOven() - currentTime);
    }

    public int preparationTimeInMinutes(int layerCount) {
        int layerPrepDuration = 2;
        return (layerCount * layerPrepDuration);
    }

    public int totalTimeInMinutes(int amountLayers, int actualMinutes) {
        return (preparationTimeInMinutes(amountLayers) + actualMinutes);
    }
}
