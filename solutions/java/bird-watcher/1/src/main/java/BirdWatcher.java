
class BirdWatcher {
    private final int[] birdsPerDay;

    public BirdWatcher(int[] birdsPerDay) {
        this.birdsPerDay = birdsPerDay.clone();
    }

    public int[] getLastWeek() {
        return birdsPerDay;
    }

    public int getToday() {
        return birdsPerDay[birdsPerDay.length-1];
    }

    public void incrementTodaysCount() {
        this.birdsPerDay[birdsPerDay.length-1]  += 1;
    }

    public boolean hasDayWithoutBirds() {
        boolean isDayNoBirds = false;
        for (int day: birdsPerDay) {
            if (day == 0)
                isDayNoBirds = true;
        }
        return isDayNoBirds;
    }

    public int getCountForFirstDays(int numberOfDays) {
        int totalBirds = 0;
        for (int i = 0; i < numberOfDays && i < birdsPerDay.length; i++) {
            totalBirds += birdsPerDay[i];
        }
        return totalBirds;
    }

    public int getBusyDays() {
        int busyDaysCount = 0;
        for (int day: birdsPerDay) {
            if (day >= 5) {
                busyDaysCount++;
            }
        }
        return busyDaysCount;
    }
}
