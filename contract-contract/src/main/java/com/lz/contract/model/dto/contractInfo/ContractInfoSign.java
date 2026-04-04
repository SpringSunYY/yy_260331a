package com.lz.contract.model.dto.contractInfo;

import com.lz.contract.model.domain.ContractInfo;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
 * 合同信息Vo对象 tb_contract_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ContractInfoSign implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @NotNull(message = "编号不能为空")
    private Long id;

    /**
     * 密钥
     */
    @NotEmpty(message = "密钥不能为空")
    private String privateKey;

    /**
     * 对象转封装类
     *
     * @param contractInfoEdit 编辑对象
     * @return ContractInfo
     */
    public static ContractInfo signToObj(ContractInfoSign contractInfoEdit) {
        if (contractInfoEdit == null) {
            return null;
        }
        ContractInfo contractInfo = new ContractInfo();
        BeanUtils.copyProperties(contractInfoEdit, contractInfo);
        return contractInfo;
    }
}
