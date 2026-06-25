package com.bookshare.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bookshare.model.Request;
import com.bookshare.service.RequestService;

@Controller
public class RequestController {

    @Autowired
    private RequestService requestService;

    @GetMapping("/request-book")
    public String requestBookPage() {
        return "request-book";
    }

    @PostMapping("/save-request")
    public String saveRequest(Request request) {

        request.setRequestStatus("PENDING");
        requestService.saveRequest(request);

        return "dashboard";
    }

    @GetMapping("/all-requests")
    public String allRequests(Model model) {

        List<Request> requests = requestService.getAllRequests();
        model.addAttribute("requests", requests);

        return "dashboard";
    }
}