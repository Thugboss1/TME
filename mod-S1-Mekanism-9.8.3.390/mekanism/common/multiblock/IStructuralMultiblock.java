// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.multiblock;

import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;

public interface IStructuralMultiblock
{
    boolean onActivate(final EntityPlayer p0, final EnumHand p1, final ItemStack p2);
    
    boolean canInterface(final TileEntity p0);
    
    void setController(final Coord4D p0);
    
    void doUpdate();
}
