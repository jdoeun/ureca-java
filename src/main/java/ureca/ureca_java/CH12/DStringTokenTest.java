package ureca.ureca_java.CH12;

import java.util.StringTokenizer;

public class DStringTokenTest {

    public static void main(String[] args) {
        String origin = new String("hi hello how are you nice to meet you");

        String[] sArr = origin.split(" ");
        for (int i = 0; i < sArr.length; i++) {
            System.out.println(sArr[i]);
        }
        System.out.println("origin : " + origin);

        StringTokenizer st = new StringTokenizer(origin, " ");
        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
    }
}
