// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.brandonscore.client.particle.BCParticle;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.render.effect.ExplosionFX;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketExplosionFX implements IMessage
{
    private BlockPos pos;
    private int radius;
    private boolean update;
    
    public PacketExplosionFX() {
    }
    
    public PacketExplosionFX(final BlockPos pos, final int radius, final boolean update) {
        this.pos = pos;
        this.radius = radius;
        this.update = update;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.pos.func_177958_n());
        buf.writeInt(this.pos.func_177956_o());
        buf.writeInt(this.pos.func_177952_p());
        buf.writeShort(this.radius);
        buf.writeBoolean(this.update);
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.radius = buf.readShort();
        this.update = buf.readBoolean();
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketExplosionFX, IMessage>
    {
        public IMessage handleMessage(final PacketExplosionFX message, final MessageContext ctx) {
            this.spawnFX(message, ctx);
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        public void spawnFX(final PacketExplosionFX message, final MessageContext ctx) {
            if (message.update) {
                FMLClientHandler.instance().reloadRenderers();
            }
            else {
                final ExplosionFX explosionFX = new ExplosionFX(BrandonsCore.proxy.getClientWorld(), Vec3D.getCenter(message.pos), message.radius);
                BCEffectHandler.spawnGLParticle(ExplosionFX.FX_HANDLER, (BCParticle)explosionFX);
            }
        }
    }
}
