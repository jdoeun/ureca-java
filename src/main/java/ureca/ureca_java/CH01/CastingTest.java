package ureca.ureca_java.CH01;

/*
 * Data Type Casting
 * Promotion : 자동/묵시적 형태 변환 : 작은 데이터 -> 큰 데이터 타입
 * Demotion : 강제/명시적 형태 변환 : 큰 데이터 -> 작은 데이터 타입
 */
public class CastingTest {

    public static void main(String[] args) {
        byte byteVar = 127; // byte -128 ~ 127
        int intVar = byteVar; // 묵시적

        int intVar2  = 127;
        byte byteVar2 = (byte) intVar2; // 명시적

        int intVar5 = 128;
        byte byteVar3 = (byte) intVar5; // 명시적 형변환은 Data 손실 가능성 생김
        System.out.println("byteVar3 : " + byteVar3); // -128

        char chVar = 'Z';
        int intVar6 = chVar;
        System.out.println("intVar6 : " + intVar6); // 90
        System.out.println("(char) 122 : " + (char) 122); // z

        // 정수의 사칙 연산 결과는 int가 된다.
        byte byteVar4 = 7, byteVar5 = 8;
        byte byteVar6 = (byte) (byteVar4 + byteVar5); // 명시적
        int intVar7 = byteVar4 + byteVar5;
        System.out.println("intVar7 : " + intVar7);

        // long 변수 선언시, L 또는 l이 없으면 int
        long longVar = 123L, longVar2 = 456L;
//        long longVar3 = 10000000000; // error - int 인식
        long longVar4 = 10000000000L; // long 인식

        // float 변수 선언시, F 또는 f가 없으면 double
        float floatVar = 0.123F, floatVar2 = 0.456F;
    }

}
