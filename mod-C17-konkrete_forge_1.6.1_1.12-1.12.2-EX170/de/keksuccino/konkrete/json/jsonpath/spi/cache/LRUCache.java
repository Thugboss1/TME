// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.spi.cache;

import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Deque;
import de.keksuccino.konkrete.json.jsonpath.JsonPath;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class LRUCache implements Cache
{
    private final ReentrantLock lock;
    private final Map<String, JsonPath> map;
    private final Deque<String> queue;
    private final int limit;
    
    public LRUCache(final int limit) {
        this.lock = new ReentrantLock();
        this.map = new ConcurrentHashMap<String, JsonPath>();
        this.queue = new LinkedList<String>();
        this.limit = limit;
    }
    
    @Override
    public void put(final String key, final JsonPath value) {
        final JsonPath oldValue = this.map.put(key, value);
        if (oldValue != null) {
            this.removeThenAddKey(key);
        }
        else {
            this.addKey(key);
        }
        if (this.map.size() > this.limit) {
            this.map.remove(this.removeLast());
        }
    }
    
    @Override
    public JsonPath get(final String key) {
        final JsonPath jsonPath = this.map.get(key);
        if (jsonPath != null) {
            this.removeThenAddKey(key);
        }
        return jsonPath;
    }
    
    private void addKey(final String key) {
        this.lock.lock();
        try {
            this.queue.addFirst(key);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    private String removeLast() {
        this.lock.lock();
        try {
            final String removedKey = this.queue.removeLast();
            return removedKey;
        }
        finally {
            this.lock.unlock();
        }
    }
    
    private void removeThenAddKey(final String key) {
        this.lock.lock();
        try {
            this.queue.removeFirstOccurrence(key);
            this.queue.addFirst(key);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    private void removeFirstOccurrence(final String key) {
        this.lock.lock();
        try {
            this.queue.removeFirstOccurrence(key);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    public JsonPath getSilent(final String key) {
        return this.map.get(key);
    }
    
    public void remove(final String key) {
        this.removeFirstOccurrence(key);
        this.map.remove(key);
    }
    
    public int size() {
        return this.map.size();
    }
    
    @Override
    public String toString() {
        return this.map.toString();
    }
}
