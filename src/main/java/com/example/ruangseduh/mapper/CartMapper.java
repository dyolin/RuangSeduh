package com.example.ruangseduh.mapper;

import com.example.ruangseduh.model.transaction.Cart;
import com.example.ruangseduh.model.transaction.CartDTO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CartMapper {
    int addCartItem(Cart cart);
    List<Cart> getCartItemsByUserId(int userId);
    List<CartDTO> getCartItemsWithProductInfo(int userId);

    void removeAllItemFromCart(int userId);
    void deleteItemById(int id);
    Cart getCartItemById(int id);
}
