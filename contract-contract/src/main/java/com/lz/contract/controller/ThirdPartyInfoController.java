package com.lz.contract.controller;

import java.util.List;
import java.util.stream.Collectors;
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
import com.lz.contract.model.domain.ThirdPartyInfo;
import com.lz.contract.model.vo.thirdPartyInfo.ThirdPartyInfoVo;
import com.lz.contract.model.dto.thirdPartyInfo.ThirdPartyInfoQuery;
import com.lz.contract.model.dto.thirdPartyInfo.ThirdPartyInfoInsert;
import com.lz.contract.model.dto.thirdPartyInfo.ThirdPartyInfoEdit;
import com.lz.contract.service.IThirdPartyInfoService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 第三方信息Controller
 *
 * @author YY
 * @date 2026-04-03
 */
@RestController
@RequestMapping("/contract/thirdPartyInfo")
public class ThirdPartyInfoController extends BaseController
{
    @Resource
    private IThirdPartyInfoService thirdPartyInfoService;

    /**
     * 查询第三方信息列表
     */
    @PreAuthorize("@ss.hasPermi('contract:thirdPartyInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(ThirdPartyInfoQuery thirdPartyInfoQuery)
    {
        ThirdPartyInfo thirdPartyInfo = ThirdPartyInfoQuery.queryToObj(thirdPartyInfoQuery);
        startPage();
        List<ThirdPartyInfo> list = thirdPartyInfoService.selectThirdPartyInfoList(thirdPartyInfo);
        List<ThirdPartyInfoVo> listVo= list.stream().map(ThirdPartyInfoVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出第三方信息列表
     */
    @PreAuthorize("@ss.hasPermi('contract:thirdPartyInfo:export')")
    @Log(title = "第三方信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ThirdPartyInfoQuery thirdPartyInfoQuery)
    {
        ThirdPartyInfo thirdPartyInfo = ThirdPartyInfoQuery.queryToObj(thirdPartyInfoQuery);
        List<ThirdPartyInfo> list = thirdPartyInfoService.selectThirdPartyInfoList(thirdPartyInfo);
        ExcelUtil<ThirdPartyInfo> util = new ExcelUtil<ThirdPartyInfo>(ThirdPartyInfo.class);
        util.exportExcel(response, list, "第三方信息数据");
    }

    /**
     * 获取第三方信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('contract:thirdPartyInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ThirdPartyInfo thirdPartyInfo = thirdPartyInfoService.selectThirdPartyInfoById(id);
        return success(ThirdPartyInfoVo.objToVo(thirdPartyInfo));
    }

    /**
     * 新增第三方信息
     */
    @PreAuthorize("@ss.hasPermi('contract:thirdPartyInfo:add')")
    @Log(title = "第三方信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ThirdPartyInfoInsert thirdPartyInfoInsert)
    {
        ThirdPartyInfo thirdPartyInfo = ThirdPartyInfoInsert.insertToObj(thirdPartyInfoInsert);
        return toAjax(thirdPartyInfoService.insertThirdPartyInfo(thirdPartyInfo));
    }

    /**
     * 修改第三方信息
     */
    @PreAuthorize("@ss.hasPermi('contract:thirdPartyInfo:edit')")
    @Log(title = "第三方信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ThirdPartyInfoEdit thirdPartyInfoEdit)
    {
        ThirdPartyInfo thirdPartyInfo = ThirdPartyInfoEdit.editToObj(thirdPartyInfoEdit);
        return toAjax(thirdPartyInfoService.updateThirdPartyInfo(thirdPartyInfo));
    }

    /**
     * 删除第三方信息
     */
    @PreAuthorize("@ss.hasPermi('contract:thirdPartyInfo:remove')")
    @Log(title = "第三方信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(thirdPartyInfoService.deleteThirdPartyInfoByIds(ids));
    }
}
