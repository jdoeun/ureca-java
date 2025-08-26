package ureca.ureca_java.CH01;

public class VarWhereTest {

    public static void main(String[] args) {
        int var1 = 777;
        {
            int var2 = 999;
            System.out.println("var1 : " + var1);
            System.out.println("var2 : " + var2);
        }
        System.out.println(var1);
        // 지역 변수는 자신을 둘러싼 {} 안에서만 의미를 갖는다.
//        System.out.println(var2); // error
        {
            int Var2 = 555;
        }
    }
}
