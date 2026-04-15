// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_WoodenDevice1 implements IStringSerializable, BlockIEBase.IBlockEnum
{
    WATERMILL, 
    WINDMILL, 
    WINDMILL_ADVANCED, 
    POST, 
    WALLMOUNT;
    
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
