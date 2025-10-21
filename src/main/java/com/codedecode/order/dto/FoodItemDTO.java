package com.codedecode.order.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FoodItemDTO {

    private int id;

    private String name;

    private boolean isVeg;

    private Number price;

    private Integer restaurantId;

    private Integer quantity;


}
