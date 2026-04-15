// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.client.Minecraft;
import java.util.Collection;
import net.minecraft.entity.item.EntityItem;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.ApiUtils;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageShaderManual implements IMessage
{
    MessageType key;
    String[] args;
    
    public MessageShaderManual(final MessageType key, final String... args) {
        this.key = key;
        this.args = args;
    }
    
    public MessageShaderManual() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.key = MessageType.values()[buf.readInt()];
        final int l = buf.readInt();
        this.args = new String[l];
        for (int i = 0; i < l; ++i) {
            this.args[i] = ByteBufUtils.readUTF8String(buf);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.key.ordinal());
        if (this.args != null) {
            buf.writeInt(this.args.length);
            for (final String s : this.args) {
                ByteBufUtils.writeUTF8String(buf, s);
            }
        }
        else {
            buf.writeInt(0);
        }
    }
    
    public enum MessageType
    {
        SYNC, 
        UNLOCK, 
        SPAWN;
    }
    
    public static class HandlerServer implements IMessageHandler<MessageShaderManual, IMessage>
    {
        public IMessage onMessage(final MessageShaderManual message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            final String playerName = player.func_70005_c_();
            player.func_71121_q().func_152344_a(() -> {
                if (message.key == MessageType.SYNC) {
                    final List received = ShaderRegistry.receivedShaders.get((Object)playerName);
                    final String[] ss = (String[])received.toArray(new String[0]);
                    ImmersiveEngineering.packetHandler.sendTo((IMessage)new MessageShaderManual(MessageType.SYNC, ss), player);
                }
                else if (message.key == MessageType.UNLOCK && message.args.length > 0) {
                    ShaderRegistry.receivedShaders.put((Object)playerName, (Object)message.args[0]);
                }
                else if (message.key == MessageType.SPAWN && message.args.length > 0) {
                    final IngredientStack cost = ShaderRegistry.shaderRegistry.get(message.args[0]).replicationCost;
                    if (player.field_71075_bZ.field_75098_d || ApiUtils.consumePlayerIngredientAndConfirm((EntityPlayer)player, cost)) {
                        final ItemStack shaderStack = new ItemStack(ShaderRegistry.itemShader);
                        ItemNBTHelper.setString(shaderStack, "shader_name", message.args[0]);
                        final EntityItem entityitem = player.func_71019_a(shaderStack, false);
                        if (entityitem != null) {
                            entityitem.func_174868_q();
                            entityitem.func_145797_a(player.func_70005_c_());
                        }
                    }
                }
                return;
            });
            return null;
        }
    }
    
    public static class HandlerClient implements IMessageHandler<MessageShaderManual, IMessage>
    {
        public IMessage onMessage(final MessageShaderManual message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                if (message.key == MessageType.SYNC) {
                    final EntityPlayer player = ImmersiveEngineering.proxy.getClientPlayer();
                    if (player != null) {
                        final String name = player.func_70005_c_();
                        final String[] args = message.args;
                        int i = 0;
                        for (int length = args.length; i < length; ++i) {
                            final String shader = args[i];
                            if (shader != null) {
                                ShaderRegistry.receivedShaders.put((Object)name, (Object)shader);
                            }
                        }
                    }
                }
                return;
            });
            return null;
        }
    }
}
