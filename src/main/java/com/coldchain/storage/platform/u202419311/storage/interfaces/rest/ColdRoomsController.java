package com.coldchain.storage.platform.u202419311.storage.interfaces.rest;

import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import java.util.List;
import com.coldchain.storage.platform.u202419311.storage.application.internal.queryservices.ColdRoomQueryService;
import com.coldchain.storage.platform.u202419311.storage.interfaces.rest.resources.ColdRoomResource;
import com.coldchain.storage.platform.u202419311.storage.interfaces.rest.transform.StorageResourceAssembler;

/**
 * Exposes the cold room collection.
 * @author Matthew Shinko Okuhama Diaz
 */
@RestController
@RequestMapping("/api/v1/cold-rooms")
@RequiredArgsConstructor
public class ColdRoomsController {
    private final ColdRoomQueryService rooms;

    @GetMapping
    @Operation(summary = "List cold rooms", description = "Returns available capacity and reception point occupancy.")
    @ApiResponse(responseCode = "200", description = "All cold rooms")
    public List<ColdRoomResource> list() {
        return rooms.findAll().stream().map(StorageResourceAssembler::toResource).toList();
    }
}

// Expone la consulta de cámaras frigoríficas
