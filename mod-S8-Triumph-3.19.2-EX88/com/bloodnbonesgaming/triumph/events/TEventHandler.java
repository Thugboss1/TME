// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.events;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraft.inventory.IContainerListener;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import com.bloodnbonesgaming.triumph.advancements.RepeatableHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.bloodnbonesgaming.triumph.advancements.criterion.CountHandler;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.advancements.PlayerAdvancements;
import java.util.Iterator;
import net.minecraft.advancements.AdvancementManager;
import net.minecraft.util.ResourceLocation;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.CompletedAdvancementTrigger;
import net.minecraft.advancements.Criterion;
import java.util.Map;
import net.minecraft.advancements.Advancement;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import com.bloodnbonesgaming.triumph.advancements.criterion.trigger.CustomCriteriaTriggers;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.WorldEvent;

public class TEventHandler
{
    private int tickCounter;
    private InventoryUpdateListener listener;
    
    public TEventHandler() {
        this.tickCounter = 0;
        this.listener = new InventoryUpdateListener();
    }
    
    @SubscribeEvent
    public void onWorldLoad(final WorldEvent.Load event) {
    }
    
    @SubscribeEvent
    public void onCraftItem(final PlayerEvent.ItemCraftedEvent event) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER && !(event.player instanceof FakePlayer)) {
            CustomCriteriaTriggers.CRAFT_ITEM.trigger((EntityPlayerMP)event.player, event.crafting);
        }
    }
    
    @SubscribeEvent
    public void onPlayerBlockBreak(final BlockEvent.BreakEvent event) {
        if (!event.getPlayer().field_70170_p.field_72995_K && !(event.getPlayer() instanceof FakePlayer)) {
            if (event.getState().func_177230_c().canHarvestBlock((IBlockAccess)event.getWorld(), event.getPos(), event.getPlayer())) {
                CustomCriteriaTriggers.HARVEST_BLOCK.trigger((EntityPlayerMP)event.getPlayer(), event.getPos(), event.getPlayer().func_184614_ca());
            }
            else {
                CustomCriteriaTriggers.DESTROY_BLOCK.trigger((EntityPlayerMP)event.getPlayer(), event.getPos(), event.getPlayer().func_184614_ca());
            }
            CustomCriteriaTriggers.BREAK_BLOCK.trigger((EntityPlayerMP)event.getPlayer(), event.getPos(), event.getPlayer().func_184614_ca());
        }
    }
    
    @SubscribeEvent
    public void onPlayerJoin(final PlayerEvent.PlayerLoggedInEvent event) {
        if (!event.player.field_70170_p.field_72995_K && event.player instanceof EntityPlayerMP) {
            final EntityPlayerMP player = (EntityPlayerMP)event.player;
            final AdvancementManager manager = FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_191949_aK();
            for (final Advancement advancement : manager.func_192780_b()) {
                final PlayerAdvancements playerAdvancements = player.func_192039_O();
                for (final Map.Entry<String, Criterion> criteria : advancement.func_192073_f().entrySet()) {
                    if (criteria.getValue().func_192143_a() instanceof CompletedAdvancementTrigger.Instance) {
                        final CompletedAdvancementTrigger.Instance trigger = (CompletedAdvancementTrigger.Instance)criteria.getValue().func_192143_a();
                        if (trigger.advancement == null) {
                            continue;
                        }
                        final Advancement triggerAdvancement = manager.func_192778_a(new ResourceLocation(trigger.advancement));
                        if (triggerAdvancement == null || !playerAdvancements.func_192747_a(triggerAdvancement).func_192105_a()) {
                            continue;
                        }
                        playerAdvancements.func_192750_a(advancement, (String)criteria.getKey());
                    }
                }
            }
            for (final Advancement advancement : manager.func_192780_b()) {
                final PlayerAdvancements playerAdvancements = player.func_192039_O();
                final boolean flag = playerAdvancements.func_192738_c(advancement);
                final boolean flag2 = playerAdvancements.field_192759_g.contains(advancement);
                if (flag && !flag2) {
                    playerAdvancements.field_192759_g.add(advancement);
                    playerAdvancements.field_192760_h.add(advancement);
                }
                else {
                    if (flag || !flag2) {
                        continue;
                    }
                    playerAdvancements.field_192759_g.remove(advancement);
                    playerAdvancements.field_192760_h.add(advancement);
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onLeftClickBlock(final PlayerInteractEvent.LeftClickBlock event) {
        if (!event.getWorld().field_72995_K && !(event.getEntityPlayer() instanceof FakePlayer)) {
            CustomCriteriaTriggers.LEFT_CLICK_BLOCK.trigger((EntityPlayerMP)event.getEntityPlayer(), event.getPos(), event.getItemStack(), event.getFace(), event.getHitVec());
        }
    }
    
    @SubscribeEvent
    public void onRightClickBlock(final PlayerInteractEvent.RightClickBlock event) {
        if (!event.getWorld().field_72995_K && !(event.getEntityPlayer() instanceof FakePlayer) && event.getHand() == EnumHand.MAIN_HAND) {
            CustomCriteriaTriggers.RIGHT_CLICK_BLOCK.trigger((EntityPlayerMP)event.getEntityPlayer(), event.getPos(), event.getItemStack(), event.getFace(), event.getHitVec());
            CustomCriteriaTriggers.RIGHT_CLICK_ITEM.trigger((EntityPlayerMP)event.getEntityPlayer(), event.getPos(), event.getItemStack());
        }
    }
    
    @SubscribeEvent
    public void onRightClickItem(final PlayerInteractEvent.RightClickItem event) {
        if (!event.getWorld().field_72995_K && !(event.getEntityPlayer() instanceof FakePlayer)) {
            CustomCriteriaTriggers.RIGHT_CLICK_ITEM.trigger((EntityPlayerMP)event.getEntityPlayer(), event.getPos(), event.getItemStack());
        }
    }
    
    @SubscribeEvent
    public void onRightClickEntity(final PlayerInteractEvent.EntityInteract event) {
        if (!event.getWorld().field_72995_K && !(event.getEntityPlayer() instanceof FakePlayer)) {
            CustomCriteriaTriggers.RIGHT_CLICK_ITEM.trigger((EntityPlayerMP)event.getEntityPlayer(), event.getPos(), event.getItemStack());
        }
    }
    
    @SubscribeEvent
    public void onPlayerSave(final net.minecraftforge.event.entity.player.PlayerEvent.SaveToFile event) {
        if (!event.getEntity().field_70170_p.field_72995_K) {
            final EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
            CountHandler.savePlayer(player.func_184102_h(), player.func_110124_au().toString());
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoad(final net.minecraftforge.event.entity.player.PlayerEvent.LoadFromFile event) {
        if (!event.getEntity().field_70170_p.field_72995_K) {
            final EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
            CountHandler.loadPlayer(player.func_184102_h(), player.func_110124_au().toString());
        }
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            ++this.tickCounter;
            if (this.tickCounter % 20 == 5) {
                RepeatableHandler.tick();
            }
        }
    }
    
    @SubscribeEvent
    public void onAdvancementCompleted(final AdvancementEvent event) {
        if (!event.getEntityPlayer().field_70170_p.field_72995_K) {
            final EntityPlayerMP player = (EntityPlayerMP)event.getEntityPlayer();
            final AdvancementManager manager = FMLCommonHandler.instance().getMinecraftServerInstance().func_184102_h().func_191949_aK();
            for (final Advancement advancement : manager.func_192780_b()) {
                final PlayerAdvancements playerAdvancements = player.func_192039_O();
                final boolean flag = playerAdvancements.func_192738_c(advancement);
                final boolean flag2 = playerAdvancements.field_192759_g.contains(advancement);
                if (flag && !flag2) {
                    playerAdvancements.field_192759_g.add(advancement);
                    playerAdvancements.field_192760_h.add(advancement);
                }
                else {
                    if (flag || !flag2) {
                        continue;
                    }
                    playerAdvancements.field_192759_g.remove(advancement);
                    playerAdvancements.field_192760_h.add(advancement);
                }
            }
            RepeatableHandler.advancementCompleted((EntityPlayerMP)event.getEntityPlayer(), event.getAdvancement());
        }
    }
    
    @SubscribeEvent
    public void onInventoryOpen(final PlayerContainerEvent.Open event) {
        event.getContainer().func_75132_a((IContainerListener)this.listener);
    }
    
    @SubscribeEvent
    public void onInventoryClose(final PlayerContainerEvent.Close event) {
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onLivingDeath(final LivingDeathEvent event) {
        if (!event.getEntityLiving().field_70170_p.field_72995_K && event.getEntityLiving() instanceof EntityPlayerMP && !event.isCanceled() && !(event.getEntityLiving() instanceof FakePlayer)) {
            CustomCriteriaTriggers.PLAYER_DEATH.trigger((EntityPlayerMP)event.getEntityLiving(), event.getSource());
        }
    }
    
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END && !event.player.field_70170_p.field_72995_K && event.player instanceof EntityPlayerMP && !(event.player instanceof FakePlayer)) {
            CustomCriteriaTriggers.TICK.trigger((EntityPlayerMP)event.player);
        }
    }
    
    @SubscribeEvent
    public void onDimensionChange(final PlayerEvent.PlayerChangedDimensionEvent event) {
        CustomCriteriaTriggers.DIMENSION_CHANGE.trigger((EntityPlayerMP)event.player, event.fromDim, event.toDim);
    }
}
