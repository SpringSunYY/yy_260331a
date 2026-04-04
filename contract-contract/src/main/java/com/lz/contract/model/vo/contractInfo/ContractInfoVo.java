package com.lz.contract.model.vo.contractInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.contract.model.domain.ContractInfo;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 合同信息Vo对象 tb_contract_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ContractInfoVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    private Long id;

    /**
     * 合同名称
     */
    private String name;

    /**
     * 合同类型
     */
    private String type;

    /**
     * 合同文件
     */
    private String fileUrl;

    /**
     * 甲方
     */
    private String partyA;

    /**
     * 乙方
     */
    private String partyB;

    /**
     * 金额
     */
    private Long amount;

    /**
     * 条款补充
     */
    private String terms;

    /**
     * 合同状态
     */
    private String status;

    /**
     * 密钥信息
     */
    private Long keyId;
    /**
     * 密钥信息
     */
    private String keyName;

    /**
     * 签署时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signTime;

    /**
     * 审核状态
     */
    private String auditStatus;

    /**
     * 审核人
     */
    private String auditUser;

    /**
     * 审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date auditTime;

    /**
     * 审核描述
     */
    private String auditDesc;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人
     */
    private Long userId;
    private String userName;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**
     * 更新人
     */
    private String updateBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;


    /**
     * 对象转封装类
     *
     * @param contractInfo ContractInfo实体对象
     * @return ContractInfoVo
     */
    public static ContractInfoVo objToVo(ContractInfo contractInfo) {
        if (contractInfo == null) {
            return null;
        }
        ContractInfoVo contractInfoVo = new ContractInfoVo();
        BeanUtils.copyProperties(contractInfo, contractInfoVo);
        return contractInfoVo;
    }
}
