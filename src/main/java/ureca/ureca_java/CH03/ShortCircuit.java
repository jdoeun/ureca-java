package ureca.ureca_java.CH03;

public class ShortCircuit {

    public static void main(String[] args) {
//        if (1 < 2 | (5 / 0) < 2) { // 0으로 나누기 오류 발생
//            System.out.println("| TRUE");
//        }

        /* Short-Circuit Evaluation
         * 논리 연산자 &&(and), ||(or)에서 발생
         * 왼쪽 항의 결과에 따라 오른쪽 항의 평가를 수행하지 않는 것
         *
         * && : 왼쪽이 false이면 오른쪽을 평가하지 않음
         * || : 왼쪽이 true이면 오른쪽을 평가하지 않음
         */
        if (1 < 2 || (5 / 0) < 2) { // Short-Circuit 발생, 오류 없음
            System.out.println("|| TRUE");
        }

        if (1 > 2 && (5 / 0) < 2) { // Short-Circuit 발생, 오류 없음
            System.out.println("&& FALSE");
        }
    }
}
