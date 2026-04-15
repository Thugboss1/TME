// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.stone;

import java.util.Locale;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.util.IStringSerializable;

public enum BlockTypes_StoneDecoration implements IStringSerializable, BlockIEBase.IBlockEnum
{
    COKEBRICK, 
    BLASTBRICK, 
    BLASTBRICK_REINFORCED, 
    COKE, 
    HEMPCRETE, 
    CONCRETE, 
    CONCRETE_TILE, 
    CONCRETE_LEADED, 
    INSULATING_GLASS, 
    CONCRETE_SPRAYED, 
    ALLOYBRICK;
    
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
