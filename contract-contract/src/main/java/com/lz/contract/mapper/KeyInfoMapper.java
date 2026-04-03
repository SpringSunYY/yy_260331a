package com.lz.contract.mapper;

import java.util.List;
import com.lz.contract.model.domain.KeyInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 密钥信息Mapper接口
 * 
 * @author YY
 * @date 2026-04-03
 */
public interface KeyInfoMapper extends BaseMapper<KeyInfo>
{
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
     * 删除密钥信息
     * 
     * @param id 密钥信息主键
     * @return 结果
     */
    public int deleteKeyInfoById(Long id);

    /**
     * 批量删除密钥信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteKeyInfoByIds(Long[] ids);
}
