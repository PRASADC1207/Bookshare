package com.bookshare.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
public class HomeController {

    // =========================================================================
    // 1. HOME VIEW ROUTINES & CATALOG DATA TIERS
    // =========================================================================
    @GetMapping("/")
    public String home(Model model) {
        // Dynamic Impact Counter Metrics
        model.addAttribute("booksDonated", "12,450+");
        model.addAttribute("studentsHelped", "8,920+");
        model.addAttribute("activeDonors", "1,540+");
        model.addAttribute("activeVolunteers", "320+");

        // Mock Data: Recent Donations Grid Cards Array
        List<Map<String, String>> recentDonations = new ArrayList<>();
        
        Map<String, String> book1 = new HashMap<>();
        book1.put("name", "Core Java Volume I");
        book1.put("donor", "Yogaraj S");
        book1.put("status", "Available");
        book1.put("img", "https://images-na.ssl-images-amazon.com/images/I/71aFt4+OTOL.jpg");
        recentDonations.add(book1);

        Map<String, String> book2 = new HashMap<>();
        book2.put("name", "Atomic Habits");
        book2.put("donor", "Praveen K");
        book2.put("status", "Requested");
        book2.put("img", "https://images-na.ssl-images-amazon.com/images/I/81dDwAzClbL.jpg");
        recentDonations.add(book2);

        Map<String, String> book3 = new HashMap<>();
        book3.put("name", "Higher Engineering Mathematics");
        book3.put("donor", "Sharmila M");
        book3.put("status", "Available");
        book3.put("img", "https://images-na.ssl-images-amazon.com/images/I/41r8S899pJL._SX322_BO1,204,203,200_.jpg");
        recentDonations.add(book3);

        model.addAttribute("donations", recentDonations);
        return "index"; // Renders templates/index.html
    }

    // =========================================================================
    // 2. DONATE FUNDS CORE MANAGEMENT
    // =========================================================================
    @GetMapping("/donate-funds")
    public String donateFundsPage(Model model) {
        // Populating crowdfunding metric nodes to keep templates runtime safe
        model.addAttribute("raisedAmount", "3,15,178");
        model.addAttribute("totalDonations", "543");
        model.addAttribute("targetGoal", "3,00,000");
        model.addAttribute("progressPercent", "100");
        return "donate-funds"; // Renders templates/donate-funds.html
    }

    @PostMapping("/donate/execute-payment")
    public String handleFundDonation(
            @RequestParam("donorName") String donorName,
            @RequestParam("donorEmail") String donorEmail,
            @RequestParam("amount") double amount,
            Model model) {

        // Console terminal diagnostics logging trace loop
        System.out.println("====== Crowdfund Donation Received ======");
        System.out.println("Donor Identity : " + donorName);
        System.out.println("Email Channel  : " + donorEmail);
        System.out.println("Fund Contributed: Rs. " + amount);
        System.out.println("=========================================");

        model.addAttribute("fundSuccess", "Heartfelt thanks " + donorName + "! Your contribution of Rs. " + amount + " has been successfully processed.");
        
        // Refresh fallback configurations values
        model.addAttribute("raisedAmount", "3,15,678");
        model.addAttribute("totalDonations", "544");
        model.addAttribute("targetGoal", "3,00,000");
        model.addAttribute("progressPercent", "100");
        
        return "donate-funds";
    }

    // =========================================================================
    // 3. DONATE BOOKS INVENTORY REGISTER PIPELINE
    // =========================================================================
    @GetMapping("/donate-books")
    public String donateBooksPage() {
        return "donate-books"; // Renders templates/donate-books.html
    }

    @PostMapping("/books/execute-donation")
    public String processBookDonation(
            @RequestParam("fullName") String fullName,
            @RequestParam("email") String email,
            @RequestParam("mobile") String mobile,
            @RequestParam("location") String location,
            @RequestParam("bookTitle") String bookTitle,
            @RequestParam("authorName") String authorName,
            @RequestParam("category") String category,
            @RequestParam("subject") String subject,
            @RequestParam("edition") String edition,
            @RequestParam("language") String language,
            @RequestParam("numBooks") int numBooks,
            @RequestParam("bookCondition") String bookCondition,
            @RequestParam(value = "bookImage", required = false) MultipartFile bookImage,
            @RequestParam("description") String description,
            @RequestParam("deliveryOption") String deliveryOption,
            Model model) {

        System.out.println("====== Comprehensive Book Donation Logged ======");
        System.out.println("DONOR: " + fullName + " | " + mobile + " | Loc: " + location);
        System.out.println("BOOK : " + bookTitle + " by " + authorName + " [" + category + "]");
        System.out.println("SPECS: " + subject + " | Ed: " + edition + " | Lang: " + language + " | Qty: " + numBooks);
        System.out.println("STATE: " + bookCondition + " | Delivery Node: " + deliveryOption);
        
        if (bookImage != null && !bookImage.isEmpty()) {
            System.out.println("IMAGE: Binary multi-part upload caught -> " + bookImage.getOriginalFilename());
        }
        System.out.println("NOTES: " + description);
        System.out.println("================================================");

        model.addAttribute("donateSuccess", "Thank you, " + fullName + "! Your manifest entry for '" + bookTitle + "' has been logged successfully.");
        return "donate-books";
    }

