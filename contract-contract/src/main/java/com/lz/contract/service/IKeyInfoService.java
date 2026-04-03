package com.lz.contract.service;

import java.util.List;
import com.lz.contract.model.domain.KeyInfo;
import com.lz.contract.model.vo.keyInfo.KeyInfoGenerateVo;
import com.lz.contract.model.vo.keyInfo.KeyInfoVo;
import com.lz.contract.model.dto.keyInfo.KeyInfoQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 密钥信息Service接口
 * 
 * @author YY
 * @date 2026-04-03
 */
public interface IKeyInfoService extends IService<KeyInfo>
{
    //region mybatis代码
    /**
     * 查询密钥信息
     * 
     * @param id 密钥信息主键
     * @return 密钥信息
     */
    public KeyInfo selectKeyInfoById(Long id);

    /**
     * 查询密钥信息列表
     * 
     * @param keyInfo 密钥信息
     * @return 密钥信息集合
     */
    public List<KeyInfo> selectKeyInfoList(KeyInfo keyInfo);

    /**
     * 新增密钥信息
     * 
     * @param keyInfo 密钥信息
     * @return 结果
     */
    public int insertKeyInfo(KeyInfo keyInfo);

    /**
     * 修改密钥信息
     * 
     * @param keyInfo 密钥信息
     * @return 结果
     */
    public int updateKeyInfo(KeyInfo keyInfo);

    /**
     * 批量删除密钥信息
     * 
     * @param ids 需要删除的密钥信息主键集合
     * @return 结果
     */
    public int deleteKeyInfoByIds(Long[] ids);

    /**
     * 删除密钥信息信息
     * 
     * @param id 密钥信息主键
     * @return 结果
     */
    public int deleteKeyInfoById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param keyInfoQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<KeyInfo> getQueryWrapper(KeyInfoQuery keyInfoQuery);

    /**
     * 转换vo
     *
     * @param keyInfoList KeyInfo集合
     * @return KeyInfoVO集合
     */
    List<KeyInfoVo> convertVoList(List<KeyInfo> keyInfoList);

    KeyInfoGenerateVo generateKeyInfo();

    /**
     * 根据私钥配对验证公钥
     *
     * @param privateKey 私钥
     * @param publicKey 公钥
     * @return 是否匹配
     */
    boolean matchKeyPair(String privateKey, String publicKey);
}
