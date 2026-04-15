// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.command.argument;

public class Argument<T>
{
    private String name;
    private T value;
    
    public Argument(final String name, final T value) {
        this.name = name;
        this.value = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public T getValue() {
        return this.value;
    }
}
