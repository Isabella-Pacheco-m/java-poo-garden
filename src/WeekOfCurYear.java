import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.WeekFields;

public class WeekOfCurYear {
    public int getWeekOfYear(){
        LocalDate instance = LocalDate.now();
        int week = instance.get(WeekFields.ISO.weekOfWeekBasedYear());
        return week;
    }

    public boolean isLastDayOfWeek(LocalDate date) {
        return date.getDayOfWeek() == DayOfWeek.SUNDAY;
    }
}
