package elhanchir.mohamed.orderservice.model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@ToString
public class Product {
    private String id;
    private String name;
    private double price;
    private int quantity;
}