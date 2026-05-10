package com.fawal.cursosapp.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public String handleError(HttpServletRequest request, Model model) {
        Integer statusCode = (Integer) request.getAttribute("javax.servlet.error.status_code");
        if (statusCode == null) {
            statusCode = (Integer) request.getAttribute("jakarta.servlet.error.status_code");
        }
        String message = (String) request.getAttribute("javax.servlet.error.message");
        if (message == null || message.isEmpty()) {
            message = (String) request.getAttribute("jakarta.servlet.error.message");
        }

        model.addAttribute("status", statusCode != null ? statusCode : 500);
        model.addAttribute("message", message != null && !message.isEmpty()
                ? message
                : "Se ha producido un error inesperado. Por favor, inténtalo de nuevo.");
        return "error";
    }
}
