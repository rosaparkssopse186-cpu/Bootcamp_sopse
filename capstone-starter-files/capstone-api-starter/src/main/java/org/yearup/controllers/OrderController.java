
package org.yearup.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.yearup.models.Order;
import org.yearup.models.User;
import org.yearup.service.OrderService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/orders")
public class OrderController
{
    private final OrderService orderService;
    private final UserService userService;

    public OrderController(
            OrderService orderService,
            UserService userService)
    {
        this.orderService = orderService;
        this.userService = userService;
    }

    @PostMapping
    public Order checkout(Principal principal)
    {
        try
        {
            User user = userService.getByUserName(
                    principal.getName());

            return orderService.checkout(user.getId());
        }
        catch (IllegalArgumentException e)
        {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }
}