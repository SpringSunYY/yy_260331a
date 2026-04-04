package com.lz.contract.model.vo.contractTemplateInfo;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.contract.model.domain.ContractTemplateInfo;
/**
 * 合同模板信息Vo对象 tb_contract_template_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ContractTemplateInfoVo implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 模板名称 */
    private String name;

    /** 模板类型 */
    private String type;

    /** 模板文件 */
    private String fileUrl;

    /** 备注 */
    private String remark;

    /** 创建人 */
    private Long userId;
    private String userName;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /** 更新人 */
    private String updateBy;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date updateTime;


     /**
     * 对象转封装类
     *
     * @param contractTemplateInfo ContractTemplateInfo实体对象
     * @return ContractTemplateInfoVo
     */
    public static ContractTemplateInfoVo objToVo(ContractTemplateInfo contractTemplateInfo) {
        if (contractTemplateInfo == null) {
            return null;
        }
        ContractTemplateInfoVo contractTemplateInfoVo = new ContractTemplateInfoVo();
        BeanUtils.copyProperties(contractTemplateInfo, contractTemplateInfoVo);
        return contractTemplateInfoVo;
    }
}
