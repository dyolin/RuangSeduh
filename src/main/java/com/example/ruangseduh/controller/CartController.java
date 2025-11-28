package com.example.ruangseduh.controller;

import com.example.ruangseduh.model.transaction.Cart;
import com.example.ruangseduh.model.transaction.CartDTO;
import com.example.ruangseduh.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller()
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/addToCart")
    public String addToCart(@RequestParam("productId") int productId, Model model, HttpSession session) {
        if(!checkLogin(session)) return "redirect:/login";

        Integer userId = (Integer) session.getAttribute("userId");

        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setProductId(productId);

        System.out.println("Adding cart item to cart.");
        cartService.addCartItem(cart);
        System.out.println("Redirecting to product list");
        return "redirect:/product/display";
    }

    @GetMapping("/displayCart")
    public String viewCart(Model model, HttpSession session) {
        if(!checkLogin(session)) return "redirect:/login";

        model.addAttribute("activePage", "cart");

        Integer userId = (Integer) session.getAttribute("userId");
        List<CartDTO> userCart = cartService.getCartItemsWithProductInfo(userId);
        model.addAttribute("cartItems", userCart);
        return "transaction/cartList";
    }

    @PostMapping("/deleteCartItem")
    public String deleteProduct(HttpSession session, @RequestParam("cartId") int cartId) {
        if(!checkLogin(session)) return "redirect:/login";

        System.out.println("Deleting product");
        cartService.deleteItemById(cartId);
        System.out.println("Product deleted");
        System.out.println("Redirecting to cart list ");
        return "redirect:/displayCart";
    }

    private boolean checkLogin(HttpSession session) {
        Object role = session.getAttribute("role");
        System.out.println("from check login: " + role);
        return "user".equals(role);
    }
}
