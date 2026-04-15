// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import appeng.api.networking.crafting.ICraftingJob;
import appeng.api.networking.crafting.ICraftingGrid;
import java.util.concurrent.Future;
import appeng.api.networking.IGridNode;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import appeng.me.GridAccessException;
import thaumicenergistics.container.crafting.ContainerCraftConfirmBridge;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.client.gui.GuiHandler;
import thaumicenergistics.init.ModGUIs;
import appeng.api.networking.crafting.ICraftingCallback;
import thaumicenergistics.integration.appeng.grid.GridUtil;
import thaumicenergistics.integration.appeng.grid.IThEGridHost;
import thaumicenergistics.part.PartBase;
import thaumicenergistics.container.crafting.ContainerCraftAmountBridge;
import net.minecraft.util.IThreadListener;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketCraftRequest implements IMessage
{
    private int amount;
    private boolean shift;
    
    public PacketCraftRequest() {
    }
    
    public PacketCraftRequest(final int amount, final boolean shift) {
        this.amount = amount;
        this.shift = shift;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.amount = buf.readInt();
        this.shift = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.amount);
        buf.writeBoolean(this.shift);
    }
    
    public static class Handler implements IMessageHandler<PacketCraftRequest, IMessage>
    {
        public IMessage onMessage(final PacketCraftRequest message, final MessageContext ctx) {
            final NetHandlerPlayServer handler = ctx.getServerHandler();
            final EntityPlayerMP player = handler.field_147369_b;
            final IThreadListener thread = (IThreadListener)player.field_70170_p;
            thread.func_152344_a(() -> {
                if (!(player.field_71070_bA instanceof ContainerCraftAmountBridge)) {
                    return;
                }
                else {
                    final ContainerCraftAmountBridge ca = (ContainerCraftAmountBridge)player.field_71070_bA;
                    if (!(ca.getTarget() instanceof PartBase) || !(ca.getTarget() instanceof IThEGridHost) || ca.getItemToCraft() == null) {
                        return;
                    }
                    else {
                        final PartBase part = (PartBase)ca.getTarget();
                        final IGridNode node = part.getGridNode();
                        ca.getItemToCraft().setStackSize((long)message.amount);
                        Future job = null;
                        try {
                            final ICraftingGrid cg = GridUtil.getCraftingGrid(node);
                            job = cg.beginCraftingJob(ca.getWorld(), ca.getGrid(), ca.getActionSrc(), ca.getItemToCraft(), (ICraftingCallback)null);
                            GuiHandler.openGUI(ModGUIs.AE2_CRAFT_CONFIRM, (EntityPlayer)player, part.getLocation().getPos(), part.side);
                            if (player.field_71070_bA instanceof ContainerCraftConfirmBridge) {
                                final ContainerCraftConfirmBridge cc = (ContainerCraftConfirmBridge)player.field_71070_bA;
                                cc.setAutoStart(message.shift);
                                cc.setJob(job);
                                cc.func_75142_b();
                            }
                        }
                        catch (final GridAccessException ignored) {
                            if (job != null) {
                                job.cancel(true);
                            }
                        }
                        return;
                    }
                }
            });
            return null;
        }
    }
}
