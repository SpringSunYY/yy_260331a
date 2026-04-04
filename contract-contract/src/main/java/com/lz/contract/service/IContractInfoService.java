package com.lz.contract.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.lz.contract.model.domain.ContractInfo;
import com.lz.contract.model.dto.contractInfo.ContractInfoQuery;
import com.lz.contract.model.dto.contractInfo.ContractInfoSign;
import com.lz.contract.model.vo.contractInfo.ContractInfoVo;

import java.util.List;

/**
 * 合同信息Service接口
 *
 * @author YY
 * @date 2026-04-03
 */
public interface IContractInfoService extends IService<ContractInfo> {
    //region mybatis代码

    /**
     * 查询合同信息
     *
     * @param id 合同信息主键
     * @return 合同信息
     */
    public ContractInfo selectContractInfoById(Long id);

    /**
     * 查询合同信息列表
     *
     * @param contractInfo 合同信息
     * @return 合同信息集合
     */
    public List<ContractInfo> selectContractInfoList(ContractInfo contractInfo);

    /**
     * 新增合同信息
     *
     * @param contractInfo 合同信息
     * @return 结果
     */
    public int insertContractInfo(ContractInfo contractInfo);

    /**
     * 修改合同信息
     *
     * @param contractInfo 合同信息
     * @return 结果
     */
    public int updateContractInfo(ContractInfo contractInfo);

    /**
     * 审核合同信息
     *
     * @param contractInfo 审核信息
     * @return 结果
     */
    int auditContractInfo(ContractInfo contractInfo);

    /**
     * 签署合同信息
     *
     * @param contractInfo 签署信息
     * @return 结果
     */
    int signContractInfo(ContractInfoSign contractInfo);

    /**
     * 批量删除合同信息
     *
     * @param ids 需要删除的合同信息主键集合
     * @return 结果
     */
    public int deleteContractInfoByIds(Long[] ids);

    /**
     * 删除合同信息信息
     *
     * @param id 合同信息主键
     * @return 结果
     */
    public int deleteContractInfoById(Long id);
    //endregion

    /**
     * 获取查询条件
     *
     * @param contractInfoQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<ContractInfo> getQueryWrapper(ContractInfoQuery contractInfoQuery);

    /**
     * 转换vo
     *
     * @param contractInfoList ContractInfo集合
     * @return ContractInfoVO集合
     */
    List<ContractInfoVo> convertVoList(List<ContractInfo> contractInfoList);
}
