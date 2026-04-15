// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.block.prop;

import net.minecraft.util.IStringSerializable;

public enum ItemBusSize implements IStringSerializable
{
    TINY(1), 
    SMALL(4), 
    NORMAL(6), 
    REINFORCED(9), 
    BIG(12), 
    HUGE(16), 
    LUDICROUS(32);
    
    private int slots;
    private final int defaultConfigSize;
    
    private ItemBusSize(final int defaultConfigSize) {
        this.defaultConfigSize = defaultConfigSize;
        this.slots = this.defaultConfigSize;
    }
    
    public int getSlotCount() {
        return this.slots;
    }
    
    public String func_176610_l() {
        return this.name().toLowerCase();
    }
}
