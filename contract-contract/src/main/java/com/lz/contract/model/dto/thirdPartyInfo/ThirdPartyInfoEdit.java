package com.lz.contract.model.dto.thirdPartyInfo;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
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
public class ThirdPartyInfoEdit implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 公钥 */
    @NotEmpty(message = "公钥不能为空")
    private String publicKey;


    /** 备注 */
    private String remark;


    /**
     * 对象转封装类
     *
     * @param thirdPartyInfoEdit 编辑对象
     * @return ThirdPartyInfo
     */
    public static ThirdPartyInfo editToObj(ThirdPartyInfoEdit thirdPartyInfoEdit) {
        if (thirdPartyInfoEdit == null) {
            return null;
        }
        ThirdPartyInfo thirdPartyInfo = new ThirdPartyInfo();
        BeanUtils.copyProperties(thirdPartyInfoEdit, thirdPartyInfo);
        return thirdPartyInfo;
    }
}
