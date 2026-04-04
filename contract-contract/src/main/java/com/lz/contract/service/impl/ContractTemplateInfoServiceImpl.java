package com.lz.contract.service.impl;

import java.util.*;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

import com.lz.common.annotation.DataScope;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.lz.common.utils.DateUtils;
import com.lz.system.service.ISysUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lz.contract.mapper.ContractTemplateInfoMapper;
import com.lz.contract.model.domain.ContractTemplateInfo;
import com.lz.contract.service.IContractTemplateInfoService;
import com.lz.contract.model.dto.contractTemplateInfo.ContractTemplateInfoQuery;
import com.lz.contract.model.vo.contractTemplateInfo.ContractTemplateInfoVo;

/**
 * 合同模板信息Service业务层处理
 *
 * @author YY
 * @date 2026-04-03
 */
@Service
public class ContractTemplateInfoServiceImpl extends ServiceImpl<ContractTemplateInfoMapper, ContractTemplateInfo> implements IContractTemplateInfoService
{

    @Resource
    private ContractTemplateInfoMapper contractTemplateInfoMapper;

    @Resource
    private ISysUserService sysUserService;

    //region mybatis代码
    /**
     * 查询合同模板信息
     *
     * @param id 合同模板信息主键
     * @return 合同模板信息
     */
    @Override
    public ContractTemplateInfo selectContractTemplateInfoById(Long id)
    {
        return contractTemplateInfoMapper.selectContractTemplateInfoById(id);
    }

    /**
     * 查询合同模板信息列表
     *
     * @param contractTemplateInfo 合同模板信息
     * @return 合同模板信息
     */
    @Override
    public List<ContractTemplateInfo> selectContractTemplateInfoList(ContractTemplateInfo contractTemplateInfo)
    {
        List<ContractTemplateInfo> contractTemplateInfos = contractTemplateInfoMapper.selectContractTemplateInfoList(contractTemplateInfo);
        for (ContractTemplateInfo info : contractTemplateInfos) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return contractTemplateInfos;
    }

    /**
     * 新增合同模板信息
     *
     * @param contractTemplateInfo 合同模板信息
     * @return 结果
     */
    @Override
    public int insertContractTemplateInfo(ContractTemplateInfo contractTemplateInfo)
    {
        contractTemplateInfo.setUserId(SecurityUtils.getUserId());
        contractTemplateInfo.setCreateTime(DateUtils.getNowDate());
        return contractTemplateInfoMapper.insertContractTemplateInfo(contractTemplateInfo);
    }

    /**
     * 修改合同模板信息
     *
     * @param contractTemplateInfo 合同模板信息
     * @return 结果
     */
    @Override
    public int updateContractTemplateInfo(ContractTemplateInfo contractTemplateInfo)
    {
        contractTemplateInfo.setUpdateBy(SecurityUtils.getUsername());
        contractTemplateInfo.setUpdateTime(DateUtils.getNowDate());
        return contractTemplateInfoMapper.updateContractTemplateInfo(contractTemplateInfo);
    }

    /**
     * 批量删除合同模板信息
     *
     * @param ids 需要删除的合同模板信息主键
     * @return 结果
     */
    @Override
    public int deleteContractTemplateInfoByIds(Long[] ids)
    {
        return contractTemplateInfoMapper.deleteContractTemplateInfoByIds(ids);
    }

    /**
     * 删除合同模板信息信息
     *
     * @param id 合同模板信息主键
     * @return 结果
     */
    @Override
    public int deleteContractTemplateInfoById(Long id)
    {
        return contractTemplateInfoMapper.deleteContractTemplateInfoById(id);
    }
    //endregion
    @Override
    public QueryWrapper<ContractTemplateInfo> getQueryWrapper(ContractTemplateInfoQuery contractTemplateInfoQuery){
        QueryWrapper<ContractTemplateInfo> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = contractTemplateInfoQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        String name = contractTemplateInfoQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name) ,"name",name);

        String type = contractTemplateInfoQuery.getType();
        queryWrapper.eq(StringUtils.isNotEmpty(type) ,"type",type);

        Date createTime = contractTemplateInfoQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime"))&&StringUtils.isNotNull(params.get("endCreateTime")),"create_time",params.get("beginCreateTime"),params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<ContractTemplateInfoVo> convertVoList(List<ContractTemplateInfo> contractTemplateInfoList) {
        if (StringUtils.isEmpty(contractTemplateInfoList)) {
            return Collections.emptyList();
        }
        return contractTemplateInfoList.stream().map(ContractTemplateInfoVo::objToVo).collect(Collectors.toList());
    }
}
