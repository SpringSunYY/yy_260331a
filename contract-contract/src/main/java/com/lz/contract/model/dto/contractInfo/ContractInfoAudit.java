package com.lz.contract.model.dto.contractInfo;

import com.lz.contract.model.domain.ContractInfo;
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
public class ContractInfoAudit implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    private Long id;

    /**
     * 审核状态
     */
    private String auditStatus;


    /**
     * 审核描述
     */
    private String auditDesc;


    /**
     * 对象转封装类
     *
     * @param contractInfoEdit 编辑对象
     * @return ContractInfo
     */
    public static ContractInfo auditToObj(ContractInfoAudit contractInfoEdit) {
        if (contractInfoEdit == null) {
            return null;
        }
        ContractInfo contractInfo = new ContractInfo();
        BeanUtils.copyProperties(contractInfoEdit, contractInfo);
        return contractInfo;
    }
}
