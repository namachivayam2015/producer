package org.tw.model;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class TradeFxMetadata {
    public String remark;
    public String productCodeName;
    public String subProductCodeName;
}
