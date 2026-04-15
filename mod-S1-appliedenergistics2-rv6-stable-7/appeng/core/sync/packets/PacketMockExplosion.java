// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import net.minecraft.util.EnumParticleTypes;
import appeng.core.AppEng;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.core.sync.AppEngPacket;

public class PacketMockExplosion extends AppEngPacket
{
    private final double x;
    private final double y;
    private final double z;
    
    public PacketMockExplosion(final ByteBuf stream) {
        this.x = stream.readDouble();
        this.y = stream.readDouble();
        this.z = stream.readDouble();
    }
    
    public PacketMockExplosion(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeDouble(x);
        data.writeDouble(y);
        data.writeDouble(z);
        this.configureWrite(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        final World world = AppEng.proxy.getWorld();
        world.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, this.x, this.y, this.z, 1.0, 0.0, 0.0, new int[0]);
    }
}
