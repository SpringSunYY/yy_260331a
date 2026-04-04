package com.lz.contract.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Getter
public enum ThirdPartyStatusEnum {

    THIRD_PARTY_STATUS_1("1", "未校验"),
    THIRD_PARTY_STATUS_2("2", "已校验");

    private final String value;
    private final String label;

    ThirdPartyStatusEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    private static final Map<String, ThirdPartyStatusEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (ThirdPartyStatusEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    public static Optional<ThirdPartyStatusEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}