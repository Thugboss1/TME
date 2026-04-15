// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser;

public class ArrayListI
{
    private int[] data;
    private int size;
    
    public ArrayListI() {
        this.data = new int[8];
    }
    
    public void add(final int value) {
        if (this.size == this.data.length) {
            this.expand();
        }
        this.data[this.size++] = value;
    }
    
    public int get(final int index) {
        if (index >= this.size) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.data[index];
    }
    
    public int size() {
        return this.size;
    }
    
    private void expand() {
        final int[] newdata = new int[this.data.length * 2];
        System.arraycopy(this.data, 0, newdata, 0, this.size);
        this.data = newdata;
    }
    
    public int[] toArray() {
        final int[] result = new int[this.size];
        System.arraycopy(this.data, 0, result, 0, this.size);
        return result;
    }
}
