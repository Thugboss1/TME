// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IContainerSocketed
{
    @SideOnly(Side.CLIENT)
    void handleChipsetClick(final int p0);
    
    void handleChipsetClickServer(final int p0, final EntityPlayerMP p1, final ItemStack p2);
    
    @SideOnly(Side.CLIENT)
    void handleSolderingIronClick(final int p0);
    
    void handleSolderingIronClickServer(final int p0, final EntityPlayerMP p1, final ItemStack p2);
}
