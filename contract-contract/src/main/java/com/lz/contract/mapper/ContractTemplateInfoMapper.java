package com.lz.contract.mapper;

import java.util.List;
import com.lz.contract.model.domain.ContractTemplateInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 合同模板信息Mapper接口
 * 
 * @author YY
 * @date 2026-04-03
 */
public interface ContractTemplateInfoMapper extends BaseMapper<ContractTemplateInfo>
{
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
     * 删除合同模板信息
     * 
     * @param id 合同模板信息主键
     * @return 结果
     */
    public int deleteContractTemplateInfoById(Long id);

    /**
     * 批量删除合同模板信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteContractTemplateInfoByIds(Long[] ids);
}
