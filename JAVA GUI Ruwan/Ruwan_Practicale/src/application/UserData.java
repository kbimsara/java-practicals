package application;
/**
 *
 * @author HUNTER
 */
public class UserData {
    private final int id;
    private final String name;
    private final String tp;
    private final String email;
    private final String pw;

    public UserData(int id, String name, String tp, String email, String pw) {
        this.id = id;
        this.name = name;
        this.tp = tp;
        this.email = email;
        this.pw = pw;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTp() {
        return tp;
    }

    public String getEmail() {
        return email;
    }

    public String getPw() {
        return pw;
    }
}
