package ureca.ureca_java.CH11;

import java.io.FileNotFoundException;
import java.io.IOException;

public class COverRideSub extends COverRideSuper{

//    public void print() {} // ok - throws 제거
//    public void print() throws IOException {} // ok - 부모와 완전 같음
//    public void print () throws FileNotFoundException {} // ok - 부모 Exception의 하위 Exception
//    public void print () throws Exception {} // error - 부모 Exception의 상위 Exception

    public void print () throws ArithmeticException {} // ok - 부모 Exception과 상관 없는 RuntimeException
}
