package com.lz.contract.enums;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Getter
public enum ContractAuditStatusEnum {

    CONTRACT_AUDIT_STATUS_1("1", "待审核"),
    CONTRACT_AUDIT_STATUS_2("2", "通过"),
    CONTRACT_AUDIT_STATUS_3("3", "拒绝");

    private final String value;
    private final String label;

    ContractAuditStatusEnum(String value, String label) {
        this.value = value;
        this.label = label;
    }

    private static final Map<String, ContractAuditStatusEnum> VALUE_TO_ENUM = new HashMap<>();

    static {
        for (ContractAuditStatusEnum item : values()) {
            VALUE_TO_ENUM.put(item.value, item);
        }
    }

    public static Optional<ContractAuditStatusEnum> getEnumByValue(String value) {
        if (value == null || value.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(VALUE_TO_ENUM.get(value));
    }
}