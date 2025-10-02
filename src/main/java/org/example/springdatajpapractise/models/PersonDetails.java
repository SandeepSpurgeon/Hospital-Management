package org.example.springdatajpapractise.models;

import jakarta.persistence.*;
import org.example.springdatajpapractise.entities.Address;

@Embeddable
public class PersonDetails {

    @Column(name = "mobile_number", length = 10)
    private String mobileNo;

    @Column(name = "email")
    private String email;

    @Column(name = "work")
    private String work;

    @OneToOne(fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    @JoinColumn(name = "address")
    private Address address;


    public PersonDetails() {
    }

    public PersonDetails(String mobileNo, String email, String work) {
        this.mobileNo = mobileNo;
        this.email = email;
        this.work = work;
    }


    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWork() {
        return work;
    }

    public void setWork(String work) {
        this.work = work;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "PersonDetails{" +
                "mobileNo=" + mobileNo +
                ", email='" + email + '\'' +
                ", work='" + work + '\'' +
                '}';
    }
}
