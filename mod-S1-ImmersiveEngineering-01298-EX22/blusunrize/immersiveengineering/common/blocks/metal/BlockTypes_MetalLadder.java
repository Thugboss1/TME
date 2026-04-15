// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_MetalLadder implements IStringSerializable, BlockIEBase.IBlockEnum
{
    NORMAL, 
    COVERED_STEEL, 
    COVERED_ALUMINUM;
    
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
