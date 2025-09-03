package ureca.ureca_java.CH11;

public class BIDService { // id, pwd를 DB의 데이터와 비교하는 객체라고 가정

    private String id = "myway";
    private String pwd = "gogogo";

    public void checkId(String id) throws BIDException {
        if (!this.id.equals(id))  {
            throw new BIDException("아이디가 올바르지 않습니다."); // Exception 발생
        }
    }

    public void checkPwd(String pwd) throws BIDException {
        if (!this.pwd.equals(pwd))  {
            throw new BIDException("패스워드가 올바르지 않습니다."); // Exception 발생
        }
    }

    public static void main(String[] args) {
        String[] testArgs = {"myway", "gogogo"};
        String inputID = testArgs[1];
        BIDService service = new BIDService();

        try {
            service.checkId(inputID);
        } catch (BIDException e) {
            System.out.println(e.toString());
        }
    }

}
