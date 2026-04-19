package com.Ss9.Ex1.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class CartController {
    //Api1: Khách hàng bấm nút thêm vào giỏ
    //Lấy giỏ hàng từ request, nếu chưa có thì tạo mới
    //Cất giỏ hàng lại vào request
    //Chuyển hướng sang thanh toán
    //Api2: Hiển thị trang thanh toán
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpServletRequest request){
        List<String> cart=(List<String>) request.getAttribute("myCart");

        if(cart==null){
            cart=new ArrayList<>();
        }
        cart.add(productId);

        request.setAttribute("myCart", cart);

        return "redirect:/checkout";
    }

    @GetMapping("checkout")
    public String viewCheckout(HttpServletRequest request, Model model){
        List<String> cart=(List<String>) request.getAttribute("myCart");
        if(cart==null || cart.isEmpty()){
            model.addAttribute("message", "Giỏ hàng của bạn đang trống");
        }else{
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm");
        }
        return "checkout-page";
    }
}