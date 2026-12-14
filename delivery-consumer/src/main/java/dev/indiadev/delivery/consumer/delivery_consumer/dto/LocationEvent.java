package dev.indiadev.delivery.consumer.delivery_consumer.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

public record LocationEvent (
    @NotBlank String orderId,
    @NotBlank String riderId,
    @NotBlank String eventType,
    @NotNull Double lat,
    @NotNull Double lng,
    @NotNull Instant timestamp
){

}
