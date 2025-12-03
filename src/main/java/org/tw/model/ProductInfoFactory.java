package org.tw.model;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import jakarta.validation.Validator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Component
public class ProductInfoFactory {

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    private Validator validator;

    public ProductInfoFactory() {
        registry.put(key("zerotfx", "TRANSACTION"), TradeFxTxnProductInfo.class);
        registry.put(key("zerotfx", "CREATE"), TradeFxEntityProductInfo.class);
    }

    private final Map<String, Class<? extends ProductInfo>> registry = new HashMap<>();

    private String key(String appId, String txnType) {
        return appId.toUpperCase() + ":" + txnType.toUpperCase();
    }

    public Class<? extends ProductInfo> resolve(String appId, String txnType) {
        return registry.get(key(appId, txnType));
    }

    public ProductInfo build(String appId, String transactionType, Map<String, Object> input) {

        Class<? extends ProductInfo> targetClass = resolve(appId, transactionType);

        ProductInfo productInfo = objectMapper.convertValue(input, targetClass);

        Set<ConstraintViolation<ProductInfo>> violations = validator.validate(productInfo);
        if (!violations.isEmpty()) {
            throw new ConstraintViolationException(violations);
        }
        return productInfo;

    }
}