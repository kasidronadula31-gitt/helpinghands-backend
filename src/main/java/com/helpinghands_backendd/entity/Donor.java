package com.helpinghands_backendd.entity;

import jakarta.persistence.*;

@Entity
@Table(name="donors")
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name="blood_group")
    private String bloodGroup;

    private String phone;
    private String email;

    private double latitude;
    private double longitude;

    public Donor(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id=id; }

    public String getName(){ return name; }
    public void setName(String name){ this.name=name; }

    public String getBloodGroup(){ return bloodGroup; }
    public void setBloodGroup(String bloodGroup){ this.bloodGroup=bloodGroup; }

    public String getPhone(){ return phone; }
    public void setPhone(String phone){ this.phone=phone; }

    public String getEmail(){ return email; }
    public void setEmail(String email){ this.email=email; }

    public double getLatitude(){ return latitude; }
    public void setLatitude(double latitude){ this.latitude=latitude; }

    public double getLongitude(){ return longitude; }
    public void setLongitude(double longitude){ this.longitude=longitude; }
}