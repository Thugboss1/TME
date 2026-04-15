// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.network.packet;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import thelm.packagedauto.network.PacketHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.multiplayer.WorldClient;
import thelm.packagedauto.tile.TileBase;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.ISelfHandleMessage;

public class PacketSyncEnergy implements ISelfHandleMessage<IMessage>
{
    private long pos;
    private int energy;
    
    public PacketSyncEnergy() {
    }
    
    public PacketSyncEnergy(final BlockPos pos, final int energy) {
        this.pos = pos.func_177986_g();
        this.energy = energy;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong(this.pos);
        buf.writeInt(this.energy);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = buf.readLong();
        this.energy = buf.readInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public IMessage onMessage(final MessageContext ctx) {
        Minecraft.func_71410_x().func_152344_a(() -> {
            final WorldClient world = Minecraft.func_71410_x().field_71441_e;
            final BlockPos pos = BlockPos.func_177969_a(this.pos);
            if (world.func_175667_e(pos)) {
                final TileEntity te = world.func_175625_s(pos);
                if (te instanceof TileBase) {
                    ((TileBase)te).getEnergyStorage().setEnergyStored(this.energy);
                }
            }
            return;
        });
        return null;
    }
    
    public static void syncEnergy(final BlockPos pos, final int energy, final int dimension, final double range) {
        PacketHandler.INSTANCE.sendToAllAround((IMessage)new PacketSyncEnergy(pos, energy), new NetworkRegistry.TargetPoint(dimension, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, range));
    }
}
