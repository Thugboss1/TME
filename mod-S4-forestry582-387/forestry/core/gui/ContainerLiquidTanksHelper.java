// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.item.Item;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import forestry.core.network.IForestryPacketServer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketPipetteClick;
import forestry.api.core.IToolPipette;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.tileentity.TileEntity;

public class ContainerLiquidTanksHelper<T extends TileEntity & ILiquidTankTile> implements IContainerLiquidTanks
{
    private final T tile;
    
    public ContainerLiquidTanksHelper(final T tile) {
        this.tile = tile;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handlePipetteClickClient(final int slot, final EntityPlayer player) {
        final ItemStack itemstack = player.field_71071_by.func_70445_o();
        if (itemstack.func_77973_b() instanceof IToolPipette) {
            NetworkUtil.sendToServer(new PacketPipetteClick(slot));
        }
    }
    
    @Override
    public void handlePipetteClick(final int slot, final EntityPlayerMP player) {
        final ItemStack itemstack = player.field_71071_by.func_70445_o();
        final Item held = itemstack.func_77973_b();
        if (!(held instanceof IToolPipette)) {
            return;
        }
        final IToolPipette pipette = (IToolPipette)held;
        final IFluidTank tank = this.tile.getTankManager().getTank(slot);
        final int liquidAmount = tank.getFluidAmount();
        final IFluidHandlerItem fluidHandlerItem = FluidUtil.getFluidHandler(itemstack);
        if (fluidHandlerItem != null) {
            if (pipette.canPipette(itemstack) && liquidAmount > 0) {
                if (liquidAmount > 0 && tank instanceof FluidTank) {
                    final FluidStack fillAmount = ((FluidTank)tank).drainInternal(1000, true);
                    final int filled = fluidHandlerItem.fill(fillAmount, true);
                    tank.drain(filled, true);
                    player.field_71071_by.func_70437_b(fluidHandlerItem.getContainer());
                    player.func_71113_k();
                }
            }
            else {
                final FluidStack potential = fluidHandlerItem.drain(Integer.MAX_VALUE, false);
                if (potential != null && tank instanceof FluidTank) {
                    final int fill = tank.fill(potential, true);
                    fluidHandlerItem.drain(fill, true);
                    player.field_71071_by.func_70437_b(fluidHandlerItem.getContainer());
                    player.func_71113_k();
                }
            }
        }
    }
    
    @Override
    public IFluidTank getTank(final int slot) {
        return this.tile.getTankManager().getTank(slot);
    }
}
