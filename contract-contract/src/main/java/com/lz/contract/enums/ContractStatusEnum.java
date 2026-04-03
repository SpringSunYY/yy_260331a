package com.lz.contract.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Getter
public enum ContractStatusEnum {

    CONTRACT_STATUS_1("1", "待审核"),
    CONTRACT_STATUS_2("2", "待签署"),
    CONTRACT_STATUS_3("3", "已签署");

    private final String value;
    private final String label;

    ContractStatusEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    private static final Map<String, ContractStatusEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (ContractStatusEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    public static Optional<ContractStatusEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}