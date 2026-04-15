// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.network;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import vazkii.botania.common.item.ModItems;
import baubles.api.BaublesApi;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketDodge implements IMessage
{
    public void fromBytes(final ByteBuf buf) {
    }
    
    public void toBytes(final ByteBuf buf) {
    }
    
    public static class Handler implements IMessageHandler<PacketDodge, IMessage>
    {
        public IMessage onMessage(final PacketDodge message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.field_71133_b.func_152344_a(() -> {
                player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.dash, SoundCategory.PLAYERS, 1.0f, 1.0f);
                final IItemHandler baublesInv = (IItemHandler)BaublesApi.getBaublesHandler((EntityPlayer)player);
                final int slot = BaublesApi.isBaubleEquipped((EntityPlayer)player, ModItems.dodgeRing);
                if (slot < 0) {
                    ctx.getServerHandler().func_194028_b((ITextComponent)new TextComponentTranslation("botaniamisc.invalidDodge", new Object[0]));
                    return;
                }
                else {
                    final ItemStack ringStack = baublesInv.getStackInSlot(slot);
                    player.func_71020_j(0.3f);
                    ItemNBTHelper.setInt(ringStack, "dodgeCooldown", 20);
                    return;
                }
            });
            return null;
        }
    }
}