    // =========================================================================
    // 4. STUDENT REQUEST RESOURCE MANAGEMENT SECTOR
    // =========================================================================
    @GetMapping("/request-books")
    public String requestBooksPage(Model model) {
        // Stock Mock Dataset mapping inventory cards rows inside catalog
        List<Map<String, String>> stockBooks = new ArrayList<>();
        
        Map<String, String> b1 = new HashMap<>();
        b1.put("id", "101");
        b1.put("title", "Core Java Volume I");
        b1.put("author", "Cay S. Horstmann");
        b1.put("category", "College Book");
        b1.put("condition", "New");
        b1.put("img", "https://images-na.ssl-images-amazon.com/images/I/71aFt4+OTOL.jpg");
        stockBooks.add(b1);

        Map<String, String> b2 = new HashMap<>();
        b2.put("id", "102");
        b2.put("title", "Higher Engineering Mathematics");
        b2.put("author", "B.S. Grewal");
        b2.put("category", "College Book");
        b2.put("condition", "Good");
        b2.put("img", "https://images-na.ssl-images-amazon.com/images/I/41r8S899pJL._SX322_BO1,204,203,200_.jpg");
        stockBooks.add(b2);

        Map<String, String> b3 = new HashMap<>();
        b3.put("id", "103");
        b3.put("title", "Atomic Habits");
        b3.put("author", "James Clear");
        b3.put("category", "Story Book");
        b3.put("condition", "Average");
        b3.put("img", "https://images-na.ssl-images-amazon.com/images/I/81dDwAzClbL.jpg");
        stockBooks.add(b3);

        model.addAttribute("availableBooks", stockBooks);
        return "request-books"; // Renders templates/request-books.html
    }

    @PostMapping("/requests/execute-claim")
    public String processBookRequest(
            @RequestParam("studentName") String studentName,
            @RequestParam("registerNumber") String registerNumber,
            @RequestParam("institution") String institution,
            @RequestParam("email") String email,
            @RequestParam("mobile") String mobile,
            @RequestParam("city") String city,
            @RequestParam("selectedBookId") String selectedBookId,
            @RequestParam("purpose") String purpose,
            @RequestParam("duration") String duration,
            @RequestParam("notes") String notes,
            @RequestParam("address") String address,
            @RequestParam("shipCity") String shipCity,
            @RequestParam("shipState") String shipState,
            @RequestParam("pincode") String pincode,
            Model model) {

        System.out.println("====== Complete Book Claim Request Logged ======");
        System.out.println("STUDENT   : " + studentName + " | Reg: " + registerNumber + " | " + institution);
        System.out.println("CONTACT   : " + email + " | " + mobile + " | " + city);
        System.out.println("CLAIM ID  : Target Inventory Book ID -> " + selectedBookId);
        System.out.println("METADATA  : Purpose: " + purpose + " | Duration: " + duration + " weeks");
        System.out.println("SHIPPING  : " + address + ", " + shipCity + ", " + shipState + " - " + pincode);
        System.out.println("COMMENTS  : " + notes);
        System.out.println("================================================");

        return "redirect:/request-books?claimSuccess=true"; // Standard redirection block pipeline
    }

    // =========================================================================
    // 5. VOLUNTEER CELL ENGAGEMENT HANDLERS
    // =========================================================================
    @GetMapping("/volunteer")
    public String volunteerPage() {
        return "volunteer"; // Renders templates/volunteer.html
    }

    @PostMapping("/volunteer/execute-join")
    public String processVolunteer(
            @RequestParam("fullName") String fullName,
            @RequestParam("gender") String gender,
            @RequestParam("dob") String dob,
            @RequestParam("email") String email,
            @RequestParam("mobile") String mobile,
            @RequestParam("organization") String organization,
            @RequestParam("city") String city,
            @RequestParam("address") String address,
            @RequestParam(value = "interests", required = false) List<String> interests,
            @RequestParam(value = "availability", required = false) List<String> availability,
            @RequestParam(value = "skills", required = false) List<String> skills,
            @RequestParam("motivation") String motivation,
            Model model) {

        System.out.println("====== Comprehensive Volunteer Registered ======");
        System.out.println("PROFILE: " + fullName + " | Gender: " + gender + " | DOB: " + dob);
        System.out.println("CONTACT: " + email + " | " + mobile + " | Location: " + city);
        System.out.println("ORG/CELL: " + organization + " | Res: " + address);
        
        if (interests != null) System.out.println("INTERESTS: " + interests);
        if (availability != null) System.out.println("AVAILABILITY: " + availability);
        if (skills != null) System.out.println("SKILLSETS: " + skills);
        
        System.out.println("MOTIVATION: " + motivation);
        System.out.println("================================================");

        model.addAttribute("volunteerSuccess", "Welcome boarding, " + fullName + "! Profile registered successfully.");
        return "volunteer";
    }

    // =========================================================================
    // 6. CONTACT TICKETS & INQUIRIES SYSTEM
    // =========================================================================
    @GetMapping("/contact")
    public String contactPage() {
        return "contact"; // Renders templates/contact.html
    }

    @PostMapping("/contact/execute-submit")
    public String handleContactEnquiry(
            @RequestParam("fullName") String fullName,
            @RequestParam("email") String email,
            @RequestParam("mobile") String mobile,
            @RequestParam("subject") String subject,
            @RequestParam("supportType") String supportType,
            @RequestParam("message") String message,
            Model model) {

        System.out.println("====== Comprehensive Contact Ticket Logged ======");
        System.out.println("SENDER PROFILE: " + fullName + " | Mobile: " + mobile);
        System.out.println("EMAIL CHANNEL : " + email);
        System.out.println("CATEGORIZATION: " + supportType + " -> Sub: " + subject);
        System.out.println("MESSAGE CORPS : " + message);
        System.out.println("=================================================");

        model.addAttribute("contactSuccess", "Thank you, " + fullName + "! Your inquiry ticket under [" + supportType + "] has been dispatched.");
        return "contact";
    }
}