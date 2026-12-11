public class Lasagna {
    // TODO: define the 'expectedMinutesInOven()' method
    public int expectedMinutesInOven() {
        return 40;
    }
    // TODO: define the 'remainingMinutesInOven()' method
    public int remainingMinutesInOven(int currentTime) {
        return (expectedMinutesInOven() - currentTime);
    }
    // TODO: define the 'preparationTimeInMinutes()' method
    public int preparationTimeInMinutes(int layerCount) {
        int layerPrepDuration = 2;
        return (layerCount * layerPrepDuration);
    }
    // TODO: define the 'totalTimeInMinutes()' method
    public int totalTimeInMinutes(int amountLayers, int actualMinutes) {
        return (preparationTimeInMinutes(amountLayers) + actualMinutes);
    }
}
