package com.lz.contract.controller;

import java.util.List;
import java.util.stream.Collectors;

import com.lz.contract.model.dto.contractInfo.*;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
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
import com.lz.contract.model.domain.ContractInfo;
import com.lz.contract.model.vo.contractInfo.ContractInfoVo;
import com.lz.contract.service.IContractInfoService;
import com.lz.common.utils.poi.ExcelUtil;
import com.lz.common.core.page.TableDataInfo;

/**
 * 合同信息Controller
 *
 * @author YY
 * @date 2026-04-03
 */
@RestController
@RequestMapping("/contract/contractInfo")
public class ContractInfoController extends BaseController
{
    @Resource
    private IContractInfoService contractInfoService;

    /**
     * 查询合同信息列表
     */
    @PreAuthorize("@ss.hasPermi('contract:contractInfo:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContractInfoQuery contractInfoQuery)
    {
        ContractInfo contractInfo = ContractInfoQuery.queryToObj(contractInfoQuery);
        startPage();
        List<ContractInfo> list = contractInfoService.selectContractInfoList(contractInfo);
        List<ContractInfoVo> listVo= list.stream().map(ContractInfoVo::objToVo).collect(Collectors.toList());
        TableDataInfo table = getDataTable(list);
        table.setRows(listVo);
        return table;
    }

    /**
     * 导出合同信息列表
     */
    @PreAuthorize("@ss.hasPermi('contract:contractInfo:export')")
    @Log(title = "合同信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContractInfoQuery contractInfoQuery)
    {
        ContractInfo contractInfo = ContractInfoQuery.queryToObj(contractInfoQuery);
        List<ContractInfo> list = contractInfoService.selectContractInfoList(contractInfo);
        ExcelUtil<ContractInfo> util = new ExcelUtil<ContractInfo>(ContractInfo.class);
        util.exportExcel(response, list, "合同信息数据");
    }

    /**
     * 获取合同信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractInfo:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        ContractInfo contractInfo = contractInfoService.selectContractInfoById(id);
        return success(ContractInfoVo.objToVo(contractInfo));
    }

    /**
     * 新增合同信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractInfo:add')")
    @Log(title = "合同信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContractInfoInsert contractInfoInsert)
    {
        ContractInfo contractInfo = ContractInfoInsert.insertToObj(contractInfoInsert);
        return toAjax(contractInfoService.insertContractInfo(contractInfo));
    }

    /**
     * 修改合同信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractInfo:edit')")
    @Log(title = "合同信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContractInfoEdit contractInfoEdit)
    {
        ContractInfo contractInfo = ContractInfoEdit.editToObj(contractInfoEdit);
        return toAjax(contractInfoService.updateContractInfo(contractInfo));
    }

    /**
     * 审核合同信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractInfo:audit')")
    @Log(title = "合同信息", businessType = BusinessType.UPDATE)
    @PutMapping("/audit")
    public AjaxResult audit(@RequestBody ContractInfoAudit contractInfoAudit){
        ContractInfo contractInfo = ContractInfoAudit.auditToObj(contractInfoAudit);
        return toAjax(contractInfoService.auditContractInfo(contractInfo));
    }

    /**
     * 签署合同信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractInfo:edit')")
    @Log(title = "合同信息", businessType = BusinessType.UPDATE)
    @PutMapping("/sign")
    public AjaxResult sign(@Validated @RequestBody ContractInfoSign contractInfoSign){
        return toAjax(contractInfoService.signContractInfo(contractInfoSign));
    }

    /**
     * 删除合同信息
     */
    @PreAuthorize("@ss.hasPermi('contract:contractInfo:remove')")
    @Log(title = "合同信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(contractInfoService.deleteContractInfoByIds(ids));
    }
}
