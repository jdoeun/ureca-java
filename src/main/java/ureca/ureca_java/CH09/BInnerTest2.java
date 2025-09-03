package ureca.ureca_java.CH09;

public class BInnerTest2 {

    public void outerMethod() {
        class LocalInner{
            public void print() {
                System.out.println("LocalInner");
            }
        }

        LocalInner inner = new LocalInner();
        inner.print();

    }

    public static void main(String[] args) {
        BInnerTest2 test = new BInnerTest2();
        test.outerMethod();
    }
}
