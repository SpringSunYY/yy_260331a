package com.lz.contract.controller;

import java.util.List;
import java.util.stream.Collectors;

import com.lz.contract.model.vo.keyInfo.KeyInfoGenerateVo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lz.common.annotation.Log;
import com.lz.common.core.controller.BaseController;
import com.lz.common.core.domain.AjaxResult;
import com.lz.common.enums.BusinessType;
import com.lz.contract.model.domain.KeyInfo;
import com.lz.contract.model.vo.keyInfo.KeyInfoVo;
import com.lz.contract.model.dto.keyInfo.KeyInfoQuery;
import com.lz.contract.model.dto.keyInfo.KeyInfoInsert;
import com.lz.contract.model.dto.keyInfo.KeyInfoEdit;
import com.lz.contract.service.IKeyInfoService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 密钥信息Controller
 *
 * @author YY
 * @date 2026-04-03
 */
@RestController
@RequestMapping("/contract/keyInfo")
public class KeyInfoController extends BaseController
{
    @Resource
    private IKeyInfoService keyInfoService;

    /**
     * 查询密钥信息列表
     */
    @PreAuthorize("@ss.hasPermi('contract:keyInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(KeyInfoQuery keyInfoQuery)
    {
        KeyInfo keyInfo = KeyInfoQuery.queryToObj(keyInfoQuery);
        startPage();
        List<KeyInfo> list = keyInfoService.selectKeyInfoList(keyInfo);
        List<KeyInfoVo> listVo= list.stream().map(KeyInfoVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出密钥信息列表
     */
    @PreAuthorize("@ss.hasPermi('contract:keyInfo:export')")
    @Log(title = "密钥信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, KeyInfoQuery keyInfoQuery)
    {
        KeyInfo keyInfo = KeyInfoQuery.queryToObj(keyInfoQuery);
        List<KeyInfo> list = keyInfoService.selectKeyInfoList(keyInfo);
        ExcelUtil<KeyInfo> util = new ExcelUtil<KeyInfo>(KeyInfo.class);
        util.exportExcel(response, list, "密钥信息数据");
    }

    /**
     * 获取密钥信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('contract:keyInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        KeyInfo keyInfo = keyInfoService.selectKeyInfoById(id);
        return success(KeyInfoVo.objToVo(keyInfo));
    }

    /**
     * 新增密钥信息
     */
    @PreAuthorize("@ss.hasPermi('contract:keyInfo:add')")
    @Log(title = "密钥信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody KeyInfoInsert keyInfoInsert)
    {
        KeyInfo keyInfo = KeyInfoInsert.insertToObj(keyInfoInsert);
        return toAjax(keyInfoService.insertKeyInfo(keyInfo));
    }

    /**
     * 生成密钥信息
     */
    @PreAuthorize("@ss.hasPermi('contract:keyInfo:add')")
    @PutMapping("/generate")
    public AjaxResult generate(){
        KeyInfoGenerateVo keyInfoGenerateVo = keyInfoService.generateKeyInfo();
        return success(keyInfoGenerateVo);
    }

    /**
     * 修改密钥信息
     */
    @PreAuthorize("@ss.hasPermi('contract:keyInfo:edit')")
    @Log(title = "密钥信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody KeyInfoEdit keyInfoEdit)
    {
        KeyInfo keyInfo = KeyInfoEdit.editToObj(keyInfoEdit);
        return toAjax(keyInfoService.updateKeyInfo(keyInfo));
    }

    /**
     * 删除密钥信息
     */
    @PreAuthorize("@ss.hasPermi('contract:keyInfo:remove')")
    @Log(title = "密钥信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(keyInfoService.deleteKeyInfoByIds(ids));
    }
}
