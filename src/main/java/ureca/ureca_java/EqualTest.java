package ureca.ureca_java;

public class EqualTest {

    public static void main(String[] args) {
        // primitive data type
        int a = 7, b = 7;
        System.out.println(a == b); // true - 내용 비교

        // object data type
        String str1 = new String("Hello");
        String str2 = new String("Hello");
        System.out.println(str1 == str2); // false - 주소 비교
    }

}
