// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraft.item.ItemStack;
import java.util.LinkedList;

public class ItemCaptureHandler
{
    static ItemCaptureHandler INSTANCE;
    static ThreadLocal<LinkedList<ItemStack>> capturing;
    
    public static void startCapturing() {
        if (ItemCaptureHandler.capturing.get() != null) {
            throw new IllegalStateException();
        }
        ItemCaptureHandler.capturing.set(new LinkedList<ItemStack>());
    }
    
    public static LinkedList<ItemStack> stopCapturing() {
        final LinkedList<ItemStack> list = ItemCaptureHandler.capturing.get();
        if (list == null) {
            throw new IllegalStateException();
        }
        ItemCaptureHandler.capturing.set(null);
        return list;
    }
    
    @SubscribeEvent
    public void onItemJoin(final EntityJoinWorldEvent event) {
        final LinkedList<ItemStack> list = ItemCaptureHandler.capturing.get();
        if (list == null) {
            return;
        }
        final Entity entity = event.getEntity();
        if (entity instanceof EntityItem) {
            final ItemStack stack = ((EntityItem)entity).func_92059_d();
            list.add(stack);
            event.setCanceled(true);
        }
    }
    
    static {
        ItemCaptureHandler.INSTANCE = new ItemCaptureHandler();
        ItemCaptureHandler.capturing = new ThreadLocal<LinkedList<ItemStack>>();
        MinecraftForge.EVENT_BUS.register((Object)ItemCaptureHandler.INSTANCE);
    }
}
