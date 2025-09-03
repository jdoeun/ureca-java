package ureca.ureca_java.CH13;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AAllType<T> { // T : Type

    private T member;

    public AAllType() {}
    public AAllType(T member) {
        this.member = member;
    }

}
