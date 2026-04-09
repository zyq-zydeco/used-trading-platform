package com.example.usedtradingplatform.controller;

import com.example.usedtradingplatform.entity.Order;
import com.example.usedtradingplatform.entity.Product;
import com.example.usedtradingplatform.entity.User;
import com.example.usedtradingplatform.service.OrderService;
import com.example.usedtradingplatform.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class OrderController {

    private final OrderService orderService;
    private final ProductService productService;

    public OrderController(OrderService orderService, ProductService productService) {
        this.orderService = orderService;
        this.productService = productService;
    }

    // 创建订单
    @PostMapping("/order/create")
    public String createOrder(@RequestParam Long productId,
                              @RequestParam String receiverName,
                              @RequestParam String receiverPhone,
                              @RequestParam String receiverAddress,
                              HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Order order = new Order();
        order.setProductId(productId);
        order.setBuyerId(user.getId());
        order.setReceiverName(receiverName);
        order.setReceiverPhone(receiverPhone);
        order.setReceiverAddress(receiverAddress);

        if (orderService.createOrder(order)) {
            return "redirect:/my-orders";
        }
        return "redirect:/product/" + productId;
    }

    // 我的订单
    @GetMapping("/my-orders")
    public String myOrders(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        // 买家订单
        model.addAttribute("buyerOrders", orderService.getBuyerOrders(user.getId()));
        // 卖家订单
        model.addAttribute("sellerOrders", orderService.getSellerOrders(user.getId()));

        return "my-orders";
    }

    // 支付订单
    @PostMapping("/order/{id}/pay")
    public String payOrder(@PathVariable Long id) {
        orderService.payOrder(id);
        return "redirect:/my-orders";
    }

    // 发货
    @PostMapping("/order/{id}/ship")
    public String shipOrder(@PathVariable Long id) {
        orderService.shipOrder(id);
        return "redirect:/my-orders";
    }

    // 确认收货
    @PostMapping("/order/{id}/confirm")
    public String confirmOrder(@PathVariable Long id) {
        orderService.confirmOrder(id);
        return "redirect:/my-orders";
    }

    // 取消订单
    @PostMapping("/order/{id}/cancel")
    public String cancelOrder(@PathVariable Long id) {
        orderService.cancelOrder(id);
        return "redirect:/my-orders";
    }

    // 购买页面
    @GetMapping("/buy/{productId}")
    public String buyPage(@PathVariable Long productId, Model model, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        Product product = productService.getProductById(productId);
        if (product == null || product.getUserId().equals(user.getId())) {
            return "redirect:/";
        }
        model.addAttribute("product", product);
        model.addAttribute("user", user);
        return "buy";
    }
}