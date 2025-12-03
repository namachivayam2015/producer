package org.tw.controller;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tw.model.PERequest;
import org.tw.model.ProductInfoFactory;
import org.tw.model.TradeFxEntityProductInfo;
import org.tw.model.TradeFxTxnProductInfo;
import org.tw.service.KafkaProducerService;

import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class KafkaController {

    private final KafkaProducerService kafkaProducerService;

    @Autowired
    ProductInfoFactory productInfoFactory;

    @Autowired
    ObjectMapper objectMapper;

    public record PublishRequest(String message) {}

    @PostMapping("/kafka/publish")
    public ResponseEntity<String> publishMessage(@RequestBody PublishRequest request) {
        if (request.message() == null || request.message().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("Message cannot be empty.");
        }
        kafkaProducerService.sendMessage(request.message());
        return ResponseEntity.ok("Message published successfully.");
    }

    @PostMapping("/{appId}/transaction")
    public ResponseEntity<?> recordTransaction(@PathVariable(value = "appId", required = true) String appId, @Valid @RequestBody PERequest peRequest){
        System.out.println(peRequest.getChannel() +"---"+peRequest.getAppId());
        peRequest.setAppId(appId);
        System.out.println(peRequest.getChannel() +"---"+peRequest.getAppId());
        Map<String, Object> productInfoMap = objectMapper.convertValue(peRequest.getProductInfo(), new TypeReference<Map<String, Object>>() {});
        TradeFxTxnProductInfo txnProductInfo = (TradeFxTxnProductInfo) productInfoFactory.build(appId, peRequest.getTransactionType(), productInfoMap);
        peRequest.setProductInfo(txnProductInfo);
        System.out.println("productInfo :: "+txnProductInfo.toString());
        return ResponseEntity.ok("Transaction recorded successfully.");
    }

    @PostMapping("/{appId}/entity")
    public ResponseEntity<?> createEntity(@PathVariable(value = "appId", required = true) String appId, @Valid @RequestBody PERequest peRequest){
        System.out.println(peRequest.getChannel() +"---"+peRequest.getAppId());
        peRequest.setAppId(appId);
        System.out.println(peRequest.getChannel() +"---"+peRequest.getAppId());
        Map<String, Object> productInfoMap = objectMapper.convertValue(peRequest.getProductInfo(), new TypeReference<Map<String, Object>>() {});
        TradeFxEntityProductInfo entityProductInfo = (TradeFxEntityProductInfo) productInfoFactory.build(appId, peRequest.getTransactionType(), productInfoMap);
        peRequest.setProductInfo(entityProductInfo);
        System.out.println("productInfo :: "+entityProductInfo.toString());
        return ResponseEntity.ok("Entity created successfully.");
    }

}
