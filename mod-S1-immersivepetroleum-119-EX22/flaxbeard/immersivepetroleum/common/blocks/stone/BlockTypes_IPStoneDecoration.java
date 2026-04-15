// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common.blocks.stone;

import java.util.Locale;
import flaxbeard.immersivepetroleum.common.blocks.BlockIPBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_IPStoneDecoration implements IStringSerializable, BlockIPBase.IBlockEnum
{
    ASPHALT;
    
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
