package ureca.ureca_java.CH12;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ELocalDateTimeTest {

    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now);

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy년 MM월 dd일 HH시 mm분 ss초");

        LocalDateTime plus1 = now.plusYears(1);
    }
}
