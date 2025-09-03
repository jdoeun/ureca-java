package ureca.ureca_java.CH06;

public class BMethodTest4 {

    public static void main(String[] args) {

        // BMethodTest4가 BMethodTest3를 사용하는 관계
        BMethodTest3 test = new BMethodTest3();
        System.out.println(test.statusFlag);

        test.sum1(123, 456);
        System.out.println(test.statusFlag);

        int c = test.sum2(321, 654);
        System.out.println(c);

    }
}
