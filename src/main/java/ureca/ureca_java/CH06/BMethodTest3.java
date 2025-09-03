package ureca.ureca_java.CH06;

public class BMethodTest3 {

    public boolean statusFlag; // 기본 false

    public static void main(String[] args) {
        BMethodTest3 test = new BMethodTest3();
        test.sum1(777,888);
        System.out.println("flag after sum1: " + test.statusFlag);
    }

    public void sum1(int a, int b) {

        System.out.println("sum1 : " +  (a + b));
        statusFlag = true;
    }

    public int sum2(int a, int b) {
        return a + b;
    }

}
