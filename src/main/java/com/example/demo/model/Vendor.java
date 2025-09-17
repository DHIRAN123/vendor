package com.example.demo.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

@Entity
public class Vendor {

    @Id
    private String vendorId;
    private String vendorMobilenumber;

    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL)
    private List<UserEntity> operators;

    public String getVendorId() {
        return vendorId;
    }

    public void setVendorId(String vendorId) {
        this.vendorId = vendorId;
    }

    public String getVendorMobilenumber() {
        return vendorMobilenumber;
    }

    public void setVendorMobilenumber(String vendorMobilenumber) {
        this.vendorMobilenumber = vendorMobilenumber;
    }

    public List<UserEntity> getOperators() {
        return operators;
    }

    public void setOperators(List<UserEntity> operators) {
        this.operators = operators;
    }
}
