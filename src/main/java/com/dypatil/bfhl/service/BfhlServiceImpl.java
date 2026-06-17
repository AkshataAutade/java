package com.dypatil.bfhl.service;

import com.dypatil.bfhl.dto.BfhlRequest;
import com.dypatil.bfhl.dto.BfhlResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.text.DecimalFormat;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final Logger log = LoggerFactory.getLogger(BfhlServiceImpl.class);

    private static final DecimalFormat df = new DecimalFormat("0.##");

    @Override
    public BfhlResponse processRequestSync(BfhlRequest request, String requestId) {
        long startTime = System.currentTimeMillis();

        int totalReceived = request.getData() != null ? request.getData().size() : 0;

        List<String> validData = request.getData() != null ? request.getData().stream()
                .filter(s -> s != null && !s.trim().isEmpty())
                .collect(Collectors.toList()) : new ArrayList<>();

        int invalidIgnored = totalReceived - validData.size();

        Set<String> uniqueSet = new HashSet<>(validData);
        boolean containsDuplicates = validData.size() != uniqueSet.size();

        List<String> uniqueData = new ArrayList<>(uniqueSet);
        int validProcessed = uniqueData.size();

        ProcessingContext ctx = new ProcessingContext();

        for (String item : uniqueData) {
            boolean isPureNumber = item.matches("^-?\\d+(\\.\\d+)?$");
            boolean isPureAlpha = item.matches("^[a-zA-Z]+$");
            boolean isPureSpecial = item.matches("^[^a-zA-Z0-9\\s]+$");

            if (isPureNumber) {
                processNumber(item, ctx);
            } else if (isPureAlpha) {
                processAlphabet(item.toUpperCase(), ctx);
            } else if (isPureSpecial) {
                ctx.specialCharacters.add(item);
                ctx.specialCharCount++;
            } else {
                // Alphanumeric strings: extract numbers and alphabets
                Matcher numMatcher = Pattern.compile("-?\\d+(\\.\\d+)?").matcher(item);
                while (numMatcher.find()) {
                    processNumber(numMatcher.group(), ctx);
                }

                Matcher alphaMatcher = Pattern.compile("[a-zA-Z]+").matcher(item);
                while (alphaMatcher.find()) {
                    processAlphabet(alphaMatcher.group().toUpperCase(), ctx);
                }

                Matcher specMatcher = Pattern.compile("[^a-zA-Z0-9\\s]+").matcher(item);
                while (specMatcher.find()) {
                    String sp = specMatcher.group();
                    if (!ctx.specialCharacters.contains(sp)) {
                         ctx.specialCharacters.add(sp);
                         ctx.specialCharCount++;
                    }
                }
            }
        }

        ctx.allNumbers.sort(Double::compareTo);
        List<String> sortedNumbersStr = ctx.allNumbers.stream()
                .map(df::format)
                .collect(Collectors.toList());

        long processingTime = System.currentTimeMillis() - startTime;

        BfhlResponse.Summary summary = BfhlResponse.Summary.builder()
                .totalElementsReceived(totalReceived)
                .validElementsProcessed(validProcessed)
                .invalidElementsIgnored(invalidIgnored)
                .build();

        return BfhlResponse.builder()
                .isSuccess(true)
                .requestId(requestId)
                .oddNumbers(ctx.oddNumbers)
                .evenNumbers(ctx.evenNumbers)
                .alphabets(ctx.alphabets)
                .specialCharacters(ctx.specialCharacters)
                .sum(ctx.numberCount > 0 ? df.format(ctx.sum) : "0")
                .largestNumber(ctx.numberCount > 0 ? df.format(ctx.largest) : null)
                .smallestNumber(ctx.numberCount > 0 ? df.format(ctx.smallest) : null)
                .alphabetCount(ctx.alphabets.size())
                .numberCount(ctx.numberCount)
                .specialCharacterCount(ctx.specialCharCount)
                .containsDuplicates(containsDuplicates)
                .processingTimeMs(processingTime)
                .alphabetFrequency(ctx.alphabetFrequency)
                .uniqueElementCount(validProcessed)
                .sortedNumbers(sortedNumbersStr)
                .vowelCount(ctx.vowelCount)
                .consonantCount(ctx.consonantCount)
                .longestAlphabeticValue(ctx.longestAlphabet)
                .shortestAlphabeticValue(ctx.shortestAlphabet)
                .summary(summary)
                .build();
    }

    @Override
    @Async
    public CompletableFuture<Void> processRequestAsync(BfhlRequest request, String requestId) {
        log.info("Started async processing for request: {}", requestId);
        BfhlResponse response = processRequestSync(request, requestId);
        log.info("Finished async processing for request: {}. Response summary: {}", requestId, response.getSummary());
        // In a real system, we'd save the response to a database or cache, or send a webhook
        return CompletableFuture.completedFuture(null);
    }

    private void processNumber(String numStr, ProcessingContext ctx) {
        try {
            double val = Double.parseDouble(numStr);
            ctx.allNumbers.add(val);
            ctx.sum += val;

            if (val > ctx.largest) ctx.largest = val;
            if (val < ctx.smallest) ctx.smallest = val;

            if (val % 1 == 0) {
                long intVal = (long) val;
                if (intVal % 2 == 0) {
                    ctx.evenNumbers.add(numStr);
                } else {
                    ctx.oddNumbers.add(numStr);
                }
            }
            ctx.numberCount++;
        } catch (NumberFormatException e) {
            log.warn("Failed to parse number: {}", numStr);
        }
    }

    private void processAlphabet(String alphaStr, ProcessingContext ctx) {
        ctx.alphabets.add(alphaStr);
        
        for (char c : alphaStr.toCharArray()) {
            if ("AEIOU".indexOf(c) != -1) {
                ctx.vowelCount++;
            } else if (Character.isLetter(c)) {
                ctx.consonantCount++;
            }
            String charStr = String.valueOf(c);
            ctx.alphabetFrequency.put(charStr, ctx.alphabetFrequency.getOrDefault(charStr, 0) + 1);
        }

        if (ctx.longestAlphabet == null || alphaStr.length() > ctx.longestAlphabet.length()) {
            ctx.longestAlphabet = alphaStr;
        }
        if (ctx.shortestAlphabet == null || alphaStr.length() < ctx.shortestAlphabet.length()) {
            ctx.shortestAlphabet = alphaStr;
        }
    }

    private static class ProcessingContext {
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        List<Double> allNumbers = new ArrayList<>();

        double sum = 0;
        double largest = Double.NEGATIVE_INFINITY;
        double smallest = Double.POSITIVE_INFINITY;
        
        int numberCount = 0;
        int specialCharCount = 0;
        int vowelCount = 0;
        int consonantCount = 0;

        Map<String, Integer> alphabetFrequency = new HashMap<>();
        String longestAlphabet = null;
        String shortestAlphabet = null;
    }
}
