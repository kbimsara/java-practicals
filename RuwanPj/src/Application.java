
public class Application {

    private String name;
    private String nic;
    private String tp;
    private String email;
    private String pw;
    private String gender;
    private String date;

    public Application(String name, String nic, String tp, String email, String pw, String gender, String date) {
        this.name = name;
        this.nic = nic;
        this.tp = tp;
        this.email = email;
        this.pw = pw;
        this.gender = gender;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public String getNic() {
        return nic;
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

    public String getGender() {
        return gender;
    }

    public String getDate() {
        return date;
    }
    
    
    
    

}
