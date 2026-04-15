// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.arl.network.message.MessageDropIn;
import vazkii.arl.network.NetworkHandler;
import org.lwjgl.input.Mouse;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Slot;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.GuiScreenEvent;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import vazkii.arl.interf.IDropInItem;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "autoreglib")
public final class DropInHandler
{
    public static void register() {
        CapabilityManager.INSTANCE.register((Class)IDropInItem.class, (Capability.IStorage)CapabilityFactory.INSTANCE, (Callable)CapabilityFactory.INSTANCE);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onDrawScreen(final GuiScreenEvent.DrawScreenEvent.Post event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final GuiScreen gui = mc.field_71462_r;
        if (gui instanceof GuiContainer) {
            final GuiContainer container = (GuiContainer)gui;
            final ItemStack held = mc.field_71439_g.field_71071_by.func_70445_o();
            if (!held.func_190926_b()) {
                final Slot under = container.getSlotUnderMouse();
                for (final Slot s : container.field_147002_h.field_75151_b) {
                    final ItemStack stack = s.func_75211_c();
                    final IDropInItem dropin = getDropInHandler(stack);
                    if (dropin != null) {
                        if (s == under) {
                            final int x = event.getMouseX();
                            final int y = event.getMouseY();
                            RenderHelper.renderTooltip(x, y, dropin.getDropInTooltip(stack));
                        }
                        else {
                            final int x = container.getGuiLeft() + s.field_75223_e;
                            final int y = container.getGuiTop() + s.field_75221_f;
                            GlStateManager.func_179097_i();
                            mc.field_71466_p.func_175063_a("+", (float)(x + 10), (float)(y + 8), 16776960);
                            GlStateManager.func_179126_j();
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void onRightClick(final GuiScreenEvent.MouseInputEvent.Pre event) {
        final Minecraft mc = Minecraft.func_71410_x();
        final GuiScreen gui = mc.field_71462_r;
        if (gui instanceof GuiContainer && Mouse.getEventButton() == 1) {
            final GuiContainer container = (GuiContainer)gui;
            final Slot under = container.getSlotUnderMouse();
            final ItemStack held = mc.field_71439_g.field_71071_by.func_70445_o();
            if (under != null && !held.func_190926_b()) {
                final ItemStack stack = under.func_75211_c();
                final IDropInItem dropin = getDropInHandler(stack);
                if (dropin != null) {
                    NetworkHandler.INSTANCE.sendToServer((IMessage)new MessageDropIn(under.getSlotIndex(), held));
                    event.setCanceled(true);
                }
            }
        }
    }
    
    public static void executeDropIn(final EntityPlayer player, final int slot, final ItemStack stack) {
        final Container container = player.field_71070_bA;
        final Slot slotObj = container.field_75151_b.get(slot);
        final ItemStack target = slotObj.func_75211_c();
        final IDropInItem dropin = getDropInHandler(target);
        if (dropin != null && dropin.canDropItemIn(player, target, stack)) {
            ItemStack held = player.field_71071_by.func_70445_o();
            if (player.func_184812_l_() && !stack.func_190926_b()) {
                held = stack;
            }
            final ItemStack result = dropin.dropItemIn(player, target, held);
            slotObj.func_75215_d(result);
            player.field_71071_by.func_70437_b(ItemStack.field_190927_a);
            if (player instanceof EntityPlayerMP) {
                ((EntityPlayerMP)player).field_71137_h = false;
                ((EntityPlayerMP)player).func_71113_k();
            }
        }
    }
    
    public static IDropInItem getDropInHandler(final ItemStack stack) {
        if (stack.hasCapability((Capability)IDropInItem.DROP_IN_CAPABILITY, (EnumFacing)null)) {
            final IDropInItem item = (IDropInItem)stack.getCapability((Capability)IDropInItem.DROP_IN_CAPABILITY, (EnumFacing)null);
            if (item != null) {
                return item;
            }
        }
        if (stack.func_77973_b() instanceof IDropInItem) {
            return (IDropInItem)stack.func_77973_b();
        }
        return null;
    }
    
    private static class CapabilityFactory implements Capability.IStorage<IDropInItem>, Callable<IDropInItem>
    {
        private static CapabilityFactory INSTANCE;
        
        public NBTBase writeNBT(final Capability<IDropInItem> capability, final IDropInItem instance, final EnumFacing side) {
            return null;
        }
        
        public void readNBT(final Capability<IDropInItem> capability, final IDropInItem instance, final EnumFacing side, final NBTBase nbt) {
        }
        
        public IDropInItem call() {
            return new DefaultImpl();
        }
        
        static {
            CapabilityFactory.INSTANCE = new CapabilityFactory();
        }
        
        private static class DefaultImpl implements IDropInItem
        {
            @Override
            public boolean canDropItemIn(final EntityPlayer player, final ItemStack stack, final ItemStack incoming) {
                return false;
            }
            
            @Override
            public ItemStack dropItemIn(final EntityPlayer player, final ItemStack stack, final ItemStack incoming) {
                return incoming;
            }
        }
    }
}
