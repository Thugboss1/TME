// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;

public interface IContainerLiquidTanks
{
    @SideOnly(Side.CLIENT)
    void handlePipetteClickClient(final int p0, final EntityPlayer p1);
    
    void handlePipetteClick(final int p0, final EntityPlayerMP p1);
    
    IFluidTank getTank(final int p0);
}
