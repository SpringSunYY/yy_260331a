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
import com.lz.contract.model.domain.ContractTemplateInfo;
import com.lz.contract.model.vo.contractTemplateInfo.ContractTemplateInfoVo;
import com.lz.contract.model.dto.contractTemplateInfo.ContractTemplateInfoQuery;
import com.lz.contract.model.dto.contractTemplateInfo.ContractTemplateInfoInsert;
import com.lz.contract.model.dto.contractTemplateInfo.ContractTemplateInfoEdit;
import com.lz.contract.service.IContractTemplateInfoService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 合同模板信息Controller
 *
 * @author YY
 * @date 2026-04-03
 */
@RestController
@RequestMapping("/contract/contractTemplateInfo")
public class ContractTemplateInfoController extends BaseController
{
    @Resource
    private IContractTemplateInfoService contractTemplateInfoService;

    /**
     * 查询合同模板信息列表
     */
    @PreAuthorize("@ss.hasPermi('contract:contractTemplateInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContractTemplateInfoQuery contractTemplateInfoQuery)
    {
        ContractTemplateInfo contractTemplateInfo = ContractTemplateInfoQuery.queryToObj(contractTemplateInfoQuery);
        startPage();
        List<ContractTemplateInfo> list = contractTemplateInfoService.selectContractTemplateInfoList(contractTemplateInfo);
        List<ContractTemplateInfoVo> listVo= list.stream().map(ContractTemplateInfoVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出合同模板信息列表
     */
    @PreAuthorize("@ss.hasPermi('contract:contractTemplateInfo:export')")
    @Log(title = "合同模板信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContractTemplateInfoQuery contractTemplateInfoQuery)
    {
        ContractTemplateInfo contractTemplateInfo = ContractTemplateInfoQuery.queryToObj(contractTemplateInfoQuery);
        List<ContractTemplateInfo> list = contractTemplateInfoService.selectContractTemplateInfoList(contractTemplateInfo);
        ExcelUtil<ContractTemplateInfo> util = new ExcelUtil<ContractTemplateInfo>(ContractTemplateInfo.class);
        util.exportExcel(response, list, "合同模板信息数据");
    }

    /**
     * 获取合同模板信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractTemplateInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ContractTemplateInfo contractTemplateInfo = contractTemplateInfoService.selectContractTemplateInfoById(id);
        return success(ContractTemplateInfoVo.objToVo(contractTemplateInfo));
    }

    /**
     * 新增合同模板信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractTemplateInfo:add')")
    @Log(title = "合同模板信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContractTemplateInfoInsert contractTemplateInfoInsert)
    {
        ContractTemplateInfo contractTemplateInfo = ContractTemplateInfoInsert.insertToObj(contractTemplateInfoInsert);
        return toAjax(contractTemplateInfoService.insertContractTemplateInfo(contractTemplateInfo));
    }

    /**
     * 修改合同模板信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractTemplateInfo:edit')")
    @Log(title = "合同模板信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContractTemplateInfoEdit contractTemplateInfoEdit)
    {
        ContractTemplateInfo contractTemplateInfo = ContractTemplateInfoEdit.editToObj(contractTemplateInfoEdit);
        return toAjax(contractTemplateInfoService.updateContractTemplateInfo(contractTemplateInfo));
    }

    /**
     * 删除合同模板信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractTemplateInfo:remove')")
    @Log(title = "合同模板信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(contractTemplateInfoService.deleteContractTemplateInfoByIds(ids));
    }
}
