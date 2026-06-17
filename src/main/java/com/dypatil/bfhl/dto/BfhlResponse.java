package com.dypatil.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BfhlResponse {

    @JsonProperty("is_success")
    private boolean isSuccess;

    @JsonProperty("request_id")
    private String requestId;

    @JsonProperty("odd_numbers")
    private List<String> oddNumbers;

    @JsonProperty("even_numbers")
    private List<String> evenNumbers;

    @JsonProperty("alphabets")
    private List<String> alphabets;

    @JsonProperty("special_characters")
    private List<String> specialCharacters;

    @JsonProperty("sum")
    private String sum;

    @JsonProperty("largest_number")
    private String largestNumber;

    @JsonProperty("smallest_number")
    private String smallestNumber;

    @JsonProperty("alphabet_count")
    private Integer alphabetCount;

    @JsonProperty("number_count")
    private Integer numberCount;

    @JsonProperty("special_character_count")
    private Integer specialCharacterCount;

    @JsonProperty("contains_duplicates")
    private Boolean containsDuplicates;

    @JsonProperty("processing_time_ms")
    private Long processingTimeMs;

    @JsonProperty("alphabet_frequency")
    private Map<String, Integer> alphabetFrequency;

    @JsonProperty("unique_element_count")
    private Integer uniqueElementCount;

    @JsonProperty("sorted_numbers")
    private List<String> sortedNumbers;

    @JsonProperty("vowel_count")
    private Integer vowelCount;

    @JsonProperty("consonant_count")
    private Integer consonantCount;

    @JsonProperty("longest_alphabetic_value")
    private String longestAlphabeticValue;

    @JsonProperty("shortest_alphabetic_value")
    private String shortestAlphabeticValue;

    @JsonProperty("summary")
    private Summary summary;

    public BfhlResponse() {}

    public boolean isSuccess() { return isSuccess; }
    public String getRequestId() { return requestId; }
    public List<String> getOddNumbers() { return oddNumbers; }
    public List<String> getEvenNumbers() { return evenNumbers; }
    public List<String> getAlphabets() { return alphabets; }
    public List<String> getSpecialCharacters() { return specialCharacters; }
    public String getSum() { return sum; }
    public String getLargestNumber() { return largestNumber; }
    public String getSmallestNumber() { return smallestNumber; }
    public Integer getAlphabetCount() { return alphabetCount; }
    public Integer getNumberCount() { return numberCount; }
    public Integer getSpecialCharacterCount() { return specialCharacterCount; }
    public Boolean getContainsDuplicates() { return containsDuplicates; }
    public Long getProcessingTimeMs() { return processingTimeMs; }
    public Map<String, Integer> getAlphabetFrequency() { return alphabetFrequency; }
    public Integer getUniqueElementCount() { return uniqueElementCount; }
    public List<String> getSortedNumbers() { return sortedNumbers; }
    public Integer getVowelCount() { return vowelCount; }
    public Integer getConsonantCount() { return consonantCount; }
    public String getLongestAlphabeticValue() { return longestAlphabeticValue; }
    public String getShortestAlphabeticValue() { return shortestAlphabeticValue; }
    public Summary getSummary() { return summary; }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private BfhlResponse response = new BfhlResponse();

        public Builder isSuccess(boolean isSuccess) { response.isSuccess = isSuccess; return this; }
        public Builder requestId(String requestId) { response.requestId = requestId; return this; }
        public Builder oddNumbers(List<String> oddNumbers) { response.oddNumbers = oddNumbers; return this; }
        public Builder evenNumbers(List<String> evenNumbers) { response.evenNumbers = evenNumbers; return this; }
        public Builder alphabets(List<String> alphabets) { response.alphabets = alphabets; return this; }
        public Builder specialCharacters(List<String> specialCharacters) { response.specialCharacters = specialCharacters; return this; }
        public Builder sum(String sum) { response.sum = sum; return this; }
        public Builder largestNumber(String largestNumber) { response.largestNumber = largestNumber; return this; }
        public Builder smallestNumber(String smallestNumber) { response.smallestNumber = smallestNumber; return this; }
        public Builder alphabetCount(Integer alphabetCount) { response.alphabetCount = alphabetCount; return this; }
        public Builder numberCount(Integer numberCount) { response.numberCount = numberCount; return this; }
        public Builder specialCharacterCount(Integer specialCharacterCount) { response.specialCharacterCount = specialCharacterCount; return this; }
        public Builder containsDuplicates(Boolean containsDuplicates) { response.containsDuplicates = containsDuplicates; return this; }
        public Builder processingTimeMs(Long processingTimeMs) { response.processingTimeMs = processingTimeMs; return this; }
        public Builder alphabetFrequency(Map<String, Integer> alphabetFrequency) { response.alphabetFrequency = alphabetFrequency; return this; }
        public Builder uniqueElementCount(Integer uniqueElementCount) { response.uniqueElementCount = uniqueElementCount; return this; }
        public Builder sortedNumbers(List<String> sortedNumbers) { response.sortedNumbers = sortedNumbers; return this; }
        public Builder vowelCount(Integer vowelCount) { response.vowelCount = vowelCount; return this; }
        public Builder consonantCount(Integer consonantCount) { response.consonantCount = consonantCount; return this; }
        public Builder longestAlphabeticValue(String longestAlphabeticValue) { response.longestAlphabeticValue = longestAlphabeticValue; return this; }
        public Builder shortestAlphabeticValue(String shortestAlphabeticValue) { response.shortestAlphabeticValue = shortestAlphabeticValue; return this; }
        public Builder summary(Summary summary) { response.summary = summary; return this; }
        
        public BfhlResponse build() { return response; }
    }

    public static class Summary {
        @JsonProperty("total_elements_received")
        private int totalElementsReceived;

        @JsonProperty("valid_elements_processed")
        private int validElementsProcessed;

        @JsonProperty("invalid_elements_ignored")
        private int invalidElementsIgnored;

        public Summary() {}

        public int getTotalElementsReceived() { return totalElementsReceived; }
        public int getValidElementsProcessed() { return validElementsProcessed; }
        public int getInvalidElementsIgnored() { return invalidElementsIgnored; }

        public static Builder builder() {
            return new Builder();
        }

        public static class Builder {
            private Summary summary = new Summary();

            public Builder totalElementsReceived(int totalElementsReceived) { summary.totalElementsReceived = totalElementsReceived; return this; }
            public Builder validElementsProcessed(int validElementsProcessed) { summary.validElementsProcessed = validElementsProcessed; return this; }
            public Builder invalidElementsIgnored(int invalidElementsIgnored) { summary.invalidElementsIgnored = invalidElementsIgnored; return this; }
            
            public Summary build() { return summary; }
        }
    }
}
