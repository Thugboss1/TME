// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.event;

import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import thecodex6824.thaumicaugmentation.api.item.CapabilityMorphicTool;
import thecodex6824.thaumicaugmentation.api.item.IMorphicTool;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicaugmentation")
public class MorphicEventHandler
{
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onUseStart(final LivingEntityUseItemEvent.Start event) {
        final IMorphicTool tool = (IMorphicTool)event.getItem().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack func = tool.getFunctionalStack();
            if (!func.func_190926_b()) {
                final LivingEntityUseItemEvent.Start newEvent = new LivingEntityUseItemEvent.Start(event.getEntityLiving(), func, event.getDuration());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                event.setDuration(newEvent.getDuration());
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onUseTick(final LivingEntityUseItemEvent.Tick event) {
        final IMorphicTool tool = (IMorphicTool)event.getItem().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack func = tool.getFunctionalStack();
            if (!func.func_190926_b()) {
                final LivingEntityUseItemEvent.Tick newEvent = new LivingEntityUseItemEvent.Tick(event.getEntityLiving(), func, event.getDuration());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                event.setDuration(newEvent.getDuration());
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onUseStop(final LivingEntityUseItemEvent.Stop event) {
        final IMorphicTool tool = (IMorphicTool)event.getItem().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack func = tool.getFunctionalStack();
            if (!func.func_190926_b()) {
                final LivingEntityUseItemEvent.Stop newEvent = new LivingEntityUseItemEvent.Stop(event.getEntityLiving(), func, event.getDuration());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                event.setDuration(newEvent.getDuration());
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onUseFinish(final LivingEntityUseItemEvent.Finish event) {
        final IMorphicTool tool = (IMorphicTool)event.getItem().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack func = tool.getFunctionalStack();
            if (!func.func_190926_b()) {
                final LivingEntityUseItemEvent.Finish newEvent = new LivingEntityUseItemEvent.Finish(event.getEntityLiving(), func, event.getDuration(), ((IMorphicTool)event.getResultStack().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null)).getFunctionalStack());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                event.setDuration(newEvent.getDuration());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onEquipmentChange(final LivingEquipmentChangeEvent event) {
        final IMorphicTool from = (IMorphicTool)event.getFrom().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        final IMorphicTool to = (IMorphicTool)event.getTo().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        final boolean fromMorphic = from != null && !from.getFunctionalStack().func_190926_b();
        final boolean toMorphic = to != null && !to.getFunctionalStack().func_190926_b();
        if (fromMorphic || toMorphic) {
            final LivingEquipmentChangeEvent newEvent = new LivingEquipmentChangeEvent(event.getEntityLiving(), event.getSlot(), fromMorphic ? from.getFunctionalStack() : event.getFrom(), toMorphic ? to.getFunctionalStack() : event.getFrom());
            MinecraftForge.EVENT_BUS.post((Event)newEvent);
        }
    }
    
    private static void setStackSilently(final EntityLivingBase entity, final EnumHand hand, final ItemStack stack) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (hand == EnumHand.MAIN_HAND) {
                player.field_71071_by.field_70462_a.set(player.field_71071_by.field_70461_c, (Object)stack);
            }
            else if (hand == EnumHand.OFF_HAND) {
                player.field_71071_by.field_184439_c.set(0, (Object)stack);
            }
        }
        else {
            entity.func_184611_a(hand, stack);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onPlayerInteractEntity(final PlayerInteractEvent.EntityInteract event) {
        final IMorphicTool tool = (IMorphicTool)event.getItemStack().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack old = event.getItemStack();
            if (!tool.getFunctionalStack().func_190926_b()) {
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), tool.getFunctionalStack());
                final PlayerInteractEvent.EntityInteract newEvent = new PlayerInteractEvent.EntityInteract(event.getEntityPlayer(), event.getHand(), event.getTarget());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), old);
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onPlayerInteractEntitySpecific(final PlayerInteractEvent.EntityInteractSpecific event) {
        final IMorphicTool tool = (IMorphicTool)event.getItemStack().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack old = event.getItemStack();
            if (!tool.getFunctionalStack().func_190926_b()) {
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), tool.getFunctionalStack());
                final PlayerInteractEvent.EntityInteractSpecific newEvent = new PlayerInteractEvent.EntityInteractSpecific(event.getEntityPlayer(), event.getHand(), event.getTarget(), event.getLocalPos());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), old);
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onPlayerInteractLeftClickBlock(final PlayerInteractEvent.LeftClickBlock event) {
        final IMorphicTool tool = (IMorphicTool)event.getItemStack().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack old = event.getItemStack();
            if (!tool.getFunctionalStack().func_190926_b()) {
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), tool.getFunctionalStack());
                final PlayerInteractEvent.LeftClickBlock newEvent = new PlayerInteractEvent.LeftClickBlock(event.getEntityPlayer(), event.getPos(), event.getFace(), event.getHitVec());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), old);
                event.setUseBlock(newEvent.getUseBlock());
                event.setUseItem(newEvent.getUseItem());
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onPlayerInteractRightClickBlock(final PlayerInteractEvent.RightClickBlock event) {
        final IMorphicTool tool = (IMorphicTool)event.getItemStack().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack old = event.getItemStack();
            if (!tool.getFunctionalStack().func_190926_b()) {
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), tool.getFunctionalStack());
                final PlayerInteractEvent.RightClickBlock newEvent = new PlayerInteractEvent.RightClickBlock(event.getEntityPlayer(), event.getHand(), event.getPos(), event.getFace(), event.getHitVec());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), old);
                event.setUseBlock(newEvent.getUseBlock());
                event.setUseItem(newEvent.getUseItem());
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onPlayerInteractRightClickItem(final PlayerInteractEvent.RightClickItem event) {
        final IMorphicTool tool = (IMorphicTool)event.getItemStack().getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
        if (tool != null) {
            final ItemStack old = event.getItemStack();
            if (!tool.getFunctionalStack().func_190926_b()) {
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), tool.getFunctionalStack());
                final PlayerInteractEvent.RightClickItem newEvent = new PlayerInteractEvent.RightClickItem(event.getEntityPlayer(), event.getHand());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                setStackSilently((EntityLivingBase)event.getEntityPlayer(), event.getHand(), old);
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onBlockBreak(final BlockEvent.BreakEvent event) {
        if (event.getPlayer() != null && event.getPlayer().func_184600_cs() != null) {
            final EnumHand hand = event.getPlayer().func_184600_cs();
            final ItemStack stack = event.getPlayer().func_184586_b(hand);
            final IMorphicTool tool = (IMorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
            if (tool != null && !tool.getFunctionalStack().func_190926_b()) {
                setStackSilently((EntityLivingBase)event.getPlayer(), hand, tool.getFunctionalStack());
                final BlockEvent.BreakEvent newEvent = new BlockEvent.BreakEvent(event.getWorld(), event.getPos(), event.getState(), event.getPlayer());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                setStackSilently((EntityLivingBase)event.getPlayer(), hand, stack);
                event.setCanceled(newEvent.isCanceled());
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onBlockHarvest(final BlockEvent.HarvestDropsEvent event) {
        if (event.getHarvester() != null && event.getHarvester().func_184600_cs() != null) {
            final EnumHand hand = event.getHarvester().func_184600_cs();
            final ItemStack stack = event.getHarvester().func_184586_b(hand);
            final IMorphicTool tool = (IMorphicTool)stack.getCapability((Capability)CapabilityMorphicTool.MORPHIC_TOOL, (EnumFacing)null);
            if (tool != null && !tool.getFunctionalStack().func_190926_b()) {
                setStackSilently((EntityLivingBase)event.getHarvester(), hand, tool.getFunctionalStack());
                final BlockEvent.HarvestDropsEvent newEvent = new BlockEvent.HarvestDropsEvent(event.getWorld(), event.getPos(), event.getState(), event.getFortuneLevel(), event.getDropChance(), event.getDrops(), event.getHarvester(), event.isSilkTouching());
                MinecraftForge.EVENT_BUS.post((Event)newEvent);
                setStackSilently((EntityLivingBase)event.getHarvester(), hand, stack);
                event.setDropChance(newEvent.getDropChance());
            }
        }
    }
}
