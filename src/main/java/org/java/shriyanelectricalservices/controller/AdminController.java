package org.java.shriyanelectricalservices.controller;

import org.java.shriyanelectricalservices.entity.CustomerRequest;
import org.java.shriyanelectricalservices.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CustomerService customerService;

    // List all requests
    @GetMapping("/requests")
    public String viewRequests(Model model) {
        model.addAttribute("requests", customerService.getAllRequests());
        return "admin-requests"; // will point to templates/admin-requests.html
    }

    // Update status
    @PostMapping("/requests/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status,@RequestParam(required = false) long amount) {
        customerService.updateStatus(id, status, amount);
        return "redirect:/admin/requests";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "admin-login"; // Thymeleaf HTML page
    }

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin-dashboard";
    }
}
