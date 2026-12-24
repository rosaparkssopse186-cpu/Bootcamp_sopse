
package org.yearup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.yearup.models.CartItem;
import org.yearup.models.Product;
import org.yearup.models.ShoppingCart;
import org.yearup.models.ShoppingCartItem;
import org.yearup.repository.ShoppingCartRepository;

import java.util.List;

@Service
public class ShoppingCartService
{
    private final ShoppingCartRepository shoppingCartRepository;
    private final ProductService productService;

    public ShoppingCartService(
            ShoppingCartRepository shoppingCartRepository,
            ProductService productService)
    {
        this.shoppingCartRepository = shoppingCartRepository;
        this.productService = productService;
    }

    public ShoppingCart getByUserId(int userId)
    {
        ShoppingCart cart = new ShoppingCart();

        List<CartItem> cartItems =
                shoppingCartRepository.findByUserId(userId);

        for (CartItem cartItem : cartItems)
        {
            Product product =
                    productService.getById(cartItem.getProductId());

            if (product != null)
            {
                ShoppingCartItem item = new ShoppingCartItem();
                item.setProduct(product);
                item.setQuantity(cartItem.getQuantity());

                cart.add(item);
            }
        }

        return cart;
    }

    @Transactional
    public ShoppingCart addProduct(int userId, int productId)
    {
        Product product = productService.getById(productId);

        if (product == null)
        {
            throw new IllegalArgumentException("Product not found.");
        }

        CartItem existingItem =
                shoppingCartRepository.findByUserIdAndProductId(
                        userId, productId);

        if (existingItem != null)
        {
            existingItem.setQuantity(existingItem.getQuantity() + 1);
            shoppingCartRepository.save(existingItem);
        }
        else
        {
            CartItem newItem = new CartItem();
            newItem.setUserId(userId);
            newItem.setProductId(productId);
            newItem.setQuantity(1);

            shoppingCartRepository.save(newItem);
        }

        return getByUserId(userId);
    }

    @Transactional
    public ShoppingCart updateProduct(
            int userId, int productId, int quantity)
    {
        if (quantity < 1)
        {
            throw new IllegalArgumentException(
                    "Quantity must be at least 1.");
        }

        CartItem existingItem =
                shoppingCartRepository.findByUserIdAndProductId(
                        userId, productId);

        if (existingItem == null)
        {
            throw new IllegalArgumentException(
                    "Product is not in the shopping cart.");
        }

        existingItem.setQuantity(quantity);
        shoppingCartRepository.save(existingItem);

        return getByUserId(userId);
    }

    @Transactional
    public ShoppingCart clearCart(int userId)
    {
        shoppingCartRepository.deleteByUserId(userId);

        return new ShoppingCart();
    }
}