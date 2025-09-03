package ureca.ureca_java.CH08;

interface Inter1{
    int var1 = 7; // 인터페이스에서 변수를 선언하면 무조건 상수가 된다.
//    void method1(); // error - 일반 메소드는 안됨

    void method2(); // 메소드를 선언하면 자동으로 public abstract가 붙는다.

    default void method3() {} // 인터페이스 안에서 구현 코드 작성 가능. 구현 클래스에서 선택적으로 오버라이딩 가능.
    static void method4() {} // 구현 클래스에서 오버라이드 불가능.
    private void method5() {} // 같은 인터페이스 안의 다른 default 메소드에서만 재사용 가능. 외부 클래스나 구현체에서는 접근 불가.
    private static void method6() {} // 같은 인터페이스 안의 다른 static 메소드에서만 재사용 가능. 외부나 구현체에서는 접근 불가.
    }

public class AInterfaceTest {

    public static void main(String[] args) {
//        Inter1 i = new Inter1(); // error - 인터페이스는 객체 생성 불가
//        Inter1.method3(); // error

    }
}
