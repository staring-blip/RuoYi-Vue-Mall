package com.ruoyi.mall.service.support;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.HttpStatus;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.mall.MallMerchantUtils;
import com.ruoyi.common.utils.mall.MerchantScoped;
import com.ruoyi.mall.domain.MallAfterSale;
import com.ruoyi.mall.domain.MallInvoice;
import com.ruoyi.mall.domain.MallMessage;
import com.ruoyi.mall.domain.MallOrder;
import com.ruoyi.mall.domain.MallOrderItem;
import com.ruoyi.mall.domain.MallPayLog;
import com.ruoyi.mall.domain.MallProduct;
import com.ruoyi.mall.domain.MallProductAudit;
import com.ruoyi.mall.domain.MallSettlement;
import com.ruoyi.mall.domain.MallShop;
import com.ruoyi.mall.service.IMallAfterSaleService;
import com.ruoyi.mall.service.IMallInvoiceService;
import com.ruoyi.mall.service.IMallMessageService;
import com.ruoyi.mall.service.IMallOrderItemService;
import com.ruoyi.mall.service.IMallOrderService;
import com.ruoyi.mall.service.IMallPayLogService;
import com.ruoyi.mall.service.IMallProductAuditService;
import com.ruoyi.mall.service.IMallProductService;
import com.ruoyi.mall.service.IMallSettlementService;
import com.ruoyi.mall.service.IMallShopService;

/**
 * Mall merchant data scope helpers for controllers and services.
 */
@Service
public class MallMerchantScopeService
{
    @Autowired
    private IMallProductService mallProductService;

    @Autowired
    private IMallProductAuditService mallProductAuditService;

    @Autowired
    private IMallMessageService mallMessageService;

    @Autowired
    private IMallOrderService mallOrderService;

    @Autowired
    private IMallOrderItemService mallOrderItemService;

    @Autowired
    private IMallAfterSaleService mallAfterSaleService;

    @Autowired
    private IMallPayLogService mallPayLogService;

    @Autowired
    private IMallShopService mallShopService;

    @Autowired
    private IMallSettlementService mallSettlementService;

    @Autowired
    private IMallInvoiceService mallInvoiceService;

    public void applyOrderQueryScope(MerchantScoped query)
    {
        MallMerchantUtils.applyQueryMerchantId(query);
    }

    public void applyJoinQueryScope(BaseEntity query)
    {
        MallMerchantUtils.applyJoinQueryScope(query);
    }

    /** Join mall_order for list queries (order item, after sale, pay log, etc.). */
    public void applyOrderJoinQueryScope(BaseEntity query)
    {
        MallMerchantUtils.applyJoinQueryScope(query);
    }

    public void applyWriteScope(MerchantScoped entity)
    {
        MallMerchantUtils.applyWriteMerchantId(entity);
    }

