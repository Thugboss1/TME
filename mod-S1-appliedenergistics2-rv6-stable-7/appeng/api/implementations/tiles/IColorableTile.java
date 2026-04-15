// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.tiles;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import appeng.api.util.AEColor;

public interface IColorableTile
{
    AEColor getColor();
    
    boolean recolourBlock(final EnumFacing p0, final AEColor p1, final EntityPlayer p2);
}
