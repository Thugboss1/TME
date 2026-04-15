// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.client.EffectType;
import appeng.core.AppEng;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import net.minecraft.util.math.BlockPos;
import java.io.IOException;
import appeng.util.item.AEItemStack;
import io.netty.buffer.ByteBuf;
import appeng.api.storage.data.IAEItemStack;
import appeng.core.sync.AppEngPacket;

public class PacketAssemblerAnimation extends AppEngPacket
{
    private final int x;
    private final int y;
    private final int z;
    public final byte rate;
    public final IAEItemStack is;
    
    public PacketAssemblerAnimation(final ByteBuf stream) throws IOException {
        this.x = stream.readInt();
        this.y = stream.readInt();
        this.z = stream.readInt();
        this.rate = stream.readByte();
        this.is = AEItemStack.fromPacket(stream);
    }
    
    public PacketAssemblerAnimation(final BlockPos pos, final byte rate, final IAEItemStack is) throws IOException {
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeInt(this.x = pos.func_177958_n());
        data.writeInt(this.y = pos.func_177956_o());
        data.writeInt(this.z = pos.func_177952_p());
        data.writeByte((int)(this.rate = rate));
        is.writeToPacket(data);
        this.is = is;
        this.configureWrite(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        final double d0 = 0.5;
        final double d2 = 0.5;
        final double d3 = 0.5;
        AppEng.proxy.spawnEffect(EffectType.Assembler, player.func_130014_f_(), this.x + 0.5, this.y + 0.5, this.z + 0.5, this);
    }
}
