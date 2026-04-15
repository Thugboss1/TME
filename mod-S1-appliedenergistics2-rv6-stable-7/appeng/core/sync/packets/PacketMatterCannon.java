// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import appeng.client.render.effects.MatterCannonFX;
import net.minecraft.init.Items;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.core.sync.AppEngPacket;

public class PacketMatterCannon extends AppEngPacket
{
    private final double x;
    private final double y;
    private final double z;
    private final double dx;
    private final double dy;
    private final double dz;
    private final byte len;
    
    public PacketMatterCannon(final ByteBuf stream) {
        this.x = stream.readFloat();
        this.y = stream.readFloat();
        this.z = stream.readFloat();
        this.dx = stream.readFloat();
        this.dy = stream.readFloat();
        this.dz = stream.readFloat();
        this.len = stream.readByte();
    }
    
    public PacketMatterCannon(final double x, final double y, final double z, final float dx, final float dy, final float dz, final byte len) {
        final float dl = dx * dx + dy * dy + dz * dz;
        final float dlz = (float)Math.sqrt(dl);
        this.x = x;
        this.y = y;
        this.z = z;
        this.dx = dx / dlz;
        this.dy = dy / dlz;
        this.dz = dz / dlz;
        this.len = len;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeFloat((float)x);
        data.writeFloat((float)y);
        data.writeFloat((float)z);
        data.writeFloat((float)this.dx);
        data.writeFloat((float)this.dy);
        data.writeFloat((float)this.dz);
        data.writeByte((int)len);
        this.configureWrite(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        try {
            final World world = (World)FMLClientHandler.instance().getClient().field_71441_e;
            for (int a = 1; a < this.len; ++a) {
                final MatterCannonFX fx = new MatterCannonFX(world, this.x + this.dx * a, this.y + this.dy * a, this.z + this.dz * a, Items.field_151045_i);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
            }
        }
        catch (final Exception ex) {}
    }
}
