// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.Entity;
import net.minecraft.client.multiplayer.WorldClient;
import thaumcraft.client.fx.FXDispatcher;
import java.awt.Color;
import thaumcraft.api.aspects.Aspect;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketAvatarZapFx implements IMessage
{
    protected int source;
    protected int target;
    
    public PacketAvatarZapFx() {
        this.source = 0;
        this.target = 0;
    }
    
    public PacketAvatarZapFx(final int source, final int target) {
        this.source = source;
        this.target = target;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.source = buf.readInt();
        this.target = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.source);
        buf.writeInt(this.target);
    }
    
    public static class Handler implements IMessageHandler<PacketAvatarZapFx, IMessage>
    {
        public IMessage onMessage(final PacketAvatarZapFx message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        private void handle(final PacketAvatarZapFx message, final MessageContext ctx) {
            final WorldClient world = FMLClientHandler.instance().getClient().field_71441_e;
            final Entity sourceEntity = world.func_73045_a(message.source);
            final Entity targetEntity = world.func_73045_a(message.target);
            final Color color = new Color(Aspect.FLUX.getColor());
            final float r = color.getRed() / 255.0f;
            final float g = color.getGreen() / 255.0f;
            final float b = color.getBlue() / 255.0f;
            if (sourceEntity != null && targetEntity != null) {
                FXDispatcher.INSTANCE.arcBolt(sourceEntity.field_70165_t, sourceEntity.field_70163_u + sourceEntity.func_70047_e(), sourceEntity.field_70161_v, targetEntity.field_70165_t, targetEntity.field_70163_u + targetEntity.func_70047_e(), targetEntity.field_70161_v, r, g, b, 0.6f);
            }
        }
    }
}
