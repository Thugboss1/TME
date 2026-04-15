// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.Minecraft;
import appeng.client.render.effects.LightningFX;
import appeng.core.AppEng;
import appeng.core.AEConfig;
import appeng.util.Platform;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import io.netty.buffer.Unpooled;
import io.netty.buffer.ByteBuf;
import appeng.core.sync.AppEngPacket;

public class PacketLightning extends AppEngPacket
{
    private final double x;
    private final double y;
    private final double z;
    
    public PacketLightning(final ByteBuf stream) {
        this.x = stream.readFloat();
        this.y = stream.readFloat();
        this.z = stream.readFloat();
    }
    
    public PacketLightning(final double x, final double y, final double z) {
        this.x = x;
        this.y = y;
        this.z = z;
        final ByteBuf data = Unpooled.buffer();
        data.writeInt(this.getPacketID());
        data.writeFloat((float)x);
        data.writeFloat((float)y);
        data.writeFloat((float)z);
        this.configureWrite(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        try {
            if (Platform.isClient() && AEConfig.instance().isEnableEffects()) {
                final LightningFX fx = new LightningFX(AppEng.proxy.getWorld(), this.x, this.y, this.z, 0.0, 0.0, 0.0);
                Minecraft.func_71410_x().field_71452_i.func_78873_a((Particle)fx);
            }
        }
        catch (final Exception ex) {}
    }
}
