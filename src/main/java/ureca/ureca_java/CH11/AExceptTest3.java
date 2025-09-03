package ureca.ureca_java.CH11;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class AExceptTest3 {

    public static void main(String[] args) {

        // try-with-resources
        // Exception 발생 여부와 관계 없이 자동으로 resource close.
        try (FileReader reader = new FileReader("C:/Users/gram/Desktop/Ureca/ureca_java/src/main/java/ureca/ureca_java/CH01/Start.java")){

        } catch (FileNotFoundException e) {
            System.out.println("파일이 존재하지 않습니다.");
        } catch (IOException e) {
            System.out.println("파일 입출력 오류입니다.");
        }

    }
}
