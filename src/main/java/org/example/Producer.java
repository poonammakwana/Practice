package org.example;

import java.util.concurrent.ArrayBlockingQueue;

public class Producer implements Runnable {

    ArrayBlockingQueue<Integer> deque;

    public Producer(ArrayBlockingQueue<Integer> deque) {
        this.deque = deque;
    }

    @Override
    public void run() {

        System.out.println("Producer is running...");
        int val = 0;
        while (true) {
            try {
                System.out.println("Producing value..." + val);
                 deque.put(val++);
                 Thread.sleep(500);
            } catch (InterruptedException e) {}
        }
    }


    int cap = 10;
    int initialFuelQuantity = 5;
    int mileage = 5;
    int distance = 100;
    int fuelStationDistance = 20;


}
