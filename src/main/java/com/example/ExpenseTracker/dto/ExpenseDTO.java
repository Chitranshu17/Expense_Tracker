package com.example.ExpenseTracker.dto;

import lombok.Data;

import java.time.LocalDate;

///  It’s a design pattern used to transfer data between layers of an application —
/// like from the client (frontend) to the controller
/// , and then to the service or database layers — without exposing the full entity directly.
/// DTO gives you control over what's exposed to or accepted from the client.
///
/// Entities often have extra fields (like id, createdAt, user, etc.) you don’t want clients to set directly.
///
/// DTOs help with input validation, versioning, and security.

@Data
public class ExpenseDTO {
    private long id;

    private String title;

    private String description;

    private String category;

    private LocalDate date;

    private int amount;
}
