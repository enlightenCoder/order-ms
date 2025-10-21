package com.codedecode.order.dto;


import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderDTOFromFE {


    private RestaurantDTO restaurant;

    private List<FoodItemDTO> foodItem;

    private Integer userId;

}
