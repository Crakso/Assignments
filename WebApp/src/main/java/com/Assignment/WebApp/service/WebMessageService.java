package com.Assignment.WebApp.service;

import com.Assignment.WebApp.dto.MessageFormat;
import org.springframework.stereotype.Service;

@Service
public class WebMessageService {
    public MessageFormat handleMessages(MessageFormat messageFormat) {
        return switch (messageFormat.getMessage()) {

            case "hy", "hi" -> new MessageFormat("Hello! Welcome back.");
            case "bye" -> new MessageFormat("Good Bye! Have a great day.");
            case "thanks" -> new MessageFormat("Thank you for your request.");

            case "saved" -> new MessageFormat("Data has been saved successfully.");
            case "updated" -> new MessageFormat("Record updated successfully.");
            case "deleted" -> new MessageFormat("The item was deleted.");
            case "sent" -> new MessageFormat("Message sent successfully.");

            case "wait" -> new MessageFormat("Processing your request, please wait...");
            case "loading" -> new MessageFormat("Fetching data from the server...");
            case "sync" -> new MessageFormat("Synchronizing your data now.");

            case "error" -> new MessageFormat("Oops! Something went wrong on our end.");
            case "notfound" -> new MessageFormat("The requested resource was not found.");
            case "denied" -> new MessageFormat("Access denied. You don't have permission.");
            case "invalid" -> new MessageFormat("Invalid input. Please check your data.");
            case "timeout" -> new MessageFormat("Connection timed out. Please try again.");
            case "limit" -> new MessageFormat("Rate limit reached. Please slow down.");

            case "login" -> new MessageFormat("Login successful. Redirecting...");
            case "logout" -> new MessageFormat("You have been logged out.");
            case "verify" -> new MessageFormat("Please verify your email to proceed.");

            default -> new MessageFormat("Action completed successfully.");
        };
    }
}
