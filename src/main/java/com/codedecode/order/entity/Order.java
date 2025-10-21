package com.codedecode.order.entity;


import com.codedecode.order.dto.FoodItemDTO;
import com.codedecode.order.dto.RestaurantDTO;
import com.codedecode.order.dto.UserDTO;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "orders")
public class Order {

    private Integer orderId;

    private List<FoodItemDTO> foodItems;

    private RestaurantDTO restaurant;

    private UserDTO user;
}
