// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.network.message;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.arl.util.DropInHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.item.ItemStack;
import vazkii.arl.network.NetworkMessage;

public class MessageDropIn extends NetworkMessage<MessageDropIn>
{
    public int slot;
    public ItemStack stack;
    
    public MessageDropIn() {
        this.stack = ItemStack.field_190927_a;
    }
    
    public MessageDropIn(final int slot) {
        this.stack = ItemStack.field_190927_a;
        this.slot = slot;
    }
    
    public MessageDropIn(final int slot, final ItemStack stack) {
        this(slot);
        this.stack = stack;
    }
    
    @Override
    public IMessage handleMessage(final MessageContext context) {
        final EntityPlayerMP player = context.getServerHandler().field_147369_b;
        player.field_71133_b.func_152344_a(() -> DropInHandler.executeDropIn((EntityPlayer)player, this.slot, this.stack));
        return null;
    }
}
