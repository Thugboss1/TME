// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.utils;

import java.util.LinkedList;

public class TaskedThread extends Thread
{
    private final LinkedList<Runnable> tasks;
    private boolean running;
    
    public TaskedThread() {
        this.tasks = new LinkedList<Runnable>();
        this.running = true;
        this.start();
    }
    
    public final void addTask(final Runnable task) {
        this.tasks.addLast(task);
        synchronized (this.tasks) {
            this.tasks.notifyAll();
        }
    }
    
    @Override
    public void interrupt() {
        this.running = false;
        super.interrupt();
    }
    
    @Override
    public void run() {
        while (this.running) {
            synchronized (this.tasks) {
                try {
                    this.tasks.wait();
                }
                catch (final InterruptedException ex) {}
            }
            while (!this.tasks.isEmpty()) {
                this.tasks.pop().run();
            }
        }
    }
}
