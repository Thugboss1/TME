// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.utils;

import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.mana.IManaBlock;

public interface ILastManaAknowledgedTile extends IManaBlock
{
    int getLastKnownMana();
    
    void setLastKnownMana(final int p0);
    
    BlockPos pos();
}
