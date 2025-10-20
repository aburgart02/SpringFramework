package com.lab.framework.task27;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class AsyncService {

    @Async
    public void runAsyncTask() throws InterruptedException {
        System.out.println("Асинхронная задача начала выполняться в потоке: " + Thread.currentThread().getName());
        Thread.sleep(3000);
        System.out.println("Асинхронная задача завершена.");
    }
}