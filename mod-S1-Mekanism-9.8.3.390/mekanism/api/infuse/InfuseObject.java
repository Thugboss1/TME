// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.infuse;

public class InfuseObject
{
    public InfuseType type;
    public int stored;
    
    public InfuseObject(final InfuseType infusion, final int i) {
        this.type = infusion;
        this.stored = i;
    }
}
