package org.example.custom.pool;

public class CustomThreadPoolMain {

    public static void main(String[] args) throws InterruptedException {
        var customThreadPool = new IlyashCustomThreadPool(2);

        customThreadPool.execute(() -> {
            System.out.println(Thread.currentThread().getName());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("end - 1");
        });

        customThreadPool.execute(
                () -> {
                    System.out.println(Thread.currentThread().getName());
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("end - 2");
                }
        );

        Thread.sleep(1000);

        customThreadPool.shutdown();
    }
}
