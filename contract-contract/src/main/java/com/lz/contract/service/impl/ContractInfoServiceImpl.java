package com.lz.contract.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.annotation.DataScope;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.contract.enums.ContractAuditStatusEnum;
import com.lz.contract.enums.ContractStatusEnum;
import com.lz.contract.mapper.ContractInfoMapper;
import com.lz.contract.model.domain.ContractInfo;
import com.lz.contract.model.domain.KeyInfo;
import com.lz.contract.model.dto.contractInfo.ContractInfoQuery;
import com.lz.contract.model.dto.contractInfo.ContractInfoSign;
import com.lz.contract.model.vo.contractInfo.ContractInfoVo;
import com.lz.contract.service.IContractInfoService;
import com.lz.contract.service.IKeyInfoService;
import com.lz.system.service.ISysUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 合同信息Service业务层处理
 *
 * @author YY
 * @date 2026-04-03
 */
@Service
public class ContractInfoServiceImpl extends ServiceImpl<ContractInfoMapper, ContractInfo> implements IContractInfoService {

    @Resource
    private ContractInfoMapper contractInfoMapper;

    @Resource
    private IKeyInfoService keyInfoService;
    @Resource
    private ISysUserService sysUserService;


    //region mybatis代码

    /**
     * 查询合同信息
     *
     * @param id 合同信息主键
     * @return 合同信息
     */
    @Override
    public ContractInfo selectContractInfoById(Long id) {
        return contractInfoMapper.selectContractInfoById(id);
    }