    public void assertProductId(Long productId)
    {
        if (productId == null)
        {
            throw new ServiceException("\u5546\u54c1\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallProduct product = mallProductService.selectMallProductByProductId(productId);
        if (product == null)
        {
            throw new ServiceException("\u5546\u54c1\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(product.getMerchantId());
    }

    public void assertProductIds(Long[] productIds)
    {
        if (productIds == null)
        {
            return;
        }
        for (Long productId : productIds)
        {
            assertProductId(productId);
        }
    }

    public void assertProduct(MallProduct product)
    {
        if (product == null)
        {
            throw new ServiceException("\u5546\u54c1\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(product.getMerchantId());
    }

    public void applyProductQueryScope(MerchantScoped query)
    {
        applyOrderQueryScope(query);
    }

    public void applyShopQueryScope(MerchantScoped query)
    {
        applyOrderQueryScope(query);
    }

    public void assertShopId(Long shopId)
    {
        if (shopId == null)
        {
            throw new ServiceException("\u5e97\u94fa\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallShop shop = mallShopService.selectMallShopByShopId(shopId);
        if (shop == null)
        {
            throw new ServiceException("\u5e97\u94fa\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(shop.getMerchantId());
    }

    public void assertShopIds(Long[] shopIds)
    {
        if (shopIds == null)
        {
            return;
        }
        for (Long shopId : shopIds)
        {
            assertShopId(shopId);
        }
    }

    public void assertShop(MallShop shop)
    {
        if (shop == null)
        {
            throw new ServiceException("\u5e97\u94fa\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(shop.getMerchantId());
    }

    public void applyMerchantShopWriteRules(MallShop shop, MallShop existing)
    {
        if (!MallMerchantUtils.isMerchantUser())
        {
            return;
        }
        if (existing != null)
        {
            shop.setMerchantId(existing.getMerchantId());
        }
    }

    public void applySettlementQueryScope(MerchantScoped query)
    {
        applyOrderQueryScope(query);
    }

    public void assertSettlementId(Long settlementId)
    {
        if (settlementId == null)
        {
            throw new ServiceException("\u7ed3\u7b97\u5355\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallSettlement settlement = mallSettlementService.selectMallSettlementBySettlementId(settlementId);
        if (settlement == null)
        {
            throw new ServiceException("\u7ed3\u7b97\u5355\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(settlement.getMerchantId());
    }

    public void assertSettlementIds(Long[] settlementIds)
    {
        if (settlementIds == null)
        {
            return;
        }
        for (Long settlementId : settlementIds)
        {
            assertSettlementId(settlementId);
        }
    }

    public void assertSettlement(MallSettlement settlement)
    {
        if (settlement == null)
        {
            throw new ServiceException("\u7ed3\u7b97\u5355\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(settlement.getMerchantId());
    }

    public void applyMerchantSettlementWriteRules(MallSettlement settlement, MallSettlement existing)
    {
        if (!MallMerchantUtils.isMerchantUser())
        {
            return;
        }
        if (existing != null)
        {
            settlement.setMerchantId(existing.getMerchantId());
        }
    }

    public void applyProductAuditQueryScope(MerchantScoped query)
    {
        applyOrderQueryScope(query);
    }

    public void assertProductAuditId(Long auditId)
    {
        if (auditId == null)
        {
            throw new ServiceException("\u5546\u54c1\u5ba1\u6838\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallProductAudit audit = mallProductAuditService.selectMallProductAuditByAuditId(auditId);
        if (audit == null)
        {
            throw new ServiceException("\u5546\u54c1\u5ba1\u6838\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(audit.getMerchantId());
    }

    public void assertProductAuditIds(Long[] auditIds)
    {
        if (auditIds == null)
        {
            return;
        }
        for (Long auditId : auditIds)
        {
            assertProductAuditId(auditId);
        }
    }

    public void assertProductAudit(MallProductAudit audit)
    {
        if (audit == null)
        {
            throw new ServiceException("\u5546\u54c1\u5ba1\u6838\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(audit.getMerchantId());
    }

    public void applyMerchantProductAuditWriteRules(MallProductAudit audit, MallProductAudit existing)
    {
        if (!MallMerchantUtils.isMerchantUser())
        {
            return;
        }
        if (existing != null)
        {
            audit.setMerchantId(existing.getMerchantId());
            audit.setAuditStatus(existing.getAuditStatus());
            audit.setAuditBy(existing.getAuditBy());
            audit.setAuditTime(existing.getAuditTime());
        }
    }

    public void assertOrderId(Long orderId)
    {
        if (orderId == null)
        {
            throw new ServiceException("\u8ba2\u5355\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallOrder order = mallOrderService.selectMallOrderByOrderId(orderId);
        if (order == null)
        {
            throw new ServiceException("\u8ba2\u5355\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(order.getMerchantId());
    }

    public void assertOrderIds(Long[] orderIds)
    {
        if (orderIds == null)
        {
            return;
        }
        for (Long orderId : orderIds)
        {
            assertOrderId(orderId);
        }
    }

    public void assertOrder(MallOrder order)
    {
        if (order == null)
        {
            throw new ServiceException("\u8ba2\u5355\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMerchantUtils.assertMerchantAccess(order.getMerchantId());
    }

    public void assertOrderItemId(Long itemId)
    {
        if (itemId == null)
        {
            throw new ServiceException("\u8ba2\u5355\u660e\u7ec6\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallOrderItem item = mallOrderItemService.selectMallOrderItemByItemId(itemId);
        if (item == null)
        {
            throw new ServiceException("\u8ba2\u5355\u660e\u7ec6\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        assertOrderId(item.getOrderId());
    }

    public void assertOrderItemIds(Long[] itemIds)
    {
        if (itemIds == null)
        {
            return;
        }
        for (Long itemId : itemIds)
        {
            assertOrderItemId(itemId);
        }
    }

    public void assertAfterSaleId(Long afterSaleId)
    {
        if (afterSaleId == null)
        {
            throw new ServiceException("\u552e\u540e\u5355\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallAfterSale afterSale = mallAfterSaleService.selectMallAfterSaleByAfterSaleId(afterSaleId);
        if (afterSale == null)
        {
            throw new ServiceException("\u552e\u540e\u5355\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        assertOrderId(afterSale.getOrderId());
    }

    public void assertAfterSaleIds(Long[] afterSaleIds)
    {
        if (afterSaleIds == null)
        {
            return;
        }
        for (Long afterSaleId : afterSaleIds)
        {
            assertAfterSaleId(afterSaleId);
        }
    }

    public void assertPayLogId(Long logId)
    {
        if (logId == null)
        {
            throw new ServiceException("\u652f\u4ed8\u6d41\u6c34\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallPayLog payLog = mallPayLogService.selectMallPayLogByLogId(logId);
        if (payLog == null)
        {
            throw new ServiceException("\u652f\u4ed8\u6d41\u6c34\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        assertOrderId(payLog.getOrderId());
    }

    public void assertPayLogIds(Long[] logIds)
    {
        if (logIds == null)
        {
            return;
        }
        for (Long logId : logIds)
        {
            assertPayLogId(logId);
        }
    }

    public void assertInvoiceId(Long invoiceId)
    {
        if (invoiceId == null)
        {
            throw new ServiceException("\u53d1\u7968\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallInvoice invoice = mallInvoiceService.selectMallInvoiceByInvoiceId(invoiceId);
        if (invoice == null)
        {
            throw new ServiceException("\u53d1\u7968\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        assertOrderId(invoice.getOrderId());
    }

    public void assertInvoiceIds(Long[] invoiceIds)
    {
        if (invoiceIds == null)
        {
            return;
        }
        for (Long invoiceId : invoiceIds)
        {
            assertInvoiceId(invoiceId);
        }
    }

    public void assertMessageId(Long messageId)
    {
        if (messageId == null)
        {
            throw new ServiceException("\u7559\u8a00\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        MallMessage message = mallMessageService.selectMallMessageByMessageId(messageId);
        if (message == null)
        {
            throw new ServiceException("\u7559\u8a00\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        assertMessage(message);
    }

    public void assertMessageIds(Long[] messageIds)
    {
        if (messageIds == null)
        {
            return;
        }
        for (Long messageId : messageIds)
        {
            assertMessageId(messageId);
        }
    }

    public void assertMessage(MallMessage message)
    {
        if (message == null)
        {
            throw new ServiceException("\u7559\u8a00\u4e0d\u5b58\u5728", HttpStatus.NOT_FOUND);
        }
        if (message.getProductId() != null)
        {
            assertProductId(message.getProductId());
            return;
        }
        if (MallMerchantUtils.isMerchantUser())
        {
            throw new ServiceException("\u65e0\u6743\u8bbf\u95ee\u8be5\u5546\u6237\u6570\u636e", HttpStatus.FORBIDDEN);
        }
    }

    public void applyMerchantOrderWriteRules(MallOrder order, MallOrder existing)
    {
        if (!MallMerchantUtils.isMerchantUser())
        {
            return;
        }
        if (existing != null)
        {
            order.setMerchantId(existing.getMerchantId());
        }
    }

    /** Merchant users cannot self-approve products. */
    public void applyMerchantProductWriteRules(MallProduct product, MallProduct existing, boolean isCreate)
    {
        if (!MallMerchantUtils.isMerchantUser())
        {
            return;
        }
        if (isCreate)
        {
            product.setVerifyStatus("0");
        }
        else if (existing != null)
        {
            product.setVerifyStatus(existing.getVerifyStatus());
            product.setMerchantId(existing.getMerchantId());
        }
    }
}
