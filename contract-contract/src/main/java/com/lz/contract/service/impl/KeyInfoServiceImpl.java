package com.lz.contract.service.impl;

import java.util.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import com.lz.common.utils.StringUtils;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.common.utils.DateUtils;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lz.contract.mapper.KeyInfoMapper;
import com.lz.contract.model.domain.KeyInfo;
import com.lz.contract.service.IKeyInfoService;
import com.lz.contract.model.dto.keyInfo.KeyInfoQuery;
import com.lz.contract.model.vo.keyInfo.KeyInfoVo;

/**
 * 密钥信息Service业务层处理
 *
 * @author YY
 * @date 2026-04-03
 */
@Service
public class KeyInfoServiceImpl extends ServiceImpl<KeyInfoMapper, KeyInfo> implements IKeyInfoService
{

    @Resource
    private KeyInfoMapper keyInfoMapper;

    //region mybatis代码
    /**
     * 查询密钥信息
     *
     * @param id 密钥信息主键
     * @return 密钥信息
     */
    @Override
    public KeyInfo selectKeyInfoById(Long id)
    {
        return keyInfoMapper.selectKeyInfoById(id);
    }

    /**
     * 查询密钥信息列表
     *
     * @param keyInfo 密钥信息
     * @return 密钥信息
     */
    @Override
    public List<KeyInfo> selectKeyInfoList(KeyInfo keyInfo)
    {
        return keyInfoMapper.selectKeyInfoList(keyInfo);
    }

    /**
     * 新增密钥信息
     *
     * @param keyInfo 密钥信息
     * @return 结果
     */
    @Override
    public int insertKeyInfo(KeyInfo keyInfo)
    {
        keyInfo.setCreateTime(DateUtils.getNowDate());
        return keyInfoMapper.insertKeyInfo(keyInfo);
    }

    /**
     * 修改密钥信息
     *
     * @param keyInfo 密钥信息
     * @return 结果
     */
    @Override
    public int updateKeyInfo(KeyInfo keyInfo)
    {
        keyInfo.setUpdateTime(DateUtils.getNowDate());
        return keyInfoMapper.updateKeyInfo(keyInfo);
    }

    /**
     * 批量删除密钥信息
     *
     * @param ids 需要删除的密钥信息主键
     * @return 结果
     */
    @Override
    public int deleteKeyInfoByIds(Long[] ids)
    {
        return keyInfoMapper.deleteKeyInfoByIds(ids);
    }

    /**
     * 删除密钥信息信息
     *
     * @param id 密钥信息主键
     * @return 结果
     */
    @Override
    public int deleteKeyInfoById(Long id)
    {
        return keyInfoMapper.deleteKeyInfoById(id);
    }
    //endregion
    @Override
    public QueryWrapper<KeyInfo> getQueryWrapper(KeyInfoQuery keyInfoQuery){
        QueryWrapper<KeyInfo> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = keyInfoQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        String name = keyInfoQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name) ,"name",name);

        Date createTime = keyInfoQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime"))&&StringUtils.isNotNull(params.get("endCreateTime")),"create_time",params.get("beginCreateTime"),params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<KeyInfoVo> convertVoList(List<KeyInfo> keyInfoList) {
        if (StringUtils.isEmpty(keyInfoList)) {
            return Collections.emptyList();
        }
        return keyInfoList.stream().map(KeyInfoVo::objToVo).collect(Collectors.toList());
    }
}
