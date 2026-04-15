// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.plant;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_Hemp implements IStringSerializable, BlockIEBase.IBlockEnum
{
    BOTTOM0, 
    BOTTOM1, 
    BOTTOM2, 
    BOTTOM3, 
    BOTTOM4, 
    TOP0;
    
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
