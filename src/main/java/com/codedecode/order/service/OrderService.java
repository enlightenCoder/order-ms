package com.codedecode.order.service;


import com.codedecode.order.dto.*;
import com.codedecode.order.entity.Order;
import com.codedecode.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    OrderRepository orderRepository;

    @Autowired
    @Qualifier("restaurantWebClient")
    private WebClient restaurantWebClient;

    @Autowired
    @Qualifier("userWebClient")
    private WebClient userWebClient;

    @Autowired
    @Qualifier("foodItemWebClient")
    private WebClient foodItemWebClient;

    @Autowired
    SequenceGenerator sequenceGenerator;


    public OrderDTO placeOrder(OrderDTOFromFE orderDetails) {

        // Restaurant details
        RestaurantDTO restaurant = fetchRestaurantDetailsFromRestaurantMs(orderDetails.getRestaurant().getId());
        //food items of restaurant
        List<FoodItemDTO> foodItems = orderDetails.getFoodItem();
        //check if all food items belong to restaurant
        List<FoodItemDTO> validFoodItems = foodItems.stream()
                .filter(foodItem -> foodItem.getRestaurantId() == restaurant.getId())
                .toList();
        // user details
        UserDTO user = fetchUserDetailsFromUserMs(orderDetails.getUserId());

        Order savedOrder = orderRepository.save(Order.builder()
                .orderId(this.sequenceGenerator.generateNextOrderId())
                .foodItems(validFoodItems)
                .restaurant(restaurant)
                .user(user)
                .build());

        return OrderDTO.builder()
                .orderId(savedOrder.getOrderId())
                .foodItems(savedOrder.getFoodItems())
                .restaurant(savedOrder.getRestaurant())
                .user(savedOrder.getUser())
                .build();
    }


    private RestaurantDTO fetchRestaurantDetailsFromRestaurantMs(int restaurantId) {

        return this.restaurantWebClient.get()
                .uri("/restaurant/getRestaurantById/" + restaurantId)
                .retrieve()
                .bodyToMono(RestaurantDTO.class)
                .block();
    }


    private UserDTO fetchUserDetailsFromUserMs(int userId) {

        return this.userWebClient.get()
                .uri("/user/fetchUserById/" + userId)
                .retrieve()
                .bodyToMono(UserDTO.class)
                .block();
    }


}
