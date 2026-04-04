package com.lz.contract.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.common.utils.ThrowUtils;
import com.lz.contract.enums.ContractStatusEnum;
import com.lz.contract.enums.ThirdPartyStatusEnum;
import com.lz.contract.mapper.ThirdPartyInfoMapper;
import com.lz.contract.model.domain.ContractInfo;
import com.lz.contract.model.domain.KeyInfo;
import com.lz.contract.model.domain.ThirdPartyInfo;
import com.lz.contract.model.dto.thirdPartyInfo.ThirdPartyInfoEdit;
import com.lz.contract.model.dto.thirdPartyInfo.ThirdPartyInfoQuery;
import com.lz.contract.model.vo.thirdPartyInfo.ThirdPartyInfoVo;
import com.lz.contract.service.IContractInfoService;
import com.lz.contract.service.IKeyInfoService;
import com.lz.contract.service.IThirdPartyInfoService;
import com.lz.system.service.ISysUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 第三方信息Service业务层处理
 *
 * @author YY
 * @date 2026-04-03
 */
@Service
public class ThirdPartyInfoServiceImpl extends ServiceImpl<ThirdPartyInfoMapper, ThirdPartyInfo> implements IThirdPartyInfoService {

    @Resource
    private ThirdPartyInfoMapper thirdPartyInfoMapper;

    @Resource
    private IKeyInfoService keyInfoService;
    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IContractInfoService contractInfoService;
    //region mybatis代码

    /**
     * 查询第三方信息
     *
     * @param id 第三方信息主键
     * @return 第三方信息
     */
    @Override
    public ThirdPartyInfo selectThirdPartyInfoById(Long id) {
        return thirdPartyInfoMapper.selectThirdPartyInfoById(id);
    }

