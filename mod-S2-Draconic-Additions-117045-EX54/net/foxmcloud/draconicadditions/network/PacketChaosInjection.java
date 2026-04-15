// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.network;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.brandon3055.draconicevolution.api.itemupgrade.UpgradeHelper;
import net.foxmcloud.draconicadditions.DAFeatures;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketChaosInjection implements IMessage
{
    public void toBytes(final ByteBuf buf) {
    }
    
    public void fromBytes(final ByteBuf buf) {
    }
    
    public static class Handler implements IMessageHandler<PacketChaosInjection, IMessage>
    {
        public IMessage onMessage(final PacketChaosInjection message, final MessageContext ctx) {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            player.func_71121_q().func_152344_a(() -> {
                final ItemStack chest = (ItemStack)player.field_71071_by.field_70460_b.get(2);
                if (chest.func_77973_b() == DAFeatures.chaoticChest) {
                    if (UpgradeHelper.getUpgradeLevel(chest, "attackDmg") > 0) {
                        final NBTTagCompound chestNBT = chest.func_77978_p();
                        if (chestNBT.func_74767_n("injecting")) {
                            player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.chaosInjection.stop", new Object[0]), true);
                            chestNBT.func_74757_a("injecting", false);
                        }
                        else {
                            player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.chaosInjection.start", new Object[0]), true);
                            chestNBT.func_74757_a("injecting", true);
                        }
                    }
                    else {
                        player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.chaosInjection.noupgrade", new Object[0]), true);
                    }
                }
                else {
                    player.func_146105_b((ITextComponent)new TextComponentTranslation("msg.da.chaosInjection.incompatible", new Object[0]), true);
                }
                return;
            });
            return null;
        }
    }
}
