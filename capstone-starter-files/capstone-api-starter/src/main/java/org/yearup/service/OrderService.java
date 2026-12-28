
package org.yearup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.yearup.models.Order;
import org.yearup.models.OrderLineItem;
import org.yearup.models.Profile;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;

import org.yearup.repository.OrderRepository;
import org.yearup.repository.OrderLineItemRepository;

import java.time.LocalDateTime;

@Service
public class OrderService
{
    private final OrderRepository orderRepository;
    private final OrderLineItemRepository orderLineItemRepository;
    private final ShoppingCartService shoppingCartService;
    private final ProfileService profileService;

    public OrderService(
            OrderRepository orderRepository,
            OrderLineItemRepository orderLineItemRepository,
            ShoppingCartService shoppingCartService,
            ProfileService profileService)
    {
        this.orderRepository = orderRepository;
        this.orderLineItemRepository = orderLineItemRepository;
        this.shoppingCartService = shoppingCartService;
        this.profileService = profileService;
    }

    @Transactional
    public Order checkout(int userId)
    {
        // Retrieve the user's shopping cart
        ShoppingCart cart =
                shoppingCartService.getByUserId(userId);

        // Prevent checkout with an empty cart
        if (cart.getItems().isEmpty())
        {
            throw new IllegalArgumentException(
                    "Cannot checkout with an empty shopping cart.");
        }

        // Retrieve the user's shipping profile
        Profile profile = profileService.getByUserId(userId);

        // Create the order
        Order order = new Order();
        order.setUserId(userId);
        order.setDate(LocalDateTime.now());
        order.setAddress(profile.getAddress());
        order.setCity(profile.getCity());
        order.setState(profile.getState());
        order.setZip(profile.getZip());

        // Save the order first to generate its ID
        Order savedOrder = orderRepository.save(order);

        // Create an order line item for every cart product
        for (ShoppingCartItem cartItem : cart.getItems().values())
        {
            OrderLineItem lineItem = new OrderLineItem();

            lineItem.setOrderId(savedOrder.getOrderId());
            lineItem.setProductId(cartItem.getProductId());
            lineItem.setSalesPrice(cartItem.getProduct().getPrice());
            lineItem.setQuantity(cartItem.getQuantity());
            lineItem.setDiscount(cartItem.getDiscountPercent());

            orderLineItemRepository.save(lineItem);
        }

        // Clear the shopping cart after successful checkout
        shoppingCartService.clearCart(userId);

        return savedOrder;
    }
}