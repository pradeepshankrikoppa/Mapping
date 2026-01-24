package com.pradee.mapping.bean;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="Address_details")
@Data
public class UserAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String street;
    private String city;
    private String state;
    private String country;
    private String pinCode;

    public UserAddress(){}



}
