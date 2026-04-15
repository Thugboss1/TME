// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.network;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.common.item.equipment.bauble.ItemTravelBelt;
import vazkii.botania.common.item.equipment.bauble.CloudPendantShim;
import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaublesApi;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketJump implements IMessage
{
    public void fromBytes(final ByteBuf buf) {
    }
    
    public void toBytes(final ByteBuf buf) {
    }
    
    public static class Handler implements IMessageHandler<PacketJump, IMessage>
    {
        public IMessage onMessage(final PacketJump message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.field_71133_b.func_152344_a(() -> {
                final IItemHandler baublesInv = (IItemHandler)BaublesApi.getBaublesHandler((EntityPlayer)player);
                final ItemStack amuletStack = baublesInv.getStackInSlot(0);
                if (!amuletStack.func_190926_b() && amuletStack.func_77973_b() instanceof CloudPendantShim) {
                    player.func_71020_j(0.3f);
                    player.field_70143_R = 0.0f;
                    final ItemStack belt = BaublesApi.getBaublesHandler((EntityPlayer)player).getStackInSlot(3);
                    if (!belt.func_190926_b() && belt.func_77973_b() instanceof ItemTravelBelt) {
                        player.field_70143_R = -((ItemTravelBelt)belt.func_77973_b()).fallBuffer * ((CloudPendantShim)amuletStack.func_77973_b()).getMaxAllowedJumps();
                    }
                }
                return;
            });
            return null;
        }
    }
}
