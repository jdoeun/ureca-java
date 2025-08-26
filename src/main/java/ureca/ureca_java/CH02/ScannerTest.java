package ureca.ureca_java.CH02;

import java.util.Scanner;

public class ScannerTest {

    public static void main(String[] args) {

        int a = 7;
        // 저장 공간에 32비트 정수를 담을 수 있는 공간을 만들고, 7을 대입

        String s = new String();
        // 1. String s : 저장공간에 <String 형태의 저장된 내용>을 참조할 수 있는 변수 이름 s를 선언
        // 2. s = new String() : 저장공간에 <String 형태의 저장된 내용>을 만들어서 s에 저장 공간 주소를 대입
        // 3. String("hi") : String의 생성자 호출

        Scanner scan = new Scanner(System.in);
        // System : 현재 시스템을 나타내는 변수들을 저장한 객체 또는 클래스
        // . : 객체나 클래스 내부를 가리키는 명령어(키워드)
        // in : 입력 버퍼 (메모리, 입력 대기열 - 키보드를 통해 입력된 내용이 임시로 저장되는 공간)

//        scan.nextByte();
//        scan.nextShort();
//        scan.nextLong();
        System.out.print("정수 입력 : "); // 라인 바꾸지 않음
        int iVar = scan.nextInt();
        System.out.println("입력한 정수 : " + iVar);

        System.out.print("실수 입력 : "); // 라인 바꾸지 않음
        double dVar = scan.nextDouble();
        System.out.println("입력한 실수 : " + dVar);

        System.out.println("단어 입력 :");
        String word = scan.next();
        System.out.println("입력한 단어 : " + word);
        String word2 = scan.next();
        System.out.println("입력한 단어2 : " + word2);

        System.out.print("한줄 입력 : ");
        String wordLine = scan.nextLine();
        System.out.println("입력한 한줄 : " + wordLine);

        scan.close();
    }
}
