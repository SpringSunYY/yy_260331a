package com.lz.contract.model.dto.contractTemplateInfo;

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
import com.lz.contract.model.domain.ContractTemplateInfo;
/**
 * 合同模板信息Query对象 tb_contract_template_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ContractTemplateInfoQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 模板名称 */
    private String name;

    /** 模板类型 */
    private String type;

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
     * @param contractTemplateInfoQuery 查询对象
     * @return ContractTemplateInfo
     */
    public static ContractTemplateInfo queryToObj(ContractTemplateInfoQuery contractTemplateInfoQuery) {
        if (contractTemplateInfoQuery == null) {
            return null;
        }
        ContractTemplateInfo contractTemplateInfo = new ContractTemplateInfo();
        BeanUtils.copyProperties(contractTemplateInfoQuery, contractTemplateInfo);
        return contractTemplateInfo;
    }
}
