package ureca.ureca_java.CH12;

public class AObjectTest {

    public static void main(String[] args) {
        Object o1 = new Object(); // 자바 모든 클래스의 조상
        Object o2 = new Object();
        System.out.println(o1.equals(o2)); // false
        System.out.println(o1.toString()); // ureca.ureca_java.CH12.AObjectTest@15db9742
        System.out.println(o1.hashCode());

        Object[] oArr = new Object[4];
        oArr[0] = new ASaram("이순신"); // heterogeneous collection
        oArr[1] = new ASaram("이순신"); // Object는 모든 객체의 최상위 부모이다.
        oArr[2] = new APlants();
        oArr[3] = new APlants();

        for (int i = 0; i < oArr.length; i++) {
            System.out.println(i + " : " + oArr[i].toString());
            System.out.println(i + " : " + oArr[i].hashCode());
        }
        System.out.println(oArr[0].equals(oArr[1]));
    }
}
