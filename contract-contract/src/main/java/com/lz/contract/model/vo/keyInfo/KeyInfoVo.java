package com.lz.contract.model.vo.keyInfo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.contract.model.domain.KeyInfo;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;
import java.util.Date;

/**
 * 密钥信息Vo对象 tb_key_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class KeyInfoVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    private Long id;

    /**
     * 密钥名称
     */
    private String name;

    /**
     * 公钥
     */
    private String publicKey;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建人
     */
    private Long userId;
    /**
     * 创建人名称
     */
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
     * @param keyInfo KeyInfo实体对象
     * @return KeyInfoVo
     */
    public static KeyInfoVo objToVo(KeyInfo keyInfo) {
        if (keyInfo == null) {
            return null;
        }
        KeyInfoVo keyInfoVo = new KeyInfoVo();
        BeanUtils.copyProperties(keyInfo, keyInfoVo);
        return keyInfoVo;
    }
}
