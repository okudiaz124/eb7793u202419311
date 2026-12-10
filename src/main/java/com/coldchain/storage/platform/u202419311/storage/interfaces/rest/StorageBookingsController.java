package com.coldchain.storage.platform.u202419311.storage.interfaces.rest;

import com.coldchain.storage.platform.u202419311.shared.application.result.Result;
import com.coldchain.storage.platform.u202419311.shared.interfaces.rest.StorageErrorResponses;
import com.coldchain.storage.platform.u202419311.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202419311.storage.domain.services.StorageBookingCommandService;
import com.coldchain.storage.platform.u202419311.storage.interfaces.rest.resources.CreateStorageBookingResource;
import com.coldchain.storage.platform.u202419311.storage.interfaces.rest.resources.StorageBookingResource;
import com.coldchain.storage.platform.u202419311.storage.interfaces.rest.transform.StorageResourceAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

/**
 * Exposes storage booking creation.
 * @author Matthew Shinko Okuhama Diaz
 */
@RestController
@RequestMapping("/api/v1/storage-bookings")
@RequiredArgsConstructor
public class StorageBookingsController {
    private final StorageBookingCommandService bookings;
    private final StorageErrorResponses errors;

    @PostMapping
    @Operation(summary = "Register a pending booking", description = "Reserves capacity and assigns the exclusive reception point.")
    @ApiResponse(responseCode = "201", description = "Booking committed", content = @Content(schema = @Schema(implementation = StorageBookingResource.class)))
    @ApiResponse(responseCode = "400", description = "Invalid request")
    @ApiResponse(responseCode = "404", description = "Room does not exist")
    @ApiResponse(responseCode = "409", description = "Room unavailable or concurrent booking")
    @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient capacity")
    public ResponseEntity<?> create(@RequestBody CreateStorageBookingResource body, Locale locale) {
        var result = bookings.handle(StorageResourceAssembler.toCommand(body));
        return switch (result) {
            case Result.Success<StorageBooking, String> ok -> ResponseEntity.status(201).body(StorageResourceAssembler.toResource(ok.value()));
            case Result.Failure<StorageBooking, String> failure -> errors.response(failure.error(), locale);
        };
    }
}

// Expone el registro de reservas
