package com.eventia.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateVenueRequest(

        @NotBlank(message = "name is required")
        String name,

        @NotBlank(message = "city is required")
        String city
) {
}
