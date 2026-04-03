package com.lz.contract.service;

import java.util.List;
import com.lz.contract.model.domain.ContractTemplateInfo;
import com.lz.contract.model.vo.contractTemplateInfo.ContractTemplateInfoVo;
import com.lz.contract.model.dto.contractTemplateInfo.ContractTemplateInfoQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 合同模板信息Service接口
 * 
 * @author YY
 * @date 2026-04-03
 */
public interface IContractTemplateInfoService extends IService<ContractTemplateInfo>
{
    //region mybatis代码
    /**
     * 查询合同模板信息
     * 
     * @param id 合同模板信息主键
     * @return 合同模板信息
     */
    public ContractTemplateInfo selectContractTemplateInfoById(Long id);

    /**
     * 查询合同模板信息列表
     * 
     * @param contractTemplateInfo 合同模板信息
     * @return 合同模板信息集合
     */
    public List<ContractTemplateInfo> selectContractTemplateInfoList(ContractTemplateInfo contractTemplateInfo);

    /**
     * 新增合同模板信息
     * 
     * @param contractTemplateInfo 合同模板信息
     * @return 结果
     */
    public int insertContractTemplateInfo(ContractTemplateInfo contractTemplateInfo);

    /**
     * 修改合同模板信息
     * 
     * @param contractTemplateInfo 合同模板信息
     * @return 结果
     */
    public int updateContractTemplateInfo(ContractTemplateInfo contractTemplateInfo);

    /**
     * 批量删除合同模板信息
     * 
     * @param ids 需要删除的合同模板信息主键集合
     * @return 结果
     */
    public int deleteContractTemplateInfoByIds(Long[] ids);

    /**
     * 删除合同模板信息信息
     * 
     * @param id 合同模板信息主键
     * @return 结果
     */
    public int deleteContractTemplateInfoById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param contractTemplateInfoQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<ContractTemplateInfo> getQueryWrapper(ContractTemplateInfoQuery contractTemplateInfoQuery);

    /**
     * 转换vo
     *
     * @param contractTemplateInfoList ContractTemplateInfo集合
     * @return ContractTemplateInfoVO集合
     */
    List<ContractTemplateInfoVo> convertVoList(List<ContractTemplateInfo> contractTemplateInfoList);
}
