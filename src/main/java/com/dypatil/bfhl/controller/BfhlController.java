package com.dypatil.bfhl.controller;

import com.dypatil.bfhl.dto.BfhlRequest;
import com.dypatil.bfhl.dto.BfhlResponse;
import com.dypatil.bfhl.service.BfhlService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@RestController
@RequestMapping("/bfhl")
@Tag(name = "BFHL Data Processor", description = "Endpoints for processing mixed arrays of data for the D.Y. Patil assignment")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    @Operation(summary = "Process mixed array", description = "Accepts a list of strings and returns detailed categorizations and metrics.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully processed the request"),
            @ApiResponse(responseCode = "202", description = "Payload too large, processing asynchronously"),
            @ApiResponse(responseCode = "400", description = "Invalid request format or payload"),
            @ApiResponse(responseCode = "429", description = "Rate limit exceeded")
    })
    public ResponseEntity<?> processData(
            @Valid @RequestBody BfhlRequest request,
            @RequestHeader(value = "X-Request-Id", required = false, defaultValue = "REQ-UNKNOWN") String requestId) {
        
        // Bonus Requirement: implement async for large payloads (>10000 records)
        if (request.getData() != null && request.getData().size() > 10000) {
            bfhlService.processRequestAsync(request, requestId);
            
            Map<String, Object> asyncResponse = new HashMap<>();
            asyncResponse.put("is_success", true);
            asyncResponse.put("request_id", requestId);
            asyncResponse.put("correlation_id", "CORR-" + System.currentTimeMillis());
            asyncResponse.put("message", "Payload is too large. Processing asynchronously.");
            
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(asyncResponse);
        }

        BfhlResponse response = bfhlService.processRequestSync(request, requestId);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Get Operation Code", description = "Returns a hardcoded operation code.")
    @ApiResponse(responseCode = "200", description = "Successfully retrieved operation code")
    public ResponseEntity<?> getOperationCode() {
        Map<String, Integer> response = new HashMap<>();
        response.put("operation_code", 1);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
