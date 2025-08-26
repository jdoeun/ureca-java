package ureca.ureca_java.CH01;

public class EqualTest {

    public static void main(String[] args) {
        // primitive data type
        int a = 7, b = 7;
        System.out.println(a == b); // true - 내용 비교

        // object data type
        String str1 = new String("hi");
        String str2 = new String("hi");
        System.out.println(str1 == str2); // false - 위치값 비교
        System.out.println("String 내용 비교 : " + str1.equals(str2)); // true - 내용 비교

        String s3 = new String("HI");
        System.out.println("String 내용 비교 2 : " + str1.equals(s3)); // false - 내용 비교
        System.out.println("String 내용 비교 3 : " + str1.equalsIgnoreCase(s3)); // true - 대소문자 구분 없이 내용 비교

        String s4 = "hello", s5 = "hello";
        System.out.println(s4 == s5); // true - 위치값 비교
    }

}
