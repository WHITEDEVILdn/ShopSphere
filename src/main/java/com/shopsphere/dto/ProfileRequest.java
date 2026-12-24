package com.shopsphere.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProfileRequest(
        @NotBlank @Size(max = 100) String fullName,
        @Pattern(regexp = "|[6-9][0-9]{9}") String phone,
        @Size(max = 255) String address,
        @Size(max = 80) String city,
        @Size(max = 80) String state,
        @Pattern(regexp = "|[1-9][0-9]{5}") String pincode) {
}
