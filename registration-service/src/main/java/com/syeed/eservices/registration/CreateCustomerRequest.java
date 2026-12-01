package com.syeed.eservices.registration;

import jakarta.validation.constraints.*;

public record CreateCustomerRequest(
        @NotBlank(message = "Full name is required")
        String fullName,

        @NotBlank(message = "Civil ID is required")
        @Pattern(regexp = "\\d{8}", message = "Civil ID must be 8 digits")
        String civilId,

        @NotBlank(message = "Email is required")
        @Email(message = "Email format is invalid")
        String email,

        @Pattern(regexp = "\\+968\\d{8}", message = "Mobile must be like +96891234567")
        String mobile
) {}