// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks.metal;

import java.util.Locale;
import flaxbeard.immersivepetroleum.common.blocks.BlockIPBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_IPMetalDevice implements IStringSerializable, BlockIPBase.IBlockEnum
{
    AUTOMATIC_LUBRICATOR, 
    GAS_GENERATOR;
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return true;
    }
}
