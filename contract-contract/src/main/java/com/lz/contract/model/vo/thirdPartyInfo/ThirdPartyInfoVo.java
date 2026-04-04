package com.lz.contract.model.vo.thirdPartyInfo;

import java.io.Serializable;
import java.util.Date;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import com.lz.common.annotation.Excel;
import org.springframework.beans.BeanUtils;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.contract.model.domain.ThirdPartyInfo;
/**
 * 第三方信息Vo对象 tb_third_party_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class ThirdPartyInfoVo implements Serializable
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
    private String keyName;

    /** 校验状态 */
    private String status;

    @Excel(name = "校验时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date checkTime;

    /** 备注 */
    private String remark;

    /** 创建人 */
    private String createBy;

    /** 用户 */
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
     * @param thirdPartyInfo ThirdPartyInfo实体对象
     * @return ThirdPartyInfoVo
     */
    public static ThirdPartyInfoVo objToVo(ThirdPartyInfo thirdPartyInfo) {
        if (thirdPartyInfo == null) {
            return null;
        }
        ThirdPartyInfoVo thirdPartyInfoVo = new ThirdPartyInfoVo();
        BeanUtils.copyProperties(thirdPartyInfo, thirdPartyInfoVo);
        return thirdPartyInfoVo;
    }
}
