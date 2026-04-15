// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.rwtema.extrautils2.network.XUPacketBase;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.network.NetworkHandler;
import com.rwtema.extrautils2.network.XUPacketClientToServer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public interface ILeftClickHandler
{
    boolean leftClick(final World p0, final EntityPlayer p1, final ItemStack p2);
    
    @NetworkHandler.XUPacket
    public static class PacketSendLeftClick extends XUPacketClientToServer
    {
        private ItemStack stack;
        private EntityPlayer player;
        
        public PacketSendLeftClick() {
            this.stack = StackHelper.empty();
        }
        
        public PacketSendLeftClick(final ItemStack stack) {
            this.stack = StackHelper.empty();
            this.stack = stack;
        }
        
        @SubscribeEvent
        public static void handleLeftBlock(final PlayerInteractEvent.LeftClickBlock event) {
            final ItemStack stack = event.getItemStack();
            if (StackHelper.isNonNull(stack) && stack.func_77973_b() instanceof ILeftClickHandler) {
                final ILeftClickHandler leftClickHandler = (ILeftClickHandler)stack.func_77973_b();
                if (leftClickHandler.leftClick(event.getWorld(), event.getEntityPlayer(), event.getItemStack())) {
                    event.setCanceled(true);
                    if (event.getWorld().field_72995_K) {
                        NetworkHandler.sendPacketToServer(new PacketSendLeftClick(stack));
                    }
                }
            }
        }
        
        @SubscribeEvent
        public static void handleLeftEmpty(final PlayerInteractEvent.LeftClickEmpty event) {
            final ItemStack stack = event.getItemStack();
            if (StackHelper.isNonNull(stack) && stack.func_77973_b() instanceof ILeftClickHandler) {
                final ILeftClickHandler leftClickHandler = (ILeftClickHandler)stack.func_77973_b();
                if (leftClickHandler.leftClick(event.getWorld(), event.getEntityPlayer(), event.getItemStack()) && event.getWorld().field_72995_K) {
                    NetworkHandler.sendPacketToServer(new PacketSendLeftClick(stack));
                }
            }
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeItemStack(this.stack);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.player = player;
            this.stack = this.readItemStack();
        }
        
        @Override
        public Runnable doStuffServer() {
            return () -> {
                final ItemStack heldItem = this.player.func_184586_b(EnumHand.MAIN_HAND);
                if (ItemStack.func_77989_b(heldItem, this.stack) && this.stack.func_77973_b() instanceof ILeftClickHandler) {
                    ((ILeftClickHandler)this.stack.func_77973_b()).leftClick(this.player.field_70170_p, this.player, this.stack);
                }
            };
        }
        
        static {
            MinecraftForge.EVENT_BUS.register((Object)PacketSendLeftClick.class);
        }
    }
}
