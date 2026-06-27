package com.bookstore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FrontendController {

    @GetMapping("/")
    public String index() {
        return "forward:/index.html";
    }

    @GetMapping({
            "/about", "/contact", "/login", "/register", "/forgot-password",
            "/books", "/books/{bookId}", "/search", "/cart", "/checkout", "/wishlist",
            "/orders", "/orders/{orderNumber}", "/orders/{orderNumber}/invoice",
            "/profile", "/admin", "/admin/{path}", "/error"
    })
    public String appRoutes() {
        return "forward:/index.html";
    }
}
