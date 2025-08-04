package org.example.custom.pool;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;

public class IlyashCustomThreadPool implements Executor {

    private static final String PREFIX_THREAD_NAME = "ilysh-custom";
    private final BlockingQueue<Runnable> taskQueue;
    private final List<Thread> workerThreads;

    public IlyashCustomThreadPool(int poolSize) {
        this.taskQueue = new LinkedBlockingDeque<>();
        this.workerThreads = new ArrayList<>(poolSize);

        for (int i = 0; i < poolSize; i++) {
            var worker = new TaskWorker(PREFIX_THREAD_NAME + "-" + i);
            workerThreads.add(worker);
            worker.start();
        }
    }

    @Override
    public void execute(Runnable command) {
        try {
            taskQueue.put(command);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void shutdown() {
        for (Thread worker : workerThreads) {
            worker.interrupt();
        }
    }


    private class TaskWorker extends Thread {

        public TaskWorker(String name) {
            super(name);
        }

        @Override
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    var task = taskQueue.take();
                    System.out.println("Запускается задача на выполнение");
                    task.run();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
