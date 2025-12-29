package com.sriram.domainservice.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order
{
    private String orderId;
    private String orderName;
    private int qty;
    private double price;

}
