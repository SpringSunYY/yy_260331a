package com.lz.contract.model.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.lz.common.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

/**
 * 合同信息对象 tb_contract_info
 *
 * @author YY
 * @date 2026-04-03
 */
@TableName("tb_contract_info")
@Data
public class ContractInfo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @Excel(name = "编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 合同名称
     */
    @Excel(name = "合同名称")
    private String name;

    /**
     * 合同类型
     */
    @Excel(name = "合同类型", dictType = "contract_template_type")
    private String type;

    /**
     * 合同文件
     */
    @Excel(name = "合同文件")
    private String fileUrl;

    /**
     * 甲方
     */
    @Excel(name = "甲方")
    private String partyA;

    /**
     * 乙方
     */
    @Excel(name = "乙方")
    private String partyB;

    /**
     * 金额
     */
    @Excel(name = "金额")
    private Long amount;

    /**
     * 条款补充
     */
    @Excel(name = "条款补充")
    private String terms;

    /**
     * 合同状态
     */
    @Excel(name = "合同状态", dictType = "contract_status")
    private String status;

    /**
     * 密钥信息
     */
    @Excel(name = "密钥信息", type = Excel.Type.IMPORT)
    private Long keyId;
    @TableField(exist = false)
    @Excel(name = "密钥名称", type = Excel.Type.EXPORT)
    private String keyName;

    @Excel(name = "签署时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date signTime;

    /**
     * 审核状态
     */
    @Excel(name = "审核状态", dictType = "contract_audit_status")
    private String auditStatus;

    /**
     * 审核人
     */
    @Excel(name = "审核人")
    private String auditUser;

    /**
     * 审核时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date auditTime;

    /**
     * 审核描述
     */
    @Excel(name = "审核描述")
    private String auditDesc;

    /**
     * 备注
     */
    @Excel(name = "备注")
    private String remark;

    /**
     * 创建人
     */
    @Excel(name = "创建人", type = Excel.Type.IMPORT)
    private Long userId;
    @TableField(exist = false)
    @Excel(name = "创建人", type = Excel.Type.EXPORT)
    private String userName;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;

    /**
     * 更新人
     */
    @Excel(name = "更新人")
    private String updateBy;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updateTime;

    /**
     * 请求参数
     */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
