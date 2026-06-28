package com.example.hitboxer;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @Title:
 * @Package: com.sunroam.Crewhealth.thread
 * @Description:
 * @author: 创客软件工作室
 * @date: 2021/10/25 0:48
 * @version: V1.0
 */
public class AsyncTask {
    private static final LinkedBlockingQueue<Runnable> cacheQueue = new LinkedBlockingQueue<>();
    private static final LinkedBlockingQueue<Runnable> singleQueue = new LinkedBlockingQueue<>();
    public static final ThreadPoolExecutor SERIAL_EXECUTOR = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, singleQueue, new RejectedExecutionHandler() {
        @Override
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            try {
                singleQueue.put(r);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    });
    public static final ThreadPoolExecutor THREAD_POOL_EXECUTOR = new ThreadPoolExecutor(0, 5, 60, TimeUnit.MILLISECONDS, cacheQueue, new RejectedExecutionHandler() {
        @Override
        public void rejectedExecution(Runnable r, ThreadPoolExecutor executor) {
            try {
                cacheQueue.put(r);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    });
}
