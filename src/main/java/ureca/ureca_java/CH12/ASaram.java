package ureca.ureca_java.CH12;

public class ASaram {

    String name;

    public ASaram() {}
    public ASaram(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof ASaram) {
            ASaram saram = (ASaram) obj;
            if (this.name.equals(saram.name)) return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
