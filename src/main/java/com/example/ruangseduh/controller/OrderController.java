package com.example.ruangseduh.controller;

import com.example.ruangseduh.model.transaction.CartDTO;
import com.example.ruangseduh.model.transaction.OrderDTO;
import com.example.ruangseduh.service.CartService;
import com.example.ruangseduh.service.OrderService;
import com.example.ruangseduh.service.templatePattern.OrderProcessTemplate;
import com.example.ruangseduh.service.templatePattern.UserOrderProcess;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class OrderController {

    @Autowired private CartService cartService;
    @Autowired private OrderService orderService;

    @PostMapping("/cart/checkout")
    public String checkoutCart(HttpSession session, Model model) {
        if(!checkLogin(session, "user")) {
            model.addAttribute("error", "Invalid authorization!");
            return "user/LoginPage";
        }

        Integer userId = (Integer)session.getAttribute("userId");

        System.out.println("Getting all cart items for user: " + userId);
        List<CartDTO> cartItems = cartService.getCartItemsWithProductInfo(userId);

        OrderProcessTemplate order = new UserOrderProcess(cartItems, userId, orderService);
        order.processOrder();

        cartService.removeAllItemFromCart(userId);
        return "redirect:/orderHistory";
    }

    @GetMapping("/orderHistory")
    public String viewOrderHistory(HttpSession session, Model model) {
        if (!checkLogin(session, "user")) {
            model.addAttribute("error", "Please login to view your orders.");
            return "user/LoginPage";
        }

        model.addAttribute("activePage", "order");

        Integer userId = (Integer) session.getAttribute("userId");
        List<OrderDTO> orders = orderService.getOrderHistoryByUserId(userId);
        model.addAttribute("orders", orders);
        return "transaction/orderHistory";
    }

    @GetMapping("/orderList")
    public String viewOrderList(HttpSession session, Model model) {
        if (!checkLogin(session, "admin")) {
            model.addAttribute("error", "Invalid authorization");
            return "user/LoginPage";
        }

        List<OrderDTO> orders = orderService.getAllOrders();
        model.addAttribute("orders", orders);
        return "transaction/orderList";
    }

    @PostMapping("/order/update-status")
    public String updateOrderStatus(@RequestParam int orderId,
                                    @RequestParam String status,
                                    HttpSession session,
                                    Model model,
                                    RedirectAttributes redirectAttributes) {
        if (!checkLogin(session, "admin")) {
            model.addAttribute("error", "Invalid authorization");
            return "user/LoginPage";
        }

        try{
            orderService.updateOrderStatus(orderId, status);
            redirectAttributes.addFlashAttribute("notification", "Order # " +orderId+ " is " +status);
        }catch (Exception e){
            redirectAttributes.addFlashAttribute("error", "Failed to update Order # " +orderId+ " status: " + e.getMessage());
        }

        return "redirect:/orderList";
    }

    @PostMapping("/order/cancel-order")
    public String cancelOrder(@RequestParam int orderId,
                              @RequestParam String status,
                              HttpSession session,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (!checkLogin(session, "user")) {
            model.addAttribute("error", "You need to login to cancel your orders.");
            return "user/LoginPage";
        }

        try{
            orderService.updateOrderStatus(orderId, status);
            redirectAttributes.addFlashAttribute("notification", "Order # " +orderId+ " is " +status);
        }catch (Exception e){
            redirectAttributes.addFlashAttribute("error", "Failed to update Order # " +orderId+ " status: " + e.getMessage());
        }

        return "redirect:/orderHistory";
    }

    private boolean checkLogin(HttpSession session, String requiredRole) {
        Object role = session.getAttribute("role");
        System.out.println("from check login: " + role);
        return requiredRole.equals(role);
    }
}
