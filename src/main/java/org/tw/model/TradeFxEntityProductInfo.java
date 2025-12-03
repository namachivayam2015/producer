package org.tw.model;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Builder
@Getter
public class TradeFxEntityProductInfo extends ProductInfo {
    @NotNull(message = "ucic is required")
    public String ucic;
    @NotNull(message = "accountNo is required")
    public String accountNo;
    public String productCode;
    public String subProductCode;
    public Integer amb;
    public TradeFxMetadata metadata;
}
