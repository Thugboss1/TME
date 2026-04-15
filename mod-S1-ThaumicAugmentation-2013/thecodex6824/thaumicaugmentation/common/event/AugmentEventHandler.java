// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import java.util.Map;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import thecodex6824.thaumicaugmentation.common.network.PacketEntityCast;
import thecodex6824.thaumicaugmentation.api.TAItems;
import thecodex6824.thaumicaugmentation.api.event.CastEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.entity.player.EntityPlayerMP;
import thecodex6824.thaumicaugmentation.common.network.PacketBaubleChange;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thecodex6824.thaumicaugmentation.common.network.PacketAugmentableItemSync;
import thecodex6824.thaumicaugmentation.common.network.TANetwork;
import thecodex6824.thaumicaugmentation.api.event.AugmentEventHelper;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.augment.CapabilityAugmentableItem;
import thecodex6824.thaumicaugmentation.api.augment.IAugmentableItem;
import java.util.Collection;
import java.util.Collections;
import com.google.common.collect.Iterables;
import java.util.function.Function;
import thecodex6824.thaumicaugmentation.api.augment.AugmentAPI;
import net.minecraft.entity.EntityLivingBase;
import java.util.Set;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.entity.Entity;
import java.util.WeakHashMap;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public final class AugmentEventHandler
{
    private static WeakHashMap<Entity, ArrayList<ItemStack>> oldItems;
    private static Set<Entity> hasAugments;
    
    private AugmentEventHandler() {
    }
    
    public static void onEquipmentChange(final EntityLivingBase entity) {
        int totalIndex = 0;
        for (final Function<Entity, Iterable<ItemStack>> func : AugmentAPI.getAugmentableItemSources()) {
            final Iterable<ItemStack> stacks = func.apply((Entity)entity);
            if (!AugmentEventHandler.oldItems.containsKey(entity)) {
                AugmentEventHandler.oldItems.put((Entity)entity, new ArrayList<ItemStack>(Collections.nCopies(Iterables.size((Iterable)stacks), ItemStack.field_190927_a)));
            }
            else if (AugmentEventHandler.oldItems.get(entity).size() < totalIndex + Iterables.size((Iterable)stacks) + 1) {
                AugmentEventHandler.oldItems.get(entity).addAll(Collections.nCopies(Iterables.size((Iterable)stacks), ItemStack.field_190927_a));
            }
            int i = 0;
            for (final ItemStack current : stacks) {
                final ArrayList<ItemStack> oldList = AugmentEventHandler.oldItems.get(entity);
                final ItemStack old = (oldList != null && oldList.size() > i) ? oldList.get(i) : ItemStack.field_190927_a;
                if (!ItemStack.func_77989_b(current, old)) {
                    final IAugmentableItem oldCap = (IAugmentableItem)old.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                    if (oldCap != null) {
                        AugmentEventHelper.fireUnequipEvent(oldCap, (Entity)entity);
                    }
                    final IAugmentableItem currentCap = (IAugmentableItem)current.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                    if (currentCap != null) {
                        AugmentEventHelper.fireEquipEvent(currentCap, (Entity)entity);
                        AugmentEventHandler.hasAugments.add((Entity)entity);
                        if (!entity.func_130014_f_().field_72995_K) {
                            TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketAugmentableItemSync(entity.func_145782_y(), totalIndex, currentCap.getSyncNBT()), (Entity)entity);
                        }
                    }
                    if (oldList != null) {
                        oldList.set(i, current);
                    }
                }
                ++i;
                ++totalIndex;
            }
        }
        if (totalIndex == 0) {
            AugmentEventHandler.hasAugments.remove(entity);
        }
    }
    
    @SubscribeEvent
    public static void onEquipmentChangeEvent(final LivingEquipmentChangeEvent event) {
        onEquipmentChange(event.getEntityLiving());
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onJoinWorld(final EntityJoinWorldEvent event) {
        if (!event.getWorld().field_72995_K && event.getEntity() instanceof EntityPlayer) {
            onEquipmentChange((EntityLivingBase)event.getEntity());
            final PacketBaubleChange pkt = new PacketBaubleChange(event.getEntity().func_145782_y());
            TANetwork.INSTANCE.sendToAllTracking((IMessage)pkt, event.getEntity());
            if (event.getEntity() instanceof EntityPlayerMP) {
                TANetwork.INSTANCE.sendTo((IMessage)pkt, (EntityPlayerMP)event.getEntity());
            }
        }
    }
    
    @SubscribeEvent
    public static void onTick(final LivingEvent.LivingUpdateEvent event) {
        if (AugmentEventHandler.hasAugments.contains(event.getEntity())) {
            boolean cancel = false;
            int totalIndex = 0;
            for (final Function<Entity, Iterable<ItemStack>> func : AugmentAPI.getAugmentableItemSources()) {
                for (final ItemStack current : func.apply(event.getEntity())) {
                    final IAugmentableItem cap = (IAugmentableItem)current.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                    if (cap != null) {
                        cancel |= AugmentEventHelper.fireTickEvent(cap, event.getEntity());
                        AugmentEventHelper.handleSync(cap, event.getEntity(), totalIndex);
                    }
                    ++totalIndex;
                }
            }
            if (cancel) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void onHurt(final LivingHurtEvent event) {
        if (!event.getEntity().func_130014_f_().field_72995_K) {
            boolean cancel = false;
            for (final Function<Entity, Iterable<ItemStack>> func : AugmentAPI.getAugmentableItemSources()) {
                if (AugmentEventHandler.hasAugments.contains(event.getSource().func_76346_g())) {
                    for (final ItemStack stack : func.apply(event.getSource().func_76346_g())) {
                        final IAugmentableItem cap = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                        if (cap != null) {
                            cancel |= AugmentEventHelper.fireHurtEntityEvent(cap, event.getSource().func_76346_g(), event.getEntity());
                        }
                    }
                }
                if (AugmentEventHandler.hasAugments.contains(event.getEntity())) {
                    for (final ItemStack stack : func.apply(event.getEntity())) {
                        final IAugmentableItem cap = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                        if (cap != null) {
                            cancel |= AugmentEventHelper.fireHurtByEntityEvent(cap, event.getEntity(), event.getSource().func_76346_g());
                        }
                    }
                }
            }
            if (cancel) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void onDamage(final LivingDamageEvent event) {
        if (!event.getEntity().func_130014_f_().field_72995_K) {
            boolean cancel = false;
            for (final Function<Entity, Iterable<ItemStack>> func : AugmentAPI.getAugmentableItemSources()) {
                if (AugmentEventHandler.hasAugments.contains(event.getSource().func_76346_g())) {
                    for (final ItemStack stack : func.apply(event.getSource().func_76346_g())) {
                        final IAugmentableItem cap = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                        if (cap != null) {
                            cancel |= AugmentEventHelper.fireDamageEntityEvent(cap, event.getSource().func_76346_g(), event.getEntity());
                        }
                    }
                }
                if (AugmentEventHandler.hasAugments.contains(event.getEntity())) {
                    for (final ItemStack stack : func.apply(event.getEntity())) {
                        final IAugmentableItem cap = (IAugmentableItem)stack.getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
                        if (cap != null) {
                            cancel |= AugmentEventHelper.fireDamagedByEntityEvent(cap, event.getEntity(), event.getSource().func_76346_g());
                        }
                    }
                }
            }
            if (cancel) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void onCastPre(final CastEvent.Pre event) {
        if (!event.getEntity().func_130014_f_().field_72995_K) {
            final IAugmentableItem cap = (IAugmentableItem)event.getCasterStack().getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
            if (cap != null && AugmentEventHelper.fireCastPreEvent(cap, event.getCasterStack(), event.getFocus(), (Entity)event.getEntityLiving())) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void onCastPost(final CastEvent.Post event) {
        if (!event.getEntity().func_130014_f_().field_72995_K) {
            final IAugmentableItem cap = (IAugmentableItem)event.getCasterStack().getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
            if (cap != null) {
                AugmentEventHelper.fireCastPostEvent(cap, event.getCasterStack(), event.getFocus(), (Entity)event.getEntityLiving());
                if (event.getCasterStack().func_77973_b() == TAItems.GAUNTLET) {
                    if (event.getEntity() instanceof EntityPlayerMP) {
                        TANetwork.INSTANCE.sendTo((IMessage)new PacketEntityCast(event.getEntity().func_145782_y()), (EntityPlayerMP)event.getEntity());
                    }
                    TANetwork.INSTANCE.sendToAllTracking((IMessage)new PacketEntityCast(event.getEntity().func_145782_y()), event.getEntity());
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onInteractEntity(final PlayerInteractEvent.EntityInteract event) {
        final IAugmentableItem cap = (IAugmentableItem)event.getItemStack().getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (cap != null && AugmentEventHelper.fireInteractEntityEvent(cap, (Entity)event.getEntityPlayer(), event.getItemStack(), event.getTarget(), event.getHand())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void onInteractBlock(final PlayerInteractEvent.RightClickBlock event) {
        final IAugmentableItem cap = (IAugmentableItem)event.getItemStack().getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (cap != null && AugmentEventHelper.fireInteractBlockEvent(cap, (Entity)event.getEntityPlayer(), event.getItemStack(), event.getPos(), event.getFace(), event.getHand())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void onInteractAir(final PlayerInteractEvent.RightClickItem event) {
        final IAugmentableItem cap = (IAugmentableItem)event.getItemStack().getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (cap != null && AugmentEventHelper.fireInteractAirEvent(cap, (Entity)event.getEntityPlayer(), event.getItemStack(), event.getHand())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void onUseItem(final LivingEntityUseItemEvent.Tick event) {
        final IAugmentableItem cap = (IAugmentableItem)event.getItem().getCapability((Capability)CapabilityAugmentableItem.AUGMENTABLE_ITEM, (EnumFacing)null);
        if (cap != null && AugmentEventHelper.fireUseItemEvent(cap, event.getEntity(), event.getItem())) {
            event.setCanceled(true);
        }
    }
    
    static {
        AugmentEventHandler.oldItems = new WeakHashMap<Entity, ArrayList<ItemStack>>();
        AugmentEventHandler.hasAugments = Collections.newSetFromMap(new WeakHashMap<Entity, Boolean>());
    }
}
