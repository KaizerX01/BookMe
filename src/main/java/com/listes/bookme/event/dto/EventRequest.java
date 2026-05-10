package com.listes.bookme.event.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class EventRequest {
    @NotBlank(message = "Event name must not be blank")
    private String name;

    @NotEmpty
    private int totalSeats;

    @NotEmpty
    private int availableSeats;
}
