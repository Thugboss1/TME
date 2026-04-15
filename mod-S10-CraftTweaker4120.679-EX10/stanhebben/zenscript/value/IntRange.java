// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.value;

public class IntRange
{
    private final int from;
    private final int to;
    
    public IntRange(final int from, final int to) {
        this.from = from;
        this.to = to;
    }
    
    public int getFrom() {
        return this.from;
    }
    
    public int getTo() {
        return this.to;
    }
}