    /**
     * 查询第三方信息列表
     *
     * @param thirdPartyInfo 第三方信息
     * @return 第三方信息
     */
    @Override
    public List<ThirdPartyInfo> selectThirdPartyInfoList(ThirdPartyInfo thirdPartyInfo) {
        if (!SecurityUtils.hasPermi("contract:thirdPartyInfo:all")) {
            thirdPartyInfo.setUserId(SecurityUtils.getUserId());
            thirdPartyInfo.setCreateBy(SecurityUtils.getUsername());
        }
        List<ThirdPartyInfo> thirdPartyInfos = thirdPartyInfoMapper.selectThirdPartyInfoList(thirdPartyInfo);
        for (ThirdPartyInfo info : thirdPartyInfos) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
            KeyInfo keyInfo = keyInfoService.selectKeyInfoById(info.getKeyId());
            if (StringUtils.isNotNull(keyInfo)) {
                info.setKeyName(keyInfo.getName());
            }
        }
        return thirdPartyInfos;
    }

    /**
     * 新增第三方信息
     *
     * @param thirdPartyInfo 第三方信息
     * @return 结果
     */
    @Override
    public int insertThirdPartyInfo(ThirdPartyInfo thirdPartyInfo) {
        //首先查看合同是否存在
        ContractInfo contractInfo = contractInfoService.selectContractInfoById(thirdPartyInfo.getContractId());
        if (StringUtils.isNull(contractInfo)) {
            throw new RuntimeException("合同不存在");
        }
        if (!contractInfo.getStatus().equals(ContractStatusEnum.CONTRACT_STATUS_3.getValue())) {
            throw new RuntimeException("合同状态尚未签署");
        }
        //查看用户是否存在
        SysUser sysUser = sysUserService.selectUserById(thirdPartyInfo.getUserId());
        if (StringUtils.isNull(sysUser)) {
            throw new RuntimeException("用户不存在");
        }
        //如果该用户存在第三方信息
        LambdaQueryWrapper<ThirdPartyInfo> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ThirdPartyInfo::getUserId, sysUser.getUserId());
        queryWrapper.eq(ThirdPartyInfo::getContractId, contractInfo.getId());
        List<ThirdPartyInfo> list = this.list(queryWrapper);
        if (StringUtils.isNotEmpty(list)) {
            throw new RuntimeException("该用户已存在第三方信息");
        }
        thirdPartyInfo.setName(contractInfo.getName());
        thirdPartyInfo.setType(contractInfo.getType());
        thirdPartyInfo.setFileUrl(contractInfo.getFileUrl());
        thirdPartyInfo.setContractStatus(contractInfo.getStatus());
        thirdPartyInfo.setKeyId(contractInfo.getKeyId());
        thirdPartyInfo.setStatus(ThirdPartyStatusEnum.THIRD_PARTY_STATUS_1.getValue());
        thirdPartyInfo.setCreateBy(SecurityUtils.getUsername());
        thirdPartyInfo.setCreateTime(DateUtils.getNowDate());
        return thirdPartyInfoMapper.insertThirdPartyInfo(thirdPartyInfo);
    }

    /**
     * 修改第三方信息
     *
     * @return 结果
     */
    @Override
    public int updateThirdPartyInfo(ThirdPartyInfoEdit thirdPartyInfoEdit) {
        ThrowUtils.throwIf(StringUtils.isEmpty(thirdPartyInfoEdit.getPublicKey()), "公钥不能为空");
        //先查询到第三方信息
        ThirdPartyInfo thirdPartyInfo = thirdPartyInfoMapper.selectThirdPartyInfoById(thirdPartyInfoEdit.getId());
        ThrowUtils.throwIf(StringUtils.isNull(thirdPartyInfo), "第三方信息不存在");
        //如果已经校验
        if (thirdPartyInfo.getStatus().equals(ThirdPartyStatusEnum.THIRD_PARTY_STATUS_2.getValue())) {
            throw new RuntimeException("该第三方信息已校验");
        }
        //先判断是否是第三方
        ThrowUtils.throwIf(!thirdPartyInfo.getUserId().equals(SecurityUtils.getUserId()), "您没有权限修校验该第三方信息");
        //查到key
        KeyInfo keyInfo = keyInfoService.selectKeyInfoById(thirdPartyInfo.getKeyId());
        ThrowUtils.throwIf(StringUtils.isNull(keyInfo), "密钥不存在");
        ThrowUtils.throwIf(!keyInfo.getPublicKey().equals(thirdPartyInfoEdit.getPublicKey()), "公钥不一致");
        thirdPartyInfo.setCheckTime(DateUtils.getNowDate());
        thirdPartyInfo.setStatus(ThirdPartyStatusEnum.THIRD_PARTY_STATUS_2.getValue());
        thirdPartyInfo.setUpdateBy(SecurityUtils.getUsername());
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
    public int deleteThirdPartyInfoByIds(Long[] ids) {
        return thirdPartyInfoMapper.deleteThirdPartyInfoByIds(ids);
    }

    /**
     * 删除第三方信息信息
     *
     * @param id 第三方信息主键
     * @return 结果
     */
    @Override
    public int deleteThirdPartyInfoById(Long id) {
        return thirdPartyInfoMapper.deleteThirdPartyInfoById(id);
    }

    //endregion
    @Override
    public QueryWrapper<ThirdPartyInfo> getQueryWrapper(ThirdPartyInfoQuery thirdPartyInfoQuery) {
        QueryWrapper<ThirdPartyInfo> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = thirdPartyInfoQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        Long contractId = thirdPartyInfoQuery.getContractId();
        queryWrapper.eq(StringUtils.isNotNull(contractId), "contract_id", contractId);

        String name = thirdPartyInfoQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        String type = thirdPartyInfoQuery.getType();
        queryWrapper.eq(StringUtils.isNotEmpty(type), "type", type);

        String contractStatus = thirdPartyInfoQuery.getContractStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(contractStatus), "contract_status", contractStatus);

        String status = thirdPartyInfoQuery.getStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(status), "status", status);

        Date createTime = thirdPartyInfoQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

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
