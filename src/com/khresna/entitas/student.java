package com.khresna.entitas;
// khresna 2572032
public class student {
    private String id;
    private String fritsname;
    private String lastname;
    private String address;
    private departement departement;
    public student(){}

    public student(String id, String fritsname, String address, departement departement) {
        this.id = id;
        this.fritsname = fritsname;
        this.address = address;
        this.departement = departement;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFritsname() {
        return fritsname;
    }

    public void setFritsname(String fritsname) {
        this.fritsname = fritsname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public departement getDepartement() {
        return departement;
    }

    public void setDepartement(departement departement) {
        this.departement = departement;
    }
}
