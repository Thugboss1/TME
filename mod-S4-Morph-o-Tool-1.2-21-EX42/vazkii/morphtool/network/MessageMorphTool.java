// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool.network;

import net.minecraft.entity.player.EntityPlayer;
import vazkii.morphtool.MorphingHandler;
import net.minecraft.util.EnumHand;
import vazkii.morphtool.ConfigHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.item.ItemStack;
import vazkii.arl.network.NetworkMessage;

public class MessageMorphTool extends NetworkMessage
{
    public ItemStack stack;
    public int slot;
    
    public MessageMorphTool() {
    }
    
    public MessageMorphTool(final ItemStack stack, final int slot) {
        this.stack = stack;
        this.slot = slot;
    }
    
    public IMessage handleMessage(final MessageContext context) {
        final EntityPlayer player = (EntityPlayer)context.getServerHandler().field_147369_b;
        final ItemStack mainHandItem = player.func_184586_b(ConfigHandler.invertHandShift ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND);
        if (MorphingHandler.isMorphTool(mainHandItem) && this.stack != mainHandItem && !ItemStack.func_179545_c(this.stack, mainHandItem)) {
            player.field_71071_by.func_70299_a(ConfigHandler.invertHandShift ? (player.field_71071_by.func_70302_i_() - 1) : this.slot, this.stack);
        }
        return null;
    }
}
