package org.example.model.dto;

import lombok.Data;

/**
 * 查询进件状态请求
 */
@Data
public class QueryOnboardingStatusRequest {

    /**
     * 申请单号（支付宝返回的唯一标识）
     */
    private String applyId;

    /**
     * 外部业务号
     */
    private String outBizNo;

    public QueryOnboardingStatusRequest(String applyId) {
        this.applyId = applyId;
    }

    public QueryOnboardingStatusRequest(String applyId, String outBizNo) {
        this.applyId = applyId;
        this.outBizNo = outBizNo;
    }
}
