package ureca.ureca_java.CH14;

class ThreadClass extends Thread {

    public ThreadClass() {}
    public ThreadClass(String name) {super(name);}
    @Override
    public void run() {
        for (int i = 0; i < 10000; i++) {
            System.out.println(this.getName() + " : " + i);
        }
    }

}

public class AMakeThread {

    public static void main(String[] args) {
        Thread t1 = new ThreadClass("first");
        Thread t2 = new ThreadClass("second");
        t1.start();
        t2.start();
    }
}
