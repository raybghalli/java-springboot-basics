package org.cts.concurrentcollectionstodo;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

public class SeatBookingApp {

    private final ConcurrentHashMap<String, Boolean> bookings = new ConcurrentHashMap<>();

    public ConcurrentHashMap<String, Boolean> seatSystem() {
        //Add seats
        for (int i = 0; i < 100; i++) {
            bookings.put(String.valueOf(i+1), false);
        }

        return bookings;
    }

    public void bookSeat(String seat) {
        ReentrantLock lock = new ReentrantLock();

        lock.lock();
        if(idSeatBooked(seat)) {
            System.out.println("Already Booked....!");
        } else {
            bookings.put(seat, true);
            System.out.println("Seat booked by " + Thread.currentThread().getName());
        }
        lock.unlock();
    }

    public boolean idSeatBooked(String seat) {
        System.out.println(Thread.currentThread().getName() + " -- " + bookings.get(seat));
        return bookings.get(seat);
    }

    public static void main(String[] args) {

        SeatBookingApp app = new SeatBookingApp();

        System.out.println(app.seatSystem());

        //app.bookSeat("5");
        //app.bookSeat("5");

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 0; i < 3; i++) {
            executor.submit(() -> {
                for (int j = 0; j < 10; j++) {
                    app.bookSeat(String.valueOf(j+1));

                    System.out.println();
                    System.out.println("Seat = " + j+1);
                }
            });
        }

        executor.shutdown();

    }


}
