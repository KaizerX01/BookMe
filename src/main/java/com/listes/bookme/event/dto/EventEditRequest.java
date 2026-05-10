package com.listes.bookme.event.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class EventEditRequest {
    private String name;

    private int totalSeats;

    private int availableSeats;
}
