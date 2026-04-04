package com.lz.contract.model.domain;

import java.io.Serializable;
import java.util.Map;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import com.lz.common.annotation.Excel;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
/**
 * 第三方信息对象 tb_third_party_info
 *
 * @author YY
 * @date 2026-04-03
 */
@TableName("tb_third_party_info")
@Data
public class ThirdPartyInfo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    @Excel(name = "编号")
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private Long contractId;

    /** 合同名称 */
    @Excel(name = "合同名称")
    private String name;

    /** 合同类型 */
    @Excel(name = "合同类型", dictType = "contract_template_type")
    private String type;

    /** 合同文件 */
    @Excel(name = "合同文件")
    private String fileUrl;

    /** 合同状态 */
    @Excel(name = "合同状态", dictType = "contract_status")
    private String contractStatus;

    /** 密钥信息 */
    @Excel(name = "密钥信息",type = Excel.Type.IMPORT)
    private Long keyId;
    @Excel(name = "密钥信息",type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String keyName;

    /** 校验状态 */
    @Excel(name = "校验状态", dictType = "third_party_status")
    private String status;

    @Excel(name = "校验时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date checkTime;

    /** 备注 */
    @Excel(name = "备注")
    private String remark;

    /** 创建人 */
    @Excel(name = "创建人")
    private String createBy;

    /** 用户 */
    @Excel(name = "用户",type = Excel.Type.IMPORT)
    private Long userId;
    @Excel(name = "用户",type = Excel.Type.EXPORT)
    @TableField(exist = false)
    private String userName;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createTime;

    /** 更新人 */
    @Excel(name = "更新人")
    private String updateBy;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date updateTime;

    /** 请求参数 */
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    @TableField(exist = false)
    private Map<String, Object> params;
}
