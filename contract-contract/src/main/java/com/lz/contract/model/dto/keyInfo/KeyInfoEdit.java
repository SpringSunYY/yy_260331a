package com.lz.contract.model.dto.keyInfo;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import com.lz.contract.model.domain.KeyInfo;
/**
 * 密钥信息Vo对象 tb_key_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class KeyInfoEdit implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 编号 */
    private Long id;

    /** 密钥名称 */
    private String name;

    /** 公钥 */
    private String publicKey;

    /** 备注 */
    private String remark;

    /**
     * 对象转封装类
     *
     * @param keyInfoEdit 编辑对象
     * @return KeyInfo
     */
    public static KeyInfo editToObj(KeyInfoEdit keyInfoEdit) {
        if (keyInfoEdit == null) {
            return null;
        }
        KeyInfo keyInfo = new KeyInfo();
        BeanUtils.copyProperties(keyInfoEdit, keyInfo);
        return keyInfo;
    }
}
