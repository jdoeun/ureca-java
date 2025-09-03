package ureca.ureca_java.CH13;

/**
 * 자료형 매개 변수 : 여러 참조 자료형으로 대체될 수 있는 부분을 하나의 문자로 표현한 것
 * T : Data Type
 * <> : 다이아몬드 지시자
 * 와일드 카드 : E, K, V, T, N
 */
public class AGenericTest2 {

    public static void main(String[] args) {
        AAllType<Integer> allInt = new AAllType<>();
        allInt.setMember(Integer.valueOf(777));
        System.out.println(allInt.getMember());

        AAllType<String> allStr = new AAllType<>();
        allStr.setMember(new String("hello"));
        System.out.println(allStr.getMember());

    }
}
