package com.ljm.redislock.test;

import java.util.concurrent.CountDownLatch;
import org.springframework.web.client.RestTemplate;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SimulateTest {

    public static void main(String[] args)throws Exception {
        //并发的线程数
        int threadSize=100;
        ExecutorService fixedThreadPool=Executors.newFixedThreadPool(threadSize);
        CountDownLatch countDownLatch=new CountDownLatch(threadSize);
        for(int i=0;i<threadSize;i++) {
            fixedThreadPool.submit(() -> {
                RestTemplate restTemplate = new RestTemplate();
                String result = restTemplate.getForObject("http://localhost:8005/deduct_stock/1", String.class);
                System.out.println(result);
                countDownLatch.countDown();
            });
        }
        countDownLatch.await();
        fixedThreadPool.shutdown();
    }
}
