// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.network;

import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.routing.TileFilteredRoutingNode;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class ItemRouterButtonPacketProcessor implements IMessage, IMessageHandler<ItemRouterButtonPacketProcessor, IMessage>
{
    private int buttonPress;
    private int dimension;
    private BlockPos pos;
    
    public ItemRouterButtonPacketProcessor() {
    }
    
    public ItemRouterButtonPacketProcessor(final int buttonPress, final BlockPos pos, final World world) {
        this.buttonPress = buttonPress;
        this.pos = pos;
        this.dimension = world.field_73011_w.getDimension();
    }
    
    public void fromBytes(final ByteBuf buffer) {
        final PacketBuffer buff = new PacketBuffer(buffer);
        this.dimension = buff.readInt();
        this.pos = buff.func_179259_c();
        this.buttonPress = buff.readInt();
    }
    
    public void toBytes(final ByteBuf buffer) {
        final PacketBuffer buff = new PacketBuffer(buffer);
        buff.writeInt(this.dimension);
        buff.func_179255_a(this.pos);
        buff.writeInt(this.buttonPress);
    }
    
    public IMessage onMessage(final ItemRouterButtonPacketProcessor message, final MessageContext ctx) {
        if (ctx.side == Side.SERVER) {
            message.onMessageFromClient();
        }
        return null;
    }
    
    public void onMessageFromClient() {
        final World world = (World)DimensionManager.getWorld(this.dimension);
        if (world != null) {
            if (!world.func_175667_e(this.pos)) {
                return;
            }
            final TileEntity tile = world.func_175625_s(this.pos);
            if (tile instanceof TileFilteredRoutingNode) {
                if (this.buttonPress >= 6) {
                    if (this.buttonPress == 6) {
                        ((TileFilteredRoutingNode)tile).incrementCurrentPriotiryToMaximum(9);
                    }
                    else if (this.buttonPress == 7) {
                        ((TileFilteredRoutingNode)tile).decrementCurrentPriority();
                    }
                }
                else {
                    ((TileFilteredRoutingNode)tile).swapFilters(this.buttonPress);
                }
            }
        }
    }
}
