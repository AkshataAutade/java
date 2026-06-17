package com.dypatil.bfhl.service;

import com.dypatil.bfhl.dto.BfhlRequest;
import com.dypatil.bfhl.dto.BfhlResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceImplTest {

    private BfhlServiceImpl bfhlService;

    @BeforeEach
    void setUp() {
        bfhlService = new BfhlServiceImpl();
    }

    @Test
    void testProcessData_Example1() {
        BfhlRequest request = new BfhlRequest();
        request.setData(Arrays.asList("A", "1", "22", "$", "B", "7"));
        
        BfhlResponse response = bfhlService.processRequestSync(request, "REQ-1001");
        
        assertTrue(response.isSuccess());
        assertEquals("REQ-1001", response.getRequestId());
        
        // Output from Ex 1: odd: 1, 7; even: 22; alpha: A, B; special: $
        assertTrue(response.getOddNumbers().containsAll(Arrays.asList("1", "7")));
        assertTrue(response.getEvenNumbers().contains("22"));
        assertTrue(response.getAlphabets().containsAll(Arrays.asList("A", "B")));
        assertTrue(response.getSpecialCharacters().contains("$"));
        
        assertEquals("30", response.getSum());
        assertEquals("22", response.getLargestNumber());
        assertEquals("1", response.getSmallestNumber());
        
        assertEquals(2, response.getAlphabetCount());
        assertEquals(3, response.getNumberCount());
        assertEquals(1, response.getSpecialCharacterCount());
        assertFalse(response.getContainsDuplicates());
    }

    @Test
    void testProcessData_Example5() {
        BfhlRequest request = new BfhlRequest();
        // The original example had nulls and empty strings. We handle them.
        request.setData(Arrays.asList("ABC", "123", "A1B2", "$", "%", "-50", "0", "xyz", "", null, "999", "Test99", "&"));
        
        BfhlResponse response = bfhlService.processRequestSync(request, "REQ-1005");
        
        assertTrue(response.isSuccess());
        // Since we explicitly extract numbers from A1B2 (1, 2) and Test99 (99), 
        // the sum and numbers will differ from Example 5, but will follow the text requirements.
        assertTrue(response.getAlphabets().containsAll(Arrays.asList("ABC", "A", "B", "XYZ", "TEST")));
        assertEquals(3, response.getVowelCount());
        
        // Special characters $, %, &
        assertTrue(response.getSpecialCharacters().containsAll(Arrays.asList("$", "%", "&")));
    }
}
