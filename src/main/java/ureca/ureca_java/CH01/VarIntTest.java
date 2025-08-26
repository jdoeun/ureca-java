package ureca.ureca_java.CH01;

public class VarIntTest {

    // 멤버 변수 자동 초기화 (객체 생성 시 자동 값 대입)
    static int memVar; // 정수는 0으로 자동 초기화
    static double doVar; // 실수는 0.0으로 자동 초기화
    static boolean boolVar; // 논리형은 false로 자동 초기화
    static char chVar; // 문자는 공백으로 자동 초기화

    public static void main(String[] args) {
        int localVar;

        System.out.println(memVar);
//        System.out.println(localVar); // error - 초기화 안됨
    }

}
