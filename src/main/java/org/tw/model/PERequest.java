package org.tw.model;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Builder
@Getter
public class PERequest {

    @Setter
    public String appId;
    @NotNull(message = "Channel cannot be null")
    public String channel;
    @NotNull(message = "Transaction Type cannot be null")
    public String transactionType;
    @Setter
    public Object productInfo;

}
