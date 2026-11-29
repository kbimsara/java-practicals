package Application;

public class UserData {
    
    private int id;
    private String name;
    private String telephone;
    private String email;
    private String password;

    public UserData(int id, String name, String telephone, String email, String password) {
        this.id = id;
        this.name = name;
        this.telephone = telephone;
        this.email = email;
        this.password = password;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    
}
