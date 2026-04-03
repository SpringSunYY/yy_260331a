package com.lz.contract.model.dto.thirdPartyInfo;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.contract.model.domain.ThirdPartyInfo;
/**
 * 第三方信息Vo对象 tb_third_party_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ThirdPartyInfoInsert implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 合同编号 */
    private Long contractId;

    /** 合同名称 */
    private String name;

    /** 合同类型 */
    private String type;

    /** 合同文件 */
    private String fileUrl;

    /** 合同状态 */
    private String contractStatus;

    /** 密钥信息 */
    private Long keyId;

    /** 校验状态 */
    private String status;

    /** 备注 */
    private String remark;

    /** 用户 */
    private Long userId;

    /**
     * 对象转封装类
     *
     * @param thirdPartyInfoInsert 插入对象
     * @return ThirdPartyInfoInsert
     */
    public static ThirdPartyInfo insertToObj(ThirdPartyInfoInsert thirdPartyInfoInsert) {
        if (thirdPartyInfoInsert == null) {
            return null;
        }
        ThirdPartyInfo thirdPartyInfo = new ThirdPartyInfo();
        BeanUtils.copyProperties(thirdPartyInfoInsert, thirdPartyInfo);
        return thirdPartyInfo;
    }
}
