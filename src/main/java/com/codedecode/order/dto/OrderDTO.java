package com.codedecode.order.dto;


import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderDTO {

    private Integer orderId;

    private List<FoodItemDTO> foodItems;

    private RestaurantDTO restaurant;

    private UserDTO user;


}
