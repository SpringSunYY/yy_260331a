package com.lz.contract.mapper;

import java.util.List;
import com.lz.contract.model.domain.ContractInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 合同信息Mapper接口
 * 
 * @author YY
 * @date 2026-04-03
 */
public interface ContractInfoMapper extends BaseMapper<ContractInfo>
{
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
     * 删除合同信息
     * 
     * @param id 合同信息主键
     * @return 结果
     */
    public int deleteContractInfoById(Long id);

    /**
     * 批量删除合同信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteContractInfoByIds(Long[] ids);
}
