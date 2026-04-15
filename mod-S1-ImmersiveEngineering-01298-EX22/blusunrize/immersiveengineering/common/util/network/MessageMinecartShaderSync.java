// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.world.World;
import blusunrize.immersiveengineering.client.models.ModelShaderMinecart;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.client.Minecraft;
import net.minecraft.world.WorldServer;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageMinecartShaderSync implements IMessage
{
    int entityID;
    boolean request;
    ItemStack shader;
    
    public MessageMinecartShaderSync(final Entity entity, final Object o) {
        this.request = false;
        this.entityID = entity.func_145782_y();
        if (o instanceof CapabilityShader.ShaderWrapper) {
            this.shader = ((CapabilityShader.ShaderWrapper)o).getShaderItem();
        }
        else {
            this.request = true;
        }
    }
    
    public MessageMinecartShaderSync() {
        this.request = false;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.entityID = buf.readInt();
        if (!(this.request = buf.readBoolean())) {
            this.shader = ByteBufUtils.readItemStack(buf);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.entityID);
        buf.writeBoolean(this.request);
        if (!this.request) {
            ByteBufUtils.writeItemStack(buf, this.shader);
        }
    }
    
    public static class HandlerServer implements IMessageHandler<MessageMinecartShaderSync, IMessage>
    {
        public IMessage onMessage(final MessageMinecartShaderSync message, final MessageContext ctx) {
            final WorldServer world = ctx.getServerHandler().field_147369_b.func_71121_q();
            world.func_152344_a(() -> {
                final Entity entity = world.func_73045_a(message.entityID);
                if (entity != null && entity.hasCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null)) {
                    final CapabilityShader.ShaderWrapper handler = (CapabilityShader.ShaderWrapper)entity.getCapability((Capability)CapabilityShader.SHADER_CAPABILITY, (EnumFacing)null);
                    if (handler != null) {
                        ImmersiveEngineering.packetHandler.sendToDimension((IMessage)new MessageMinecartShaderSync(entity, handler), world.field_73011_w.getDimension());
                    }
                }
                return;
            });
            return null;
        }
    }
    
    public static class HandlerClient implements IMessageHandler<MessageMinecartShaderSync, IMessage>
    {
        public IMessage onMessage(final MessageMinecartShaderSync message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final World world = ImmersiveEngineering.proxy.getClientWorld();
                if (world != null) {
                    final Entity entity = world.func_73045_a(message.entityID);
                    if (entity instanceof EntityMinecart) {
                        ModelShaderMinecart.shadedCarts.put(message.entityID, message.shader);
                    }
                }
                return;
            });
            return null;
        }
    }
}
