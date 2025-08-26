package ureca.ureca_java.CH03;

/**
 * WrapperTest : primitive data type을 객체로 다루기위해 만들어진 클래스
 * byte : Byte
 * short : Short
 * int : Integer
 * long : Long
 * char : Character
 * float : Float
 * double : Double
 * boolean : Boolean
 */
public class WrapperTest {

    public static void main(String[] args) {
//        Integer iVar = new Integer(100); 권장하지 않음
        Integer iVar = Integer.valueOf(100); // 권장
        System.out.println(iVar);

        Integer iVar2 = Integer.valueOf("200");
        System.out.println(iVar + iVar2); // 객체지만 단순한 연산은 사용 가능

        String s = "12345";
        int intVar = Integer.parseInt(s); // 문자열을 숫자로 변환
        System.out.println(intVar);

        byte b = iVar.byteValue();
        short sh = iVar.shortValue();
        long lo = iVar.longValue();
        float fl = iVar.floatValue();
        double dou = iVar.doubleValue();
        System.out.printf("b : %d, sh : %d, lo : %d, fl : %f, dou : %f", b, sh, lo, fl, dou);
    }
}
