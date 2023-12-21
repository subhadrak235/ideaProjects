import java.time.LocalDate;
import java.time.LocalTime;

public class DateTimeAPI {
public static void main(String[] args) {
LocalTime time = LocalTime.now();
LocalDate date = LocalDate.now();
 System.out.println("The current time is: " + time.getHour()+":"+time.getMinute()+":"+time.getSecond());
 System.out.println("The current date is: " + date);
 System.out.println("The current Day is:"+date.getDayOfWeek());
}
}