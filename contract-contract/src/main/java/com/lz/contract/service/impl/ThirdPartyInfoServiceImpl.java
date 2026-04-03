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
import com.lz.contract.mapper.ThirdPartyInfoMapper;
import com.lz.contract.model.domain.ThirdPartyInfo;
import com.lz.contract.service.IThirdPartyInfoService;
import com.lz.contract.model.dto.thirdPartyInfo.ThirdPartyInfoQuery;
import com.lz.contract.model.vo.thirdPartyInfo.ThirdPartyInfoVo;

/**
 * 第三方信息Service业务层处理
 *
 * @author YY
 * @date 2026-04-03
 */
@Service
public class ThirdPartyInfoServiceImpl extends ServiceImpl<ThirdPartyInfoMapper, ThirdPartyInfo> implements IThirdPartyInfoService
{

    @Resource
    private ThirdPartyInfoMapper thirdPartyInfoMapper;

    //region mybatis代码
    /**
     * 查询第三方信息
     *
     * @param id 第三方信息主键
     * @return 第三方信息
     */
    @Override
    public ThirdPartyInfo selectThirdPartyInfoById(Long id)
    {
        return thirdPartyInfoMapper.selectThirdPartyInfoById(id);
    }

    /**
     * 查询第三方信息列表
     *
     * @param thirdPartyInfo 第三方信息
     * @return 第三方信息
     */
    @Override
    public List<ThirdPartyInfo> selectThirdPartyInfoList(ThirdPartyInfo thirdPartyInfo)
    {
        return thirdPartyInfoMapper.selectThirdPartyInfoList(thirdPartyInfo);
    }

    /**
     * 新增第三方信息
     *
     * @param thirdPartyInfo 第三方信息
     * @return 结果
     */
    @Override
    public int insertThirdPartyInfo(ThirdPartyInfo thirdPartyInfo)
    {
        thirdPartyInfo.setCreateTime(DateUtils.getNowDate());
        return thirdPartyInfoMapper.insertThirdPartyInfo(thirdPartyInfo);
    }

    /**
     * 修改第三方信息
     *
     * @param thirdPartyInfo 第三方信息
     * @return 结果
     */
    @Override
    public int updateThirdPartyInfo(ThirdPartyInfo thirdPartyInfo)
    {
        thirdPartyInfo.setUpdateTime(DateUtils.getNowDate());
        return thirdPartyInfoMapper.updateThirdPartyInfo(thirdPartyInfo);
    }

    /**
     * 批量删除第三方信息
     *
     * @param ids 需要删除的第三方信息主键
     * @return 结果
     */
    @Override
    public int deleteThirdPartyInfoByIds(Long[] ids)
    {
        return thirdPartyInfoMapper.deleteThirdPartyInfoByIds(ids);
    }

    /**
     * 删除第三方信息信息
     *
     * @param id 第三方信息主键
     * @return 结果
     */
    @Override
    public int deleteThirdPartyInfoById(Long id)
    {
        return thirdPartyInfoMapper.deleteThirdPartyInfoById(id);
    }
    //endregion
    @Override
    public QueryWrapper<ThirdPartyInfo> getQueryWrapper(ThirdPartyInfoQuery thirdPartyInfoQuery){
        QueryWrapper<ThirdPartyInfo> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = thirdPartyInfoQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long contractId = thirdPartyInfoQuery.getContractId();
        queryWrapper.eq( StringUtils.isNotNull(contractId),"contract_id",contractId);

        String name = thirdPartyInfoQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name) ,"name",name);

        String type = thirdPartyInfoQuery.getType();
        queryWrapper.eq(StringUtils.isNotEmpty(type) ,"type",type);

        String contractStatus = thirdPartyInfoQuery.getContractStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(contractStatus) ,"contract_status",contractStatus);

        String status = thirdPartyInfoQuery.getStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(status) ,"status",status);

        Date createTime = thirdPartyInfoQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime"))&&StringUtils.isNotNull(params.get("endCreateTime")),"create_time",params.get("beginCreateTime"),params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<ThirdPartyInfoVo> convertVoList(List<ThirdPartyInfo> thirdPartyInfoList) {
        if (StringUtils.isEmpty(thirdPartyInfoList)) {
            return Collections.emptyList();
        }
        return thirdPartyInfoList.stream().map(ThirdPartyInfoVo::objToVo).collect(Collectors.toList());
    }
}
