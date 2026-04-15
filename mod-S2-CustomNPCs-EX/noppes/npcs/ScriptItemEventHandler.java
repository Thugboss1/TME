// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import noppes.npcs.items.ItemScripted;
import net.minecraft.entity.item.EntityItem;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;

public class ScriptItemEventHandler
{
    @SubscribeEvent
    public void invoke(final EntityJoinWorldEvent event) {
        if (event.getWorld().field_72995_K || !(event.getEntity() instanceof EntityItem)) {
            return;
        }
        final EntityItem entity = (EntityItem)event.getEntity();
        final ItemStack stack = entity.func_92059_d();
        if (!stack.func_190926_b() && stack.func_77973_b() == CustomItems.scripted_item && EventHooks.onScriptItemSpawn(ItemScripted.GetWrapper(stack), entity)) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void invoke(final ItemTossEvent event) {
        if (event.getPlayer().field_70170_p.field_72995_K) {
            return;
        }
        final EntityItem entity = event.getEntityItem();
        final ItemStack stack = entity.func_92059_d();
        if (!stack.func_190926_b() && stack.func_77973_b() == CustomItems.scripted_item && EventHooks.onScriptItemTossed(ItemScripted.GetWrapper(stack), event.getPlayer(), entity)) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void invoke(final EntityItemPickupEvent event) {
        if (event.getEntityPlayer().field_70170_p.field_72995_K) {
            return;
        }
        final EntityItem entity = event.getItem();
        final ItemStack stack = entity.func_92059_d();
        if (!stack.func_190926_b() && stack.func_77973_b() == CustomItems.scripted_item) {
            EventHooks.onScriptItemPickedUp(ItemScripted.GetWrapper(stack), event.getEntityPlayer(), entity);
        }
    }
}
