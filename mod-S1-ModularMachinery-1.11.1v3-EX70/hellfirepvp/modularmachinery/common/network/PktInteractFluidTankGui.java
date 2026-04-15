// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.network;

import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import hellfirepvp.modularmachinery.client.gui.GuiContainerFluidHatch;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import hellfirepvp.modularmachinery.common.tiles.base.TileFluidTank;
import hellfirepvp.modularmachinery.common.container.ContainerFluidHatch;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import hellfirepvp.modularmachinery.common.util.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PktInteractFluidTankGui implements IMessage, IMessageHandler<PktInteractFluidTankGui, IMessage>
{
    private ItemStack held;
    
    public PktInteractFluidTankGui() {
        this(ItemStack.field_190927_a);
    }
    
    public PktInteractFluidTankGui(final ItemStack held) {
        this.held = held;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.held = ByteBufUtils.readItemStack(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeItemStack(buf, this.held);
    }
    
    public IMessage onMessage(final PktInteractFluidTankGui pkt, final MessageContext ctx) {
        if (ctx.side == Side.SERVER) {
            FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                final EntityPlayer player = (EntityPlayer)ctx.getServerHandler().field_147369_b;
                if (player.field_71070_bA instanceof ContainerFluidHatch) {
                    final TileFluidTank hatch = ((ContainerFluidHatch)player.field_71070_bA).getOwner();
                    final ItemStack holding = player.field_71071_by.func_70445_o();
                    if (!holding.func_190926_b()) {
                        final FluidActionResult fas = FluidUtil.tryEmptyContainer(holding, (IFluidHandler)hatch.getTank(), 1000, player, true);
                        if (fas.isSuccess()) {
                            player.field_71071_by.func_70437_b(fas.getResult());
                        }
                    }
                }
                return;
            });
        }
        else {
            this.updateClientHand(pkt);
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    private void updateClientHand(final PktInteractFluidTankGui pkt) {
        final GuiScreen gui = Minecraft.func_71410_x().field_71462_r;
        if (gui instanceof GuiContainerFluidHatch) {
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            if (!player.field_71071_by.func_70445_o().func_190926_b()) {
                player.field_71071_by.func_70437_b(pkt.held);
            }
        }
    }
}
