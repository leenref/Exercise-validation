package com.example.eventsystemvalidation.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event {
    @NotEmpty(message = "Id must be filled")
    @Size(min = 3, message = "Id length must be more than 2 characters")
    private String id;

    @NotEmpty(message = "Description must be filled")
    @Size(min = 16, message = "Description length must be more than 15 characters")
    private String description;

    @NotNull(message = "Capacity must be filled")
    @Min(value = 26, message = "Capacity must be more than 25")
    private Integer capacity;

    @NotNull(message = "Start date must be filled")
    @Future(message = "Start date must be in the future")
    private LocalDateTime startDate;

    @NotNull(message = "End date must be filled")
    @Future(message = "End date must be in the future")
    private LocalDateTime endDate;
}
