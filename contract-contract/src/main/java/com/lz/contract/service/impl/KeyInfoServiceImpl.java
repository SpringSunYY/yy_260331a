package com.lz.contract.service.impl;

import cn.hutool.crypto.SecureUtil;
import cn.hutool.crypto.SmUtil;
import cn.hutool.crypto.asymmetric.KeyType;
import cn.hutool.crypto.asymmetric.SM2;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lz.common.annotation.DataScope;
import com.lz.common.core.domain.entity.SysUser;
import com.lz.common.exception.ServiceException;
import com.lz.common.utils.DateUtils;
import com.lz.common.utils.SecurityUtils;
import com.lz.common.utils.StringUtils;
import com.lz.contract.mapper.KeyInfoMapper;
import com.lz.contract.model.domain.KeyInfo;
import com.lz.contract.model.dto.keyInfo.KeyInfoQuery;
import com.lz.contract.model.vo.keyInfo.KeyInfoGenerateVo;
import com.lz.contract.model.vo.keyInfo.KeyInfoVo;
import com.lz.contract.service.IKeyInfoService;
import com.lz.system.service.ISysUserService;
import com.lz.system.service.impl.SysUserServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 密钥信息Service业务层处理
 *
 * @author YY
 * @date 2026-04-03
 */
@Service
public class KeyInfoServiceImpl extends ServiceImpl<KeyInfoMapper, KeyInfo> implements IKeyInfoService {

    @Resource
    private KeyInfoMapper keyInfoMapper;

    @Resource
    private ISysUserService sysUserService;

    //region mybatis代码

    /**
     * 查询密钥信息
     *
     * @param id 密钥信息主键
     * @return 密钥信息
     */
    @Override
    public KeyInfo selectKeyInfoById(Long id) {
        return keyInfoMapper.selectKeyInfoById(id);
    }

    /**
     * 查询密钥信息列表
     *
     * @param keyInfo 密钥信息
     * @return 密钥信息
     */
    @DataScope(deptAlias = "tb_key_info", userAlias = "tb_key_info")
    @Override
    public List<KeyInfo> selectKeyInfoList(KeyInfo keyInfo) {
        List<KeyInfo> keyInfos = keyInfoMapper.selectKeyInfoList(keyInfo);
        for (KeyInfo info : keyInfos) {
            SysUser sysUser = sysUserService.selectUserById(info.getUserId());
            if (StringUtils.isNotNull(sysUser)) {
                info.setUserName(sysUser.getUserName());
            }
        }
        return keyInfos;
    }

    /**
     * 新增密钥信息
     *
     * @param keyInfo 密钥信息
     * @return 结果
     */
    @Override
    public int insertKeyInfo(KeyInfo keyInfo) {
        keyInfo.setUserId(SecurityUtils.getUserId());
        keyInfo.setCreateTime(DateUtils.getNowDate());
        return keyInfoMapper.insertKeyInfo(keyInfo);
    }

    /**
     * 修改密钥信息
     *
     * @param keyInfo 密钥信息
     * @return 结果
     */
    @Override
    public int updateKeyInfo(KeyInfo keyInfo) {
        //先查询密钥信息
        KeyInfo keyInfoDb = keyInfoMapper.selectKeyInfoById(keyInfo.getId());
        //如果公钥更改了
        if (!keyInfoDb.getPublicKey().equals(keyInfo.getPublicKey())) {
            throw new ServiceException("公钥不可修改");
        }
        keyInfo.setUpdateBy(SecurityUtils.getUsername());
        keyInfo.setUpdateTime(DateUtils.getNowDate());
        return keyInfoMapper.updateKeyInfo(keyInfo);
    }

    /**
     * 批量删除密钥信息
     *
     * @param ids 需要删除的密钥信息主键
     * @return 结果
     */
    @Override
    public int deleteKeyInfoByIds(Long[] ids) {
        return keyInfoMapper.deleteKeyInfoByIds(ids);
    }

    /**
     * 删除密钥信息信息
     *
     * @param id 密钥信息主键
     * @return 结果
     */
    @Override
    public int deleteKeyInfoById(Long id) {
        return keyInfoMapper.deleteKeyInfoById(id);
    }

    //endregion
    @Override
    public QueryWrapper<KeyInfo> getQueryWrapper(KeyInfoQuery keyInfoQuery) {
        QueryWrapper<KeyInfo> queryWrapper = new QueryWrapper<>();
        //如果不使用params可以删除
        Map<String, Object> params = keyInfoQuery.getParams();
        if (StringUtils.isNull(params)) {
            params = new HashMap<>();
        }
        String name = keyInfoQuery.getName();
        queryWrapper.like(StringUtils.isNotEmpty(name), "name", name);

        Date createTime = keyInfoQuery.getCreateTime();
        queryWrapper.between(StringUtils.isNotNull(params.get("beginCreateTime")) && StringUtils.isNotNull(params.get("endCreateTime")), "create_time", params.get("beginCreateTime"), params.get("endCreateTime"));

        return queryWrapper;
    }

    @Override
    public List<KeyInfoVo> convertVoList(List<KeyInfo> keyInfoList) {
        if (StringUtils.isEmpty(keyInfoList)) {
            return Collections.emptyList();
        }
        return keyInfoList.stream().map(KeyInfoVo::objToVo).collect(Collectors.toList());
    }

    @Override
    public KeyInfoGenerateVo generateKeyInfo() {
        SM2 sm2 = SmUtil.sm2();
        String privateKeyBase64 = sm2.getPrivateKeyBase64();
        String publicKeyBase64 = sm2.getPublicKeyBase64();

        KeyInfoGenerateVo vo = new KeyInfoGenerateVo();
        vo.setPrivateKey(privateKeyBase64);
        vo.setPublicKey(publicKeyBase64);
        return vo;
    }

    @Override
    public boolean matchKeyPair(String privateKey, String publicKey) {
        try {
            SM2 sm2 = SmUtil.sm2(privateKey, publicKey);
            byte[] testData = "test".getBytes();
            byte[] encrypted = sm2.encrypt(testData, KeyType.PublicKey);
            byte[] decrypted = sm2.decrypt(encrypted, KeyType.PrivateKey);
            return Arrays.equals(testData, decrypted);
        } catch (Exception e) {
            return false;
        }
    }
}
