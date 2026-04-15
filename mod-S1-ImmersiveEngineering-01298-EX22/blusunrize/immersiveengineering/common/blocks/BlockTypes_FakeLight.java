// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import java.util.Locale;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_FakeLight implements IStringSerializable, BlockIEBase.IBlockEnum
{
    AIR;
    
    public String func_176610_l() {
        return this.toString().toLowerCase(Locale.ENGLISH);
    }
    
    public int getMeta() {
        return this.ordinal();
    }
    
    public boolean listForCreative() {
        return false;
    }
}
