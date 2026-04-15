// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser;

public class HashMapII
{
    private int[] keys;
    private int[] values;
    private int[] next;
    private int mask;
    private int size;
    
    public HashMapII() {
        this.keys = new int[16];
        this.values = new int[16];
        this.next = new int[16];
        this.mask = 15;
        this.size = 0;
        for (int i = 0; i < this.keys.length; ++i) {
            this.keys[i] = Integer.MIN_VALUE;
        }
    }
    
    public int size() {
        return this.size;
    }
    
    public void put(final int key, final int value) {
        if (this.size > this.keys.length * 3 >> 2) {
            this.expand();
        }
        int index = key & this.mask;
        if (this.keys[index] == Integer.MIN_VALUE) {
            this.keys[index] = key;
            this.values[index] = value;
        }
        else {
            while (this.next[index] != 0) {
                index = this.next[index] - 1;
                if (this.keys[index] == key) {
                    this.values[index] = value;
                    return;
                }
            }
            final int ref = index;
            while (this.keys[index] != Integer.MIN_VALUE) {
                if (++index == this.keys.length) {
                    index = 0;
                }
            }
            this.next[ref] = index + 1;
            this.keys[index] = key;
            this.values[index] = value;
        }
        ++this.size;
    }
    
    public int get(final int key) {
        int index;
        for (index = (key & this.mask); this.keys[index] != key; index = this.next[index] - 1) {
            if (this.next[index] == 0) {
                return Integer.MIN_VALUE;
            }
        }
        return this.values[index];
    }
    
    public int get(final int key, final int def) {
        int index;
        for (index = (key & this.mask); this.keys[index] != key; index = this.next[index] - 1) {
            if (this.next[index] == 0) {
                return def;
            }
        }
        return this.values[index];
    }
    
    public boolean containsKey(final int key) {
        for (int index = key & this.mask; this.keys[index] != key; index = this.next[index] - 1) {
            if (this.next[index] == 0) {
                return false;
            }
        }
        return true;
    }
    
    public IteratorI keys() {
        return new KeyIterator();
    }
    
    public int[] keysArray() {
        final int[] result = new int[this.size];
        int ix = 0;
        for (final int key : this.keys) {
            if (key != Integer.MIN_VALUE) {
                result[ix++] = key;
            }
        }
        return result;
    }
    
    private void expand() {
        final int[] newKeys = new int[this.keys.length * 2];
        final int[] newValues = new int[this.values.length * 2];
        final int[] newNext = new int[this.next.length * 2];
        final int newMask = newKeys.length - 1;
        for (int i = 0; i < newKeys.length; ++i) {
            newKeys[i] = Integer.MIN_VALUE;
        }
        for (int i = 0; i < this.keys.length; ++i) {
            if (this.keys[i] != Integer.MIN_VALUE) {
                final int key = this.keys[i];
                final int value = this.values[i];
                int index = key & newMask;
                if (newKeys[index] == Integer.MIN_VALUE) {
                    newKeys[index] = key;
                    newValues[index] = value;
                }
                else {
                    while (newNext[index] != 0) {
                        index = newNext[index] - 1;
                    }
                    final int ref = index;
                    while (newKeys[index] != Integer.MIN_VALUE) {
                        index = (index + 1 & newMask);
                    }
                    newNext[ref] = index + 1;
                    newKeys[index] = key;
                    newValues[index] = value;
                }
            }
        }
        this.keys = newKeys;
        this.values = newValues;
        this.next = newNext;
        this.mask = newMask;
    }
    
    private class KeyIterator implements IteratorI
    {
        private int i;
        
        public KeyIterator() {
            this.i = 0;
            this.skip();
        }
        
        @Override
        public boolean hasNext() {
            return this.i < HashMapII.this.keys.length;
        }
        
        @Override
        public int next() {
            final int result = HashMapII.this.keys[this.i++];
            this.skip();
            return result;
        }
        
        private void skip() {
            while (this.i < HashMapII.this.keys.length && HashMapII.this.keys[this.i] == Integer.MIN_VALUE) {
                ++this.i;
            }
        }
    }
}
