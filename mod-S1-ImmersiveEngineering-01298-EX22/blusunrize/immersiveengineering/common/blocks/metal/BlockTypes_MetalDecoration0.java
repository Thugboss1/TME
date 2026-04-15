// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_MetalDecoration0 implements IStringSerializable, BlockIEBase.IBlockEnum
{
    COIL_LV, 
    COIL_MV, 
    COIL_HV, 
    RS_ENGINEERING, 
    LIGHT_ENGINEERING, 
    HEAVY_ENGINEERING, 
    GENERATOR, 
    RADIATOR;
    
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
