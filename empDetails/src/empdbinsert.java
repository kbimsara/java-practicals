/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author HUNTER
 */
public class empdbinsert {

    private String Name;
    private String Designation;
    private double Pay;
    private String City;
    
    public empdbinsert(String name, String designation, Double pay, String city) {
        
        this.Name = name;
        this.Designation = designation;
        this.Pay = pay;
        this.City = city;
    }

    /**
     * @return the Name
     */
    public String getName() {
        return Name;
    }

    /**
     * @param Name the Name to set
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * @return the Designation
     */
    public String getDesignation() {
        return Designation;
    }

    /**
     * @param Designation the Designation to set
     */
    public void setDesignation(String Designation) {
        this.Designation = Designation;
    }

    /**
     * @return the Pay
     */
    public double getPay() {
        return Pay;
    }

    /**
     * @param Pay the Pay to set
     */
    public void setPay(double Pay) {
        this.Pay = Pay;
    }

    /**
     * @return the City
     */
    public String getCity() {
        return City;
    }

    /**
     * @param City the City to set
     */
    public void setCity(String City) {
        this.City = City;
    }
    
}
