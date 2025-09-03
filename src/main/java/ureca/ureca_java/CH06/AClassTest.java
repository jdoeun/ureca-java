package ureca.ureca_java.CH06;

public class AClassTest {

    int i = 7;
    String s = new String("hi");
    static int i2 = 7;
    static String s2 = new String("hi");

    public static void main(String[] args) {
//        System.out.println(i); // error - static에서 non-static 접근 불가
//        System.out.println(s); // error - i, s는 메모리에 없음

        System.out.println(i2);
        System.out.println(s2); // i2, s2는 메모리에 있음

        AClassTest test = new AClassTest();
        System.out.println(test.i);
        System.out.println(test.s); // 메모리에 올라간 test 내부의 i와 s 접근
    }

}
