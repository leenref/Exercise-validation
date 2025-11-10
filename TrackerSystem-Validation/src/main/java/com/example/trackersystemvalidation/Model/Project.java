package com.example.trackersystemvalidation.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Project {
    @NotEmpty(message = "Id must be filled")
    @Size(min = 3, message = "Id must be longer than 2 characters")
    //@Pattern(regexp = "^[A-Za-z]+[0-9]+$", message = "ID must start with letters and end with numbers")
    private String id;

    @NotEmpty(message = "Title must be filled")
    @Size(min = 9, message = "Title must be longer than 8 characters")
    private String title;

    @NotEmpty(message = "Description must be filled")
    @Size(min= 16, message = "Description must be longer than 15 characters a")
    private String description;


    @NotEmpty(message = "Status must be filled")
    @Pattern(regexp = "(?i)^(Not Started|In Progress|Completed)$", message = "Status must be one of those statues: Not Started, In Progress, Completed")
    private String status;

    @NotEmpty(message = "Company name must be filled")
    @Size(min= 7, message = "Company name must be longer than 6 characters")
    private String companyName;
}
