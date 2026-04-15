// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.corporea;

public class CorporeaRequest
{
    public final Object matcher;
    public final boolean checkNBT;
    public int count;
    public int foundItems;
    public int extractedItems;
    
    public CorporeaRequest(final Object matcher, final boolean checkNBT, final int count) {
        this.foundItems = 0;
        this.extractedItems = 0;
        this.matcher = matcher;
        this.checkNBT = checkNBT;
        this.count = count;
    }
}
