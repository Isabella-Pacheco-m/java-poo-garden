import java.util.*;
import java.time.LocalDate;

class WateringData {
    Plant plant;
    Map<Integer, Integer> weeklyHistory = new HashMap<>();
    LocalDate lastWatered;

    public WateringData( Plant plantName, Integer week, Integer counter, LocalDate dateWatered ){
        plant = plantName;
        weeklyHistory.put(week, counter);
        lastWatered = dateWatered;
    }

    public void setLastWatered(LocalDate lastWatered) {
        this.lastWatered = lastWatered;
    }

    public void setWeeklyHistory(Map<Integer, Integer> weeklyHistory) {
        this.weeklyHistory = weeklyHistory;
    }

    public LocalDate getLastWatered() {
        return lastWatered;
    }

    public Map<Integer, Integer> getWeeklyHistory() {
        return weeklyHistory;
    }
}
