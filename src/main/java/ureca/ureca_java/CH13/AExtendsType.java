package ureca.ureca_java.CH13;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
// APerson을 상속받은 객체만 member의 데이터 타입이 된다
public class AExtendsType<T extends APerson> {
    private T member;
}
