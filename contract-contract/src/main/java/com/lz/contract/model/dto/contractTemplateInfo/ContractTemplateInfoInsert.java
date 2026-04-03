package com.lz.contract.model.dto.contractTemplateInfo;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.contract.model.domain.ContractTemplateInfo;
/**
 * 合同模板信息Vo对象 tb_contract_template_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ContractTemplateInfoInsert implements Serializable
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

    /**
     * 对象转封装类
     *
     * @param contractTemplateInfoInsert 插入对象
     * @return ContractTemplateInfoInsert
     */
    public static ContractTemplateInfo insertToObj(ContractTemplateInfoInsert contractTemplateInfoInsert) {
        if (contractTemplateInfoInsert == null) {
            return null;
        }
        ContractTemplateInfo contractTemplateInfo = new ContractTemplateInfo();
        BeanUtils.copyProperties(contractTemplateInfoInsert, contractTemplateInfo);
        return contractTemplateInfo;
    }
}
