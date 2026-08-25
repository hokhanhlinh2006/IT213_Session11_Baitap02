package com.rikkeipay.util;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

public class LlmCostCalculator {

    private static final BigDecimal INPUT_PRICE_PER_MILLION = new BigDecimal("0.075");
    private static final BigDecimal OUTPUT_PRICE_PER_MILLION = new BigDecimal("0.300");
    private static final BigDecimal ONE_MILLION = new BigDecimal("1000000");

    /**
     * Tính toán chi phí cho việc sử dụng LLM dựa trên số lượng Input và Output tokens.
     * Sử dụng BigDecimal và RoundingMode.HALF_UP để đảm bảo độ chính xác.
     *
     * @param inputTokens Số input tokens
     * @param outputTokens Số output tokens
     * @param model Tên model (để linh hoạt về sau, hiện tại đang áp dụng giá cho gemini-2.5-flash)
     * @return Tổng chi phí (BigDecimal)
     */
    public BigDecimal calculateCost(long inputTokens, long outputTokens, String model) {
        // Validation hoặc phân nhánh model có thể đặt ở đây trong tương lai.
        // Hiện tại đề bài quy định sử dụng giá cố định cho gemini-2.5-flash qua OpenRouter.

        BigDecimal inputCost = new BigDecimal(inputTokens)
                .multiply(INPUT_PRICE_PER_MILLION)
                .divide(ONE_MILLION, 10, RoundingMode.HALF_UP);

        BigDecimal outputCost = new BigDecimal(outputTokens)
                .multiply(OUTPUT_PRICE_PER_MILLION)
                .divide(ONE_MILLION, 10, RoundingMode.HALF_UP);

        return inputCost.add(outputCost);
    }

    /**
     * Định dạng chi phí hiển thị với 8 chữ số thập phân phục vụ ghi log kiểm toán.
     * VD: $0.00000000
     *
     * @param cost Tổng chi phí cần định dạng
     * @return Chuỗi định dạng của chi phí
     */
    public String formatCost(BigDecimal cost) {
        if (cost == null) {
            return "$0.00000000";
        }
        
        // Làm tròn lại 8 chữ số thập phân cho chuẩn
        BigDecimal roundedCost = cost.setScale(8, RoundingMode.HALF_UP);
        
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.US);
        DecimalFormat df = new DecimalFormat("B0.00000000", symbols);
        
        // Cần replace 'B' thành '$' để tránh vấn đề font/locale với ký hiệu tiền tệ mặc định
        return df.format(roundedCost).replace("B", "$");
    }
}
