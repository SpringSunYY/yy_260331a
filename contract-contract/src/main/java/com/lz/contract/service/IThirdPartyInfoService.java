package com.lz.contract.service;

import java.util.List;
import com.lz.contract.model.domain.ThirdPartyInfo;
import com.lz.contract.model.dto.thirdPartyInfo.ThirdPartyInfoEdit;
import com.lz.contract.model.vo.thirdPartyInfo.ThirdPartyInfoVo;
import com.lz.contract.model.dto.thirdPartyInfo.ThirdPartyInfoQuery;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
/**
 * 第三方信息Service接口
 * 
 * @author YY
 * @date 2026-04-03
 */
public interface IThirdPartyInfoService extends IService<ThirdPartyInfo>
{
    //region mybatis代码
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
    public int updateThirdPartyInfo(ThirdPartyInfoEdit thirdPartyInfo);

    /**
     * 批量删除第三方信息
     * 
     * @param ids 需要删除的第三方信息主键集合
     * @return 结果
     */
    public int deleteThirdPartyInfoByIds(Long[] ids);

    /**
     * 删除第三方信息信息
     * 
     * @param id 第三方信息主键
     * @return 结果
     */
    public int deleteThirdPartyInfoById(Long id);
    //endregion
    /**
     * 获取查询条件
     *
     * @param thirdPartyInfoQuery 查询条件对象
     * @return 查询条件
     */
    QueryWrapper<ThirdPartyInfo> getQueryWrapper(ThirdPartyInfoQuery thirdPartyInfoQuery);

    /**
     * 转换vo
     *
     * @param thirdPartyInfoList ThirdPartyInfo集合
     * @return ThirdPartyInfoVO集合
     */
    List<ThirdPartyInfoVo> convertVoList(List<ThirdPartyInfo> thirdPartyInfoList);
}
