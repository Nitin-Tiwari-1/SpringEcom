package com.nitin.SpringEcom.model.dto;

import java.math.BigDecimal;
import java.math.BigInteger;

public record OrderItemResponse(
        String productName,
        int quantity,
        BigDecimal totalPrice
) {
}
