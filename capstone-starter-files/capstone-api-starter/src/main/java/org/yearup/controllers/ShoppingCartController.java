
package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.models.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/cart")
public class ShoppingCartController
{
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    public ShoppingCartController(
            ShoppingCartService shoppingCartService,
            UserService userService)
    {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    @GetMapping
    public ShoppingCart getCart(Principal principal)
    {
        User user = userService.getByUserName(principal.getName());

        return shoppingCartService.getByUserId(user.getId());
    }

    @PostMapping("/products/{productId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ShoppingCart addProduct(
            Principal principal,
            @PathVariable int productId)
    {
        User user = userService.getByUserName(principal.getName());

        return shoppingCartService.addProduct(user.getId(), productId);
    }

    @PutMapping("/products/{productId}")
    public ShoppingCart updateProduct(
            Principal principal,
            @PathVariable int productId,
            @RequestBody ShoppingCartItem shoppingCartItem)
    {
        User user = userService.getByUserName(principal.getName());

        return shoppingCartService.updateProduct(
                user.getId(),
                productId,
                shoppingCartItem.getQuantity());
    }

    @DeleteMapping
    public ShoppingCart clearCart(Principal principal)
    {
        User user = userService.getByUserName(principal.getName());

        shoppingCartService.clearCart(user.getId());

        return shoppingCartService.getByUserId(user.getId());
    }
}