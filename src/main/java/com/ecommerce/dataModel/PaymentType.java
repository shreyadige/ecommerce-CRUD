package com.ecommerce.dataModel;

import lombok.Getter;

@Getter
public enum PaymentType {

    CREDIT_CARD("Credit Card"),
    DEBIT_CARD("Debit Card"),
    ONLINE("Online"),
    BANK_TRANSFER("Bank Transfer"),
    CASH_ON_DELIVERY("Cash on Delivery");

    private final String displayName;

    PaymentType(String displayName) {
        this.displayName = displayName;
    }

    public static PaymentType fromDisplayName(String displayName) {
        for (PaymentType type : values()) {
            if (type.getDisplayName().equalsIgnoreCase(displayName)) {
                return type;
            }
        }
        throw new IllegalArgumentException("No PaymentType found for display name: " + displayName);
    }
}
