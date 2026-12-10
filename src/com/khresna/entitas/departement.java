package com.khresna.entitas;
// khresna 2572032
public class departement {
    private int id;
    private String name;
     public  departement(){

     }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
