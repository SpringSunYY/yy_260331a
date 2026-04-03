package com.lz.contract.model.dto.thirdPartyInfo;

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
import com.lz.contract.model.domain.ThirdPartyInfo;
/**
 * 第三方信息Query对象 tb_third_party_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ThirdPartyInfoQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 合同编号 */
    private Long contractId;

    /** 合同名称 */
    private String name;

    /** 合同类型 */
    private String type;

    /** 合同状态 */
    private String contractStatus;

    /** 校验状态 */
    private String status;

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
     * @param thirdPartyInfoQuery 查询对象
     * @return ThirdPartyInfo
     */
    public static ThirdPartyInfo queryToObj(ThirdPartyInfoQuery thirdPartyInfoQuery) {
        if (thirdPartyInfoQuery == null) {
            return null;
        }
        ThirdPartyInfo thirdPartyInfo = new ThirdPartyInfo();
        BeanUtils.copyProperties(thirdPartyInfoQuery, thirdPartyInfo);
        return thirdPartyInfo;
    }
}