    /**
     * 查询合同信息列表
     *
     * @param contractInfo 合同信息
     * @return 合同信息
     */
    @Override
    @DataScope(deptAlias = "tb_contract_info", userAlias = "tb_contract_info")
    public List<ContractInfo> selectContractInfoList(ContractInfo contractInfo) {
        List<ContractInfo> contractInfos = contractInfoMapper.selectContractInfoList(contractInfo);
        for (ContractInfo info : contractInfos) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
            KeyInfo keyInfo = keyInfoService.selectKeyInfoById(info.getKeyId());
            if (StringUtils.isNotNull(keyInfo)) {
                info.setKeyName(keyInfo.getName());
            }
        }
        return contractInfos;
    }

    /**
     * 新增合同信息
     *
     * @param contractInfo 合同信息
     * @return 结果
     */
    @Override
    public int insertContractInfo(ContractInfo contractInfo) {
        contractInfo.setUserId(SecurityUtils.getUserId());
        //查询密钥信息
        KeyInfo keyInfo = keyInfoService.selectKeyInfoById(contractInfo.getKeyId());
        if (StringUtils.isNull(keyInfo)) {
            throw new RuntimeException("密钥信息不存在");
        }
        if (!keyInfo.getUserId().equals(contractInfo.getUserId())) {
            throw new RuntimeException("密钥信息不属于当前用户");
        }
        contractInfo.setAuditStatus(ContractAuditStatusEnum.CONTRACT_AUDIT_STATUS_1.getValue());
        contractInfo.setStatus(ContractStatusEnum.CONTRACT_STATUS_1.getValue());
        contractInfo.setCreateTime(DateUtils.getNowDate());
        return contractInfoMapper.insertContractInfo(contractInfo);
    }

    /**
     * 修改合同信息
     *
     * @param contractInfo 合同信息
     * @return 结果
     */
    @Override
    public int updateContractInfo(ContractInfo contractInfo) {
        ContractInfo contractInfoDb = contractInfoMapper.selectContractInfoById(contractInfo.getId());
        if (StringUtils.isNull(contractInfoDb)) {
            throw new RuntimeException("合同信息不存在");
        }
        //查询密钥信息
        KeyInfo keyInfo = keyInfoService.selectKeyInfoById(contractInfo.getKeyId());
        if (StringUtils.isNull(keyInfo)) {
            throw new RuntimeException("密钥信息不存在");
        }
        if (!keyInfo.getUserId().equals(contractInfoDb.getUserId())) {
            throw new RuntimeException("密钥信息不属于当前用户");
        }
        //合同审核通过不可修改
        if (contractInfoDb.getAuditStatus().equals(ContractAuditStatusEnum.CONTRACT_AUDIT_STATUS_2.getValue())) {
            throw new RuntimeException("合同信息已经通过，不可修改");
        }
        contractInfo.setUpdateBy(SecurityUtils.getUsername());
        contractInfo.setUpdateTime(DateUtils.getNowDate());
        return contractInfoMapper.updateContractInfo(contractInfo);
    }

    @Override
    public int auditContractInfo(ContractInfo contractInfo) {
        ContractInfo contractInfoDb = contractInfoMapper.selectContractInfoById(contractInfo.getId());
        if (StringUtils.isNull(contractInfoDb)) {
            throw new RuntimeException("合同信息不存在");
        }
        //如果已经通过
        if (contractInfoDb.getAuditStatus().equals(ContractAuditStatusEnum.CONTRACT_AUDIT_STATUS_2.getValue())) {
            throw new RuntimeException("合同信息已经通过，不可再审核");
        }
        //如果传过来通过
        if (contractInfo.getAuditStatus().equals(ContractAuditStatusEnum.CONTRACT_AUDIT_STATUS_2.getValue())) {
            contractInfo.setStatus(ContractStatusEnum.CONTRACT_STATUS_2.getValue());
        }
        contractInfo.setAuditUser(SecurityUtils.getUsername());
        contractInfo.setAuditTime(DateUtils.getNowDate());
        return contractInfoMapper.updateContractInfo(contractInfo);
    }

    @Override
    public int signContractInfo(ContractInfoSign signInfo) {
        ContractInfo contractInfoDb = contractInfoMapper.selectContractInfoById(signInfo.getId());
        if (StringUtils.isNull(contractInfoDb)) {
            throw new RuntimeException("合同信息不存在");
        }
        //如果合同没有审核通过
        if (!contractInfoDb.getAuditStatus().equals(ContractAuditStatusEnum.CONTRACT_AUDIT_STATUS_2.getValue())) {
            throw new RuntimeException("合同信息没有审核通过，不可签署");
        }
        //如果合同状态不是待签署
        if (!contractInfoDb.getStatus().equals(ContractStatusEnum.CONTRACT_STATUS_2.getValue())) {
            throw new RuntimeException("合同信息状态不是待签署，不可签署");
        }
        //校验密钥信息
        KeyInfo keyInfo = keyInfoService.selectKeyInfoById(contractInfoDb.getKeyId());
        if (StringUtils.isNull(keyInfo)) {
            throw new RuntimeException("密钥信息不存在");
        }
        //校验密钥信息
        if (!keyInfo.getUserId().equals(contractInfoDb.getUserId())
                || !keyInfo.getUserId().equals(SecurityUtils.getUserId())) {
            throw new RuntimeException("密钥信息不属于当前用户");
        }
        if (!keyInfoService.matchKeyPair(signInfo.getPrivateKey(), keyInfo.getPublicKey())) {
            throw new RuntimeException("密钥信息不匹配");
        }
        contractInfoDb.setSignTime(DateUtils.getNowDate());
        contractInfoDb.setStatus(ContractStatusEnum.CONTRACT_STATUS_3.getValue());
        return contractInfoMapper.updateContractInfo(contractInfoDb);
    }

    /**
     * 批量删除合同信息
     *
     * @param ids 需要删除的合同信息主键
     * @return 结果
     */
    @Override
    public int deleteContractInfoByIds(Long[] ids) {
        return contractInfoMapper.deleteContractInfoByIds(ids);
    }

    /**
     * 删除合同信息信息
     *
     * @param id 合同信息主键
     * @return 结果
     */
    @Override
    public int deleteContractInfoById(Long id) {
        return contractInfoMapper.deleteContractInfoById(id);
    }

    //endregion
    @Override
    public QueryWrapper<ContractInfo> getQueryWrapper(ContractInfoQuery contractInfoQuery) {
        QueryWrapper<ContractInfo> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = contractInfoQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        String name = contractInfoQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        String type = contractInfoQuery.getType();
        queryWrapper.eq(StringUtils.isNotEmpty(type), "type", type);

        String partyA = contractInfoQuery.getPartyA();
        queryWrapper.like(StringUtils.isNotEmpty(partyA), "party_a", partyA);

        String partyB = contractInfoQuery.getPartyB();
        queryWrapper.like(StringUtils.isNotEmpty(partyB), "party_b", partyB);

        String status = contractInfoQuery.getStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(status), "status", status);

        String auditStatus = contractInfoQuery.getAuditStatus();
        queryWrapper.eq(StringUtils.isNotEmpty(auditStatus), "audit_status", auditStatus);

        String auditUser = contractInfoQuery.getAuditUser();
        queryWrapper.like(StringUtils.isNotEmpty(auditUser), "audit_user", auditUser);

        Date auditTime = contractInfoQuery.getAuditTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginAuditTime")) && StringUtils.isNotNull(params.get("endAuditTime")), "audit_time", params.get("beginAuditTime"), params.get("endAuditTime"));

        Date createTime = contractInfoQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<ContractInfoVo> convertVoList(List<ContractInfo> contractInfoList) {
        if (StringUtils.isEmpty(contractInfoList)) {
            return Collections.emptyList();
        }
        return contractInfoList.stream().map(ContractInfoVo::objToVo).collect(Collectors.toList());
    }
}
