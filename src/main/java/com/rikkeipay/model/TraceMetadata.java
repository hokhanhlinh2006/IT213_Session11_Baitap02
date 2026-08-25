package com.rikkeipay.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.Map;

/**
 * Metadata cho Trace gắn trên Langfuse.
 */
public record TraceMetadata(
        String department,
        String environment,
        String userId,
        String sessionId,
        String model,
        BigDecimal estimatedCost
) {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * Chuyển đổi TraceMetadata sang định dạng chuỗi JSON.
     *
     * @return Chuỗi JSON String của metadata
     */
    public String toJsonString() {
        try {
            return MAPPER.writeValueAsString(this);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Không thể chuyển đổi TraceMetadata sang JSON", e);
        }
    }

    /**
     * Chuyển đổi TraceMetadata sang Map (để nhúng vào metadata của Trace cho các SDK hỗ trợ Map).
     *
     * @return Map biểu diễn các thuộc tính của TraceMetadata
     */
    public Map<String, Object> toMap() {
        return MAPPER.convertValue(this, new TypeReference<Map<String, Object>>() {});
    }
}
