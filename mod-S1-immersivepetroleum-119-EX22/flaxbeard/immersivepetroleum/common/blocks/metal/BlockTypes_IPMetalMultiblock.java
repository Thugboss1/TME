// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks.metal;

import java.util.Locale;
import flaxbeard.immersivepetroleum.common.blocks.BlockIPBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_IPMetalMultiblock implements IStringSerializable, BlockIPBase.IBlockEnum
{
    DISTILLATION_TOWER(false), 
    DISTILLATION_TOWER_PARENT(false), 
    PUMPJACK(false), 
    PUMPJACK_PARENT(false);
    
    private boolean needsCustomState;
    
    private BlockTypes_IPMetalMultiblock(final boolean needsCustomState) {
        this.needsCustomState = needsCustomState;
    }
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return false;
    }
    
    public boolean needsCustomState() {
        return this.needsCustomState;
    }
    
    public String getCustomState() {
        final String[] split = this.func_176610_l().split("_");
        String s = split[0].toLowerCase(Locale.ENGLISH);
        for (int i = 1; i < split.length; ++i) {
            s = s + split[i].substring(0, 1).toUpperCase(Locale.ENGLISH) + split[i].substring(1).toLowerCase(Locale.ENGLISH);
        }
        return s;
    }
}
