package com.ljm.boot.kafka.controller;

import com.ljm.boot.kafka.config.KafkaConfig;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;


/**
 * @Description
 * @Author Dominick Li
 * @CreateTime 2024/1/16 14:41
 **/
@Slf4j
@RestController
public class KafkaProducerController {

    @Resource
    private KafkaTemplate<String, String> kafkaTemplate;

    /**
     * 正常消息发送
     */
    @GetMapping("/send/{msg}")
    public String sendMessage(@PathVariable String msg) {
        log.info("sendMsg={}", msg);
        kafkaTemplate.send(KafkaConfig.DEFAULT_TOPIC, msg);
        return "success";
    }

    /**
     * 带回调的消息发送
     */
    @GetMapping("/sendCallback/{msg}")
    public String sendCallbackMessage(@PathVariable String msg) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(KafkaConfig.DEFAULT_TOPIC, msg);
        future.whenComplete((result, throwable) -> {
            if (throwable != null) {
                log.error("send msg to kafka error:{}", throwable.getMessage());
            } else if (result != null) {
                log.info("send msg to kafka success topic={},partition={}，msg={}",
                        result.getRecordMetadata().topic(), result.getRecordMetadata().partition(), result.getProducerRecord().value());
            }
        });
        return "success";
    }

}

