// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage;

import javax.annotation.Nullable;

public enum BackpackMode
{
    NORMAL((String)null), 
    LOCKED("for.storage.backpack.mode.locked"), 
    RECEIVE("for.storage.backpack.mode.receiving"), 
    RESUPPLY("for.storage.backpack.mode.resupply");
    
    @Nullable
    private final String unlocalizedInfo;
    
    private BackpackMode(final String unlocalizedInfo) {
        this.unlocalizedInfo = unlocalizedInfo;
    }
    
    @Nullable
    public String getUnlocalizedInfo() {
        return this.unlocalizedInfo;
    }
}
