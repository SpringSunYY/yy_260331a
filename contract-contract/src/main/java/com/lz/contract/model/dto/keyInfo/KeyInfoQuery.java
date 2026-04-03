package com.lz.contract.model.dto.keyInfo;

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
import com.lz.contract.model.domain.KeyInfo;
/**
 * 密钥信息Query对象 tb_key_info
 *
 * @author YY
 * @date 2026-04-03
 */
@Data
public class KeyInfoQuery implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 密钥名称 */
    private String name;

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
     * @param keyInfoQuery 查询对象
     * @return KeyInfo
     */
    public static KeyInfo queryToObj(KeyInfoQuery keyInfoQuery) {
        if (keyInfoQuery == null) {
            return null;
        }
        KeyInfo keyInfo = new KeyInfo();
        BeanUtils.copyProperties(keyInfoQuery, keyInfo);
        return keyInfo;
    }
}
