package org.firstinspires.ftc.teamcode.sunnyindustries.services;

import org.firstinspires.ftc.teamcode.sunnyindustries.sensors.Updater;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AsyncService {

    private final List<Updater> updaters;
    private int delay = 25;  // Default delay in milliseconds
    private final Lock lock = new ReentrantLock();  // Lock for thread safety
    private ScheduledExecutorService scheduler;

    public AsyncService() {
        this.updaters = new ArrayList<>();
    }

    public AsyncService addUpdater(Updater updater) {
        updaters.add(updater);
        return this;
    }

    public AsyncService setDelay(int delay) {
        this.delay = delay;
        return this;
    }

    public void start() {
        scheduler = Executors.newSingleThreadScheduledExecutor();
        scheduler.scheduleWithFixedDelay(this::updateUpdaters, 0, delay, TimeUnit.MILLISECONDS);
    }

    private void updateUpdaters() {
        lock.lock();  // Lock to ensure thread safety when accessing updaters
        try {
            // Call poll method of each updater asynchronously
            for (Updater updater : updaters) {
                updater.poll();
            }
        } finally {
            lock.unlock();  // Always unlock in a finally block
        }
    }

    public void stop() {
        if (scheduler != null) {
            scheduler.shutdown();  // Shutdown the scheduler
        }
    }
}
