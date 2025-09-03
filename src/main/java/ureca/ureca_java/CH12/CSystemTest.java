package ureca.ureca_java.CH12;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class CSystemTest {

    public static void main(String[] args) {
        System.out.println(System.getProperty("os.name"));

        Properties properties = System.getProperties(); // 모든 시스템 속성을 가져옴

        Enumeration enu =  properties.propertyNames();
        while (enu.hasMoreElements()) {
            System.out.println(System.getProperty((String)enu.nextElement()));
        }

        Map<String, String> envMap = System.getenv();
        Set<String> keys = envMap.keySet();
        Iterator<String> it = keys.iterator();
        while (it.hasNext()) {
            System.out.println(envMap.get(it.next()));
        }
    }
}
