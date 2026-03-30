package com.example.demo.controller;

import com.example.demo.model.CartItem;
import com.example.demo.model.Order;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Câu 7: Đặt hàng (Checkout)
 */
@Controller
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    public OrderController(OrderService orderService, CartService cartService) {
        this.orderService = orderService;
        this.cartService = cartService;
    }

    @PostMapping("/checkout")
    public String checkout(HttpSession session, Authentication authentication, Model model) {
        List<CartItem> cart = cartService.getCart(session);
        if (cart.isEmpty()) {
            return "redirect:/cart";
        }

        Order order = orderService.checkout(authentication.getName(), cart);
        cartService.clearCart(session);

        model.addAttribute("order", order);
        return "order-success";
    }

    @GetMapping("/history")
    public String orderHistory(Authentication authentication, Model model) {
        List<Order> orders = orderService.getOrdersByUsername(authentication.getName());
        model.addAttribute("orders", orders);
        return "order-history";
    }
}
