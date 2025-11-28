package com.example.ruangseduh.service;

import com.example.ruangseduh.mapper.CartMapper;
import com.example.ruangseduh.model.transaction.Cart;
import com.example.ruangseduh.model.transaction.CartDTO;
import com.example.ruangseduh.repository.Command;
import com.example.ruangseduh.repository.cart.AddToCartCommand;
import com.example.ruangseduh.repository.cart.DeleteCartItemCommand;
import com.example.ruangseduh.repository.cart.DeleteAllCartItemCommand;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    @Autowired
    private CartMapper cartMapper;

    public void addCartItem(Cart cart) {
        Command addToCart = new AddToCartCommand(cart);
        addToCart.execute();
    }

    public List<CartDTO> getCartItemsWithProductInfo(int userId) {
        return cartMapper.getCartItemsWithProductInfo(userId);
    }

    public List<Cart> getCartItemsByUserId(int userId) {
        return cartMapper.getCartItemsByUserId(userId);
    }

    public void removeAllItemFromCart(int userId) {
        Command command = new DeleteAllCartItemCommand(userId);
        command.execute();
    }

    public void deleteItemById(int id) {
        Command command = new DeleteCartItemCommand(id);
        command.execute();
    }
}
