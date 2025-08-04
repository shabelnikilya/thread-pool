package org.example.custom.pool;

import java.util.Random;

public final class TaskUtils {
    private final static Random random = new Random();

    private TaskUtils() {
    }


    public static int runHeavyCalculate(int start) {
        try {
            Thread.sleep(1_000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return start + random.nextInt();
    }
}
