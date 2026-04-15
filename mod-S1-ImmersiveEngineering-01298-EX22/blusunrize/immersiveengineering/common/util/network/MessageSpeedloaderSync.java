// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.network;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.IEContent;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import blusunrize.immersiveengineering.common.util.IESounds;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageSpeedloaderSync implements IMessage
{
    int slot;
    EnumHand hand;
    
    public MessageSpeedloaderSync(final int slot, final EnumHand hand) {
        this.slot = slot;
        this.hand = hand;
    }
    
    public MessageSpeedloaderSync() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.slot = buf.readByte();
        this.hand = EnumHand.values()[buf.readByte()];
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte(this.slot);
        buf.writeByte(this.hand.ordinal());
    }
    
    public static class Handler implements IMessageHandler<MessageSpeedloaderSync, IMessage>
    {
        public IMessage onMessage(final MessageSpeedloaderSync message, final MessageContext ctx) {
            Minecraft.func_71410_x().func_152344_a(() -> {
                final EntityPlayer player = ImmersiveEngineering.proxy.getClientPlayer();
                if (player != null) {
                    if (player.func_184586_b(message.hand).func_77973_b() instanceof ItemRevolver) {
                        player.func_184185_a(IESounds.revolverReload, 1.0f, 1.0f);
                        ItemNBTHelper.setInt(player.func_184586_b(message.hand), "reload", 60);
                    }
                    player.field_71071_by.func_70299_a(message.slot, new ItemStack((Item)IEContent.itemSpeedloader));
                }
                return;
            });
            return null;
        }
    }
}
