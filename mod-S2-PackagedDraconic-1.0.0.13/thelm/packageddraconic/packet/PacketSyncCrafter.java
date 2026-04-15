// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.packet;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import thelm.packageddraconic.network.PacketHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import thelm.packageddraconic.tile.TileFusionCrafter;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.ISelfHandleMessage;

public class PacketSyncCrafter implements ISelfHandleMessage<IMessage>
{
    private long pos;
    private short progress;
    
    public PacketSyncCrafter() {
    }
    
    public PacketSyncCrafter(final TileFusionCrafter tile) {
        this.pos = tile.func_174877_v().func_177986_g();
        this.progress = tile.progress;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = buf.readLong();
        this.progress = buf.readShort();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.pos);
        buf.writeShort((int)this.progress);
    }
    
    @SideOnly(Side.CLIENT)
    public IMessage onMessage(final MessageContext ctx) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            final WorldClient world = Minecraft.func_71410_x().field_71441_e;
            final BlockPos pos = BlockPos.func_177969_a(this.pos);
            if (world.func_175667_e(pos)) {
                final TileEntity te = world.func_175625_s(pos);
                if (te instanceof TileFusionCrafter) {
                    ((TileFusionCrafter)te).progress = this.progress;
                }
            }
            return;
        });
        return null;
    }
    
    public static void sync(final TileFusionCrafter tile) {
        final double x = tile.func_174877_v().func_177958_n() + 0.5;
        final double y = tile.func_174877_v().func_177956_o() + 0.5;
        final double z = tile.func_174877_v().func_177952_p() + 0.5;
        PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketSyncCrafter(tile), new NetworkRegistry.TargetPoint(tile.func_145831_w().field_73011_w.getDimension(), x, y, z, 32.0));
    }
}
