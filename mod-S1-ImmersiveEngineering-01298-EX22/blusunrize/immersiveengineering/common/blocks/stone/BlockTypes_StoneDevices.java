// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.stone;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_StoneDevices implements IStringSerializable, BlockIEBase.IBlockEnum
{
    COKE_OVEN, 
    BLAST_FURNACE, 
    BLAST_FURNACE_ADVANCED, 
    CONCRETE_SHEET, 
    CONCRETE_QUARTER, 
    CONCRETE_THREEQUARTER, 
    CORESAMPLE, 
    ALLOY_SMELTER;
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return this.ordinal() > 2 && this.ordinal() < 6;
    }
}
