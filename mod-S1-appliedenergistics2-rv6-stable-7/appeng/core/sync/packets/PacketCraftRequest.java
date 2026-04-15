// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraft.tileentity.TileEntity;
import appeng.container.ContainerOpenContext;
import appeng.api.networking.crafting.ICraftingJob;
import java.util.concurrent.Future;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import appeng.core.AELog;
import appeng.container.implementations.ContainerCraftConfirm;
import appeng.util.Platform;
import appeng.core.sync.GuiBridge;
import appeng.api.networking.crafting.ICraftingCallback;
import appeng.api.networking.IGridCache;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.api.networking.security.IActionHost;
import appeng.container.implementations.ContainerCraftAmount;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.core.sync.AppEngPacket;

public class PacketCraftRequest extends AppEngPacket
{
    private final long amount;
    private final boolean heldShift;
    
    public PacketCraftRequest(final ByteBuf stream) {
        this.heldShift = stream.readBoolean();
        this.amount = stream.readLong();
    }
    
    public PacketCraftRequest(final int craftAmt, final boolean shift) {
        this.amount = craftAmt;
        this.heldShift = shift;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeBoolean(shift);
        data.writeLong(this.amount);
        this.configureWrite(data);
    }
    
    @Override
    public void serverPacketData(final INetworkInfo manager, final AppEngPacket packet, final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerCraftAmount) {
            final ContainerCraftAmount cca = (ContainerCraftAmount)player.field_71070_bA;
            final Object target = cca.getTarget();
            if (target instanceof IActionHost) {
                final IActionHost ah = (IActionHost)target;
                final IGridNode gn = ah.getActionableNode();
                if (gn == null) {
                    return;
                }
                final IGrid g = gn.getGrid();
                if (g == null || cca.getItemToCraft() == null) {
                    return;
                }
                cca.getItemToCraft().setStackSize(this.amount);
                Future<ICraftingJob> futureJob = null;
                try {
                    final ICraftingGrid cg = g.getCache(ICraftingGrid.class);
                    futureJob = cg.beginCraftingJob(cca.getWorld(), cca.getGrid(), cca.getActionSrc(), cca.getItemToCraft(), null);
                    final ContainerOpenContext context = cca.getOpenContext();
                    if (context != null) {
                        final TileEntity te = context.getTile();
                        Platform.openGUI(player, te, cca.getOpenContext().getSide(), GuiBridge.GUI_CRAFTING_CONFIRM);
                        if (player.field_71070_bA instanceof ContainerCraftConfirm) {
                            final ContainerCraftConfirm ccc = (ContainerCraftConfirm)player.field_71070_bA;
                            ccc.setAutoStart(this.heldShift);
                            ccc.setJob(futureJob);
                            cca.func_75142_b();
                        }
                    }
                }
                catch (final Throwable e) {
                    if (futureJob != null) {
                        futureJob.cancel(true);
                    }
                    AELog.debug(e);
                }
            }
        }
    }
}
