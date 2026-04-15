// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_MetalDecoration2 implements IStringSerializable, BlockIEBase.IBlockEnum
{
    STEEL_POST, 
    STEEL_WALLMOUNT, 
    ALUMINUM_POST, 
    ALUMINUM_WALLMOUNT, 
    LANTERN, 
    RAZOR_WIRE, 
    TOOLBOX, 
    STEEL_SLOPE, 
    ALU_SLOPE;
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return this != BlockTypes_MetalDecoration2.TOOLBOX;
    }
}
