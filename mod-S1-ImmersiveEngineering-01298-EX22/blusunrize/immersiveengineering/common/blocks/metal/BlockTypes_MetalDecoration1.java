// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_MetalDecoration1 implements IStringSerializable, BlockIEBase.IBlockEnum
{
    STEEL_FENCE(false), 
    STEEL_SCAFFOLDING_0(true), 
    STEEL_SCAFFOLDING_1(true), 
    STEEL_SCAFFOLDING_2(true), 
    ALUMINUM_FENCE(false), 
    ALUMINUM_SCAFFOLDING_0(true), 
    ALUMINUM_SCAFFOLDING_1(true), 
    ALUMINUM_SCAFFOLDING_2(true);
    
    private boolean isScaffold;
    
    private BlockTypes_MetalDecoration1(final boolean isScaffold) {
        this.isScaffold = isScaffold;
    }
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return true;
    }
    
    public boolean isScaffold() {
        return this.isScaffold;
    }
}
