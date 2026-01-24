package com.pradee.mapping.bean;

import jakarta.persistence.*;
import lombok.Data;

@Table(name="user_details")
@Entity
@Data
public class UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phoNo;

    @OneToOne(cascade = CascadeType.ALL)
   @JoinColumn(name="address_id",referencedColumnName = "id"   )
    private UserAddress userAddress;
}
