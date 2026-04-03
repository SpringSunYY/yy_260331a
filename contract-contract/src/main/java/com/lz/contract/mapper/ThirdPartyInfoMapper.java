package com.lz.contract.mapper;

import java.util.List;
import com.lz.contract.model.domain.ThirdPartyInfo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * 第三方信息Mapper接口
 * 
 * @author YY
 * @date 2026-04-03
 */
public interface ThirdPartyInfoMapper extends BaseMapper<ThirdPartyInfo>
{
    /**
     * 查询第三方信息
     * 
     * @param id 第三方信息主键
     * @return 第三方信息
     */
    public ThirdPartyInfo selectThirdPartyInfoById(Long id);

    /**
     * 查询第三方信息列表
     * 
     * @param thirdPartyInfo 第三方信息
     * @return 第三方信息集合
     */
    public List<ThirdPartyInfo> selectThirdPartyInfoList(ThirdPartyInfo thirdPartyInfo);

    /**
     * 新增第三方信息
     * 
     * @param thirdPartyInfo 第三方信息
     * @return 结果
     */
    public int insertThirdPartyInfo(ThirdPartyInfo thirdPartyInfo);

    /**
     * 修改第三方信息
     * 
     * @param thirdPartyInfo 第三方信息
     * @return 结果
     */
    public int updateThirdPartyInfo(ThirdPartyInfo thirdPartyInfo);

    /**
     * 删除第三方信息
     * 
     * @param id 第三方信息主键
     * @return 结果
     */
    public int deleteThirdPartyInfoById(Long id);

    /**
     * 批量删除第三方信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteThirdPartyInfoByIds(Long[] ids);
}
