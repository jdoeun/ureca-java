package ureca.ureca_java.CH06;

public class BMethodTest5 {

    public void method() {
    }

//    public void method() {} // error - 일반적으로 동일한 메소드를 만들 수 없다

    /* 오버로딩(Overloading)
     *  - 동일한 이름의 메소드를 여러 개 정의하는 것
     *  - 매개변수의 타입, 개수, 순서가 달라야 함
     *  - 리턴 타입은 상관 없음
     */
    public void sum(int a, int b) {}

    //    public int sum(int a, int b) {} // error - 리턴 타입이 다르다고 다른 메소드 X
    public void sum(int a, int b, int c) {
    }

    public void sum(double a, double b) {

    }
}
