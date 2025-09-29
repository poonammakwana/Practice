package org.example;

import java.util.concurrent.ArrayBlockingQueue;

public class Consumer implements Runnable {

    ArrayBlockingQueue<Integer> deque;

    public Consumer(ArrayBlockingQueue<Integer> deque) {
        this.deque = deque;
    }


    @Override
    public void run() {
        System.out.println("Consumer is running...");
        int val = 0;
        while (true) {
            try {
                val = deque.take();
                System.out.println("Consuming value..." + val);
                Thread.sleep(500);
            } catch (InterruptedException e) {}
        }
    }
}
