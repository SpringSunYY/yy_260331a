package com.lz.contract.model.dto.contractInfo;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.contract.model.domain.ContractInfo;
/**
 * 合同信息Vo对象 tb_contract_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ContractInfoInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 合同名称 */
    private String name;

    /** 合同类型 */
    private String type;

    /** 合同文件 */
    private String fileUrl;

    /** 甲方 */
    private String partyA;

    /** 乙方 */
    private String partyB;

    /** 金额 */
    private Long amount;

    /** 条款补充 */
    private String terms;

    /** 合同状态 */
    private String status;

    /** 密钥信息 */
    private Long keyId;

    /** 审核状态 */
    private String auditStatus;

    /** 审核人 */
    private String auditUser;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date auditTime;

    /** 审核描述 */
    private String auditDesc;

    /** 备注 */
    private String remark;

    /**
     * 对象转封装类
     *
     * @param contractInfoInsert 插入对象
     * @return ContractInfoInsert
     */
    public static ContractInfo insertToObj(ContractInfoInsert contractInfoInsert) {
        if (contractInfoInsert == null) {
            return null;
        }
        ContractInfo contractInfo = new ContractInfo();
        BeanUtils.copyProperties(contractInfoInsert, contractInfo);
        return contractInfo;
    }
}
