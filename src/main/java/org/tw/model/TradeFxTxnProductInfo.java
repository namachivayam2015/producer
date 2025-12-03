package org.tw.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Builder
@Getter
@ToString
public class TradeFxTxnProductInfo extends ProductInfo{
    @NotNull(message = "UCIC is mandatory")
    public String ucic;
    public String accountNo;
    public String productCode;
    public String subProductCode;
    @NotNull(message = "transactionRefNo is mandatory")
    public String transactionRefNo;
    public String transactionAmount;
}