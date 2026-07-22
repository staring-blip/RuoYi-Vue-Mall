package com.ruoyi.web.controller.mall;



import java.util.List;

import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.prepost.PreAuthorize;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.*;

import com.ruoyi.common.annotation.Log;

import com.ruoyi.common.core.controller.BaseController;

import com.ruoyi.common.core.domain.AjaxResult;

import com.ruoyi.common.core.page.TableDataInfo;

import com.ruoyi.common.enums.BusinessType;

import com.ruoyi.common.utils.poi.ExcelUtil;

import com.ruoyi.mall.domain.MallMessage;

import com.ruoyi.mall.service.IMallMessageService;

import com.ruoyi.mall.service.support.MallMerchantScopeService;



@RestController

@RequestMapping("/mall/message")

public class MallMessageController extends BaseController

{

    @Autowired

    private IMallMessageService mallMessageService;



    @Autowired

    private MallMerchantScopeService merchantScopeService;



    @PreAuthorize("@ss.hasPermi('mall:message:list')")

    @GetMapping("/list")

    public TableDataInfo list(MallMessage mallMessage)

    {

        merchantScopeService.applyJoinQueryScope(mallMessage);

        startPage();

        return getDataTable(mallMessageService.selectMallMessageList(mallMessage));

    }



    @PreAuthorize("@ss.hasPermi('mall:message:export')")

    @Log(title = "Message", businessType = BusinessType.EXPORT)

    @PostMapping("/export")

    public void export(HttpServletResponse response, MallMessage mallMessage)

    {

        merchantScopeService.applyJoinQueryScope(mallMessage);

        List<MallMessage> list = mallMessageService.selectMallMessageList(mallMessage);

        new ExcelUtil<MallMessage>(MallMessage.class).exportExcel(response, list, "message");

    }



    @PreAuthorize("@ss.hasPermi('mall:message:query')")

    @GetMapping("/{messageId}")

    public AjaxResult getInfo(@PathVariable Long messageId)

    {

        MallMessage message = mallMessageService.selectMallMessageByMessageId(messageId);

        merchantScopeService.assertMessage(message);

        return success(message);

    }



    @PreAuthorize("@ss.hasPermi('mall:message:add')")

    @Log(title = "Message", businessType = BusinessType.INSERT)

    @PostMapping

    public AjaxResult add(@Validated @RequestBody MallMessage mallMessage)

    {

        if (mallMessage.getProductId() != null)

        {

            merchantScopeService.assertProductId(mallMessage.getProductId());

        }

        mallMessage.setCreateBy(getUsername());

        return toAjax(mallMessageService.insertMallMessage(mallMessage));

    }



    @PreAuthorize("@ss.hasPermi('mall:message:edit')")

    @Log(title = "Message", businessType = BusinessType.UPDATE)

    @PutMapping

    public AjaxResult edit(@Validated @RequestBody MallMessage mallMessage)

    {

        MallMessage existing = mallMessageService.selectMallMessageByMessageId(mallMessage.getMessageId());

        merchantScopeService.assertMessage(existing);

        if (mallMessage.getProductId() != null)

        {

            merchantScopeService.assertProductId(mallMessage.getProductId());

        }

        mallMessage.setUpdateBy(getUsername());

        return toAjax(mallMessageService.updateMallMessage(mallMessage));

    }



    @PreAuthorize("@ss.hasPermi('mall:message:remove')")

    @Log(title = "Message", businessType = BusinessType.DELETE)

    @DeleteMapping("/{messageIds}")

    public AjaxResult remove(@PathVariable Long[] messageIds)

    {

        merchantScopeService.assertMessageIds(messageIds);

        return toAjax(mallMessageService.deleteMallMessageByMessageIds(messageIds));

    }

}

