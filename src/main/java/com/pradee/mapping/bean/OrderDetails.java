package com.pradee.mapping.bean;

import jakarta.persistence.*;
import lombok.Data;

@Table(name="order_details")
@Entity
@Data
public class OrderDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private  String productId;

}
