public class Users {
    private int id;
    private String name;
    private String designation;
    private String city;
    private Double pay; 

    public Users(int Id, String Name, String Designation, String City, Double Pay) {
        this.id = Id;
        this.name = Name;
        this.designation = Designation;
        this.city = City;
        this.pay = Pay;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDesignation() {
        return designation;
    }

    public String getCity() {
        return city;
    }

    public Double getPay() {
        return pay;
    }

    public void setId(int Id) {
        this.id = Id;
    }

    public void setName(String Name) {
        this.name = Name;
    }

    public void setDesignation(String Designation) {
        this.designation = Designation;
    }

    public void setCity(String City) {
        this.city = City;
    }

    public void setPay(Double Pay) {
        this.pay = Pay;
    }
    
}


