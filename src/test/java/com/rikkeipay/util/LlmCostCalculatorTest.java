package com.rikkeipay.util;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LlmCostCalculatorTest {

    private LlmCostCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new LlmCostCalculator();
    }

    @Test
    void testCalculateCost_Case1() {
        // Test case 1: input=15000, output=1200
        long inputTokens = 15000;
        long outputTokens = 1200;
        String model = "gemini-2.5-flash";

        BigDecimal cost = calculator.calculateCost(inputTokens, outputTokens, model);
        
        // Input: 15000 * (0.075 / 1M) = 0.001125
        // Output: 1200 * (0.300 / 1M) = 0.000360
        // Total: 0.001485
        
        String expectedCostString = "0.001485";
        assertEquals(0, new BigDecimal(expectedCostString).compareTo(cost), "Giá trị chi phí tính toán không chính xác ở Case 1");
        
        String formattedCost = calculator.formatCost(cost);
        assertEquals("$0.00148500", formattedCost, "Chuỗi định dạng tiền tệ không chính xác ở Case 1");
        
        System.out.println("Test Case 1 Passed -> Total Cost: " + cost + " | Formatted: " + formattedCost);
    }

    @Test
    void testCalculateCost_Case2() {
        // Test case 2: input=250000, output=45000
        long inputTokens = 250000;
        long outputTokens = 45000;
        String model = "gemini-2.5-flash";

        BigDecimal cost = calculator.calculateCost(inputTokens, outputTokens, model);
        
        // Input: 250000 * (0.075 / 1M) = 0.01875
        // Output: 45000 * (0.300 / 1M) = 0.0135
        // Total: 0.03225
        
        String expectedCostString = "0.03225";
        assertEquals(0, new BigDecimal(expectedCostString).compareTo(cost), "Giá trị chi phí tính toán không chính xác ở Case 2");

        String formattedCost = calculator.formatCost(cost);
        assertEquals("$0.03225000", formattedCost, "Chuỗi định dạng tiền tệ không chính xác ở Case 2");
        
        System.out.println("Test Case 2 Passed -> Total Cost: " + cost + " | Formatted: " + formattedCost);
    }
}
