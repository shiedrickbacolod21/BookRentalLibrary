package test;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
//import java.time.temporal.TemporalAccessor;

public class DateTime {

    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2025, Month.DECEMBER, 11);
        LocalTime time = LocalTime.of(16, 37, 34);
        LocalDateTime dateTime = LocalDateTime.of(date, time);
        
        DateTimeFormatter shortDateTime = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT);
        
        System.out.println(date .format(DateTimeFormatter.ISO_LOCAL_DATE));
        System.out.println(time.format(DateTimeFormatter.ISO_LOCAL_TIME));
//        System.out.println(dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

//        TemporalAccessor dateTime = null;
        System.out.println(shortDateTime.format(dateTime)); // 1/20/20
        
        System.out.println(date.getDayOfWeek());
        System.out.println(date.getMonth());

        System.out.println(date.getYear()); 

        System.out.println(date.getDayOfYear());
        System.out.println("");
        
        DateTimeFormatter f = DateTimeFormatter.ofPattern("MM-dd-yyyy");
        LocalDate today = LocalDate.now();
        String formattedDate = today.format(f);
//        LocalTime time1 = LocalTime.parse("11:22");

        System.out.println("Format date: "+formattedDate);
//        System.out.println(time1);
    }

}
