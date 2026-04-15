// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.network;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.client.key.IKeybindable;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import WayofTime.bloodmagic.client.key.KeyBindings;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class KeyProcessor implements IMessage, IMessageHandler<KeyProcessor, IMessage>
{
    public int keyId;
    public boolean showInChat;
    
    public KeyProcessor() {
    }
    
    public KeyProcessor(final KeyBindings key, final boolean showInChat) {
        this.keyId = key.ordinal();
        this.showInChat = showInChat;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.keyId = buf.readInt();
        this.showInChat = buf.readBoolean();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.keyId);
        buf.writeBoolean(this.showInChat);
    }
    
    public IMessage onMessage(final KeyProcessor msg, final MessageContext ctx) {
        final EntityPlayer entityPlayer = (EntityPlayer)ctx.getServerHandler().field_147369_b;
        if (entityPlayer != null) {
            final ItemStack heldStack = entityPlayer.func_184614_ca();
            if (heldStack.func_77973_b() instanceof IKeybindable) {
                if (msg.keyId < 0 || msg.keyId >= KeyBindings.values().length) {
                    return null;
                }
                final KeyBindings key = KeyBindings.values()[msg.keyId];
                ((IKeybindable)heldStack.func_77973_b()).onKeyPressed(heldStack, entityPlayer, key, msg.showInChat);
            }
        }
        return null;
    }
}
