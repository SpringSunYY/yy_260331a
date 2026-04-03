package com.lz.contract.model.vo.keyInfo;

import com.lz.contract.model.domain.KeyInfo;
import lombok.Data;
import org.springframework.beans.BeanUtils;

import java.io.Serializable;

/**
 * 密钥信息Vo对象 tb_key_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class KeyInfoGenerateVo implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 公钥
     */
    private String publicKey;

    /**
     * 密钥
     */
    private String privateKey;

    /**
     * 对象转封装类
     *
     * @param keyInfo KeyInfo实体对象
     * @return KeyInfoVo
     */
    public static KeyInfoGenerateVo objToVo(KeyInfo keyInfo) {
        if (keyInfo == null) {
            return null;
        }
        KeyInfoGenerateVo keyInfoVo = new KeyInfoGenerateVo();
        BeanUtils.copyProperties(keyInfo, keyInfoVo);
        return keyInfoVo;
    }
}
