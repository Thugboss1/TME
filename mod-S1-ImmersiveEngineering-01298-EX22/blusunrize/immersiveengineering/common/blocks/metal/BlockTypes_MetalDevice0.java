// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_MetalDevice0 implements IStringSerializable, BlockIEBase.IBlockEnum
{
    CAPACITOR_LV, 
    CAPACITOR_MV, 
    CAPACITOR_HV, 
    CAPACITOR_CREATIVE, 
    BARREL, 
    FLUID_PUMP, 
    FLUID_PLACER;
    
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
