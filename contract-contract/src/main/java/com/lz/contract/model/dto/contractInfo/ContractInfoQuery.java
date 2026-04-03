package com.lz.contract.model.dto.contractInfo;

import java.util.Map;
import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.beans.BeanUtils;
import com.baomidou.mybatisplus.annotation.TableField;
import com.lz.contract.model.domain.ContractInfo;
/**
 * 合同信息Query对象 tb_contract_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ContractInfoQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 合同名称 */
    private String name;

    /** 合同类型 */
    private String type;

    /** 甲方 */
    private String partyA;

    /** 乙方 */
    private String partyB;

    /** 合同状态 */
    private String status;

    /** 审核状态 */
    private String auditStatus;

    /** 审核人 */
    private String auditUser;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date auditTime;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;

    /**
     * 对象转封装类
     *
     * @param contractInfoQuery 查询对象
     * @return ContractInfo
     */
    public static ContractInfo queryToObj(ContractInfoQuery contractInfoQuery) {
        if (contractInfoQuery == null) {
            return null;
        }
        ContractInfo contractInfo = new ContractInfo();
        BeanUtils.copyProperties(contractInfoQuery, contractInfo);
        return contractInfo;
    }
}
