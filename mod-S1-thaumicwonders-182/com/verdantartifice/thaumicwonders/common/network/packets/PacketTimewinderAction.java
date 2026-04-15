// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import com.verdantartifice.thaumicwonders.common.network.PacketHandler;
import thaumcraft.api.aura.AuraHelper;
import javax.annotation.Nullable;
import com.verdantartifice.thaumicwonders.common.items.misc.ItemTimewinder;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.EntityLivingBase;
import thaumcraft.api.items.RechargeHelper;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketTimewinderAction implements IMessage
{
    private int targetPhase;
    
    public PacketTimewinderAction() {
        this.targetPhase = -1;
    }
    
    public PacketTimewinderAction(final int targetPhase) {
        this.targetPhase = targetPhase;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.targetPhase = buf.readInt();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.targetPhase);
    }
    
    public static class Handler implements IMessageHandler<PacketTimewinderAction, IMessage>
    {
        public IMessage onMessage(final PacketTimewinderAction message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        private void handle(final PacketTimewinderAction message, final MessageContext ctx) {
            final EntityPlayerMP entityPlayer = ctx.getServerHandler().field_147369_b;
            final ItemStack timewinderStack = this.getTimewinderStack(entityPlayer);
            final World world = entityPlayer.func_130014_f_();
            final long currentTime = world.func_72820_D();
            final long dayStart = currentTime - currentTime % 24000L;
            if (timewinderStack == null) {
                return;
            }
            if (RechargeHelper.consumeCharge(timewinderStack, (EntityLivingBase)entityPlayer, 25)) {
                if (message.targetPhase >= 0 && message.targetPhase <= 7) {
                    final int currentMoonPhase = (int)(currentTime / 24000L % 8L + 8L) % 8;
                    int daysToAdvance;
                    if (message.targetPhase != currentMoonPhase) {
                        daysToAdvance = (message.targetPhase - currentMoonPhase + 8) % 8;
                    }
                    else if (currentTime % 24000L <= 13500L) {
                        daysToAdvance = 0;
                    }
                    else {
                        daysToAdvance = 8;
                    }
                    final long targetTime = dayStart + daysToAdvance * 24000L + 13500L;
                    this.doTimeJump(timewinderStack, world, entityPlayer, targetTime);
                }
                else if (message.targetPhase == 8) {
                    this.doTimeJump(timewinderStack, world, entityPlayer, dayStart + 24000L);
                }
            }
        }
        
        @Nullable
        private ItemStack getTimewinderStack(final EntityPlayerMP entityPlayer) {
            ItemStack stack = entityPlayer.func_184614_ca();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemTimewinder) {
                return stack;
            }
            stack = entityPlayer.func_184592_cb();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ItemTimewinder) {
                return stack;
            }
            return null;
        }
        
        private void doTimeJump(final ItemStack stack, final World world, final EntityPlayerMP entityPlayer, final long targetTime) {
            entityPlayer.func_184811_cZ().func_185145_a(stack.func_77973_b(), 1200);
            world.func_72877_b(targetTime);
            AuraHelper.polluteAura(world, entityPlayer.func_180425_c(), 10.0f, true);
            PacketHandler.INSTANCE.sendToAll((IMessage)new PacketLocalizedMessage("event.timewinder.used"));
        }
    }
}
