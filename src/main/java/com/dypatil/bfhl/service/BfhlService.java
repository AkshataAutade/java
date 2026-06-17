package com.dypatil.bfhl.service;

import com.dypatil.bfhl.dto.BfhlRequest;
import com.dypatil.bfhl.dto.BfhlResponse;

import java.util.concurrent.CompletableFuture;

public interface BfhlService {
    BfhlResponse processRequestSync(BfhlRequest request, String requestId);
    CompletableFuture<Void> processRequestAsync(BfhlRequest request, String requestId);
}
