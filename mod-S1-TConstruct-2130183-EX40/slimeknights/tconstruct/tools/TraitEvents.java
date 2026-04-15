// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools;

import slimeknights.tconstruct.library.traits.ITrait;
import slimeknights.tconstruct.library.tools.ToolCore;
import slimeknights.tconstruct.library.events.TinkerToolEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.tools.DualToolHarvestUtils;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.utils.TinkerUtil;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraftforge.event.entity.player.PlayerEvent;

public class TraitEvents
{
    @SubscribeEvent
    public void mineSpeed(final PlayerEvent.BreakSpeed event) {
        final ItemStack tool = event.getEntityPlayer().field_71071_by.func_70448_g();
        if (this.isTool(tool) && !ToolHelper.isBroken(tool)) {
            TinkerUtil.getTraitsOrdered(tool).forEach(trait -> trait.miningSpeed(tool, event));
        }
    }
    
    @SubscribeEvent
    public void blockBreak(final BlockEvent.BreakEvent event) {
        final ItemStack tool = event.getPlayer().field_71071_by.func_70448_g();
        if (this.isTool(tool) && !ToolHelper.isBroken(tool)) {
            TinkerUtil.getTraitsOrdered(tool).forEach(trait -> trait.beforeBlockBreak(tool, event));
        }
    }
    
    @SubscribeEvent
    public void blockDropEvent(final BlockEvent.HarvestDropsEvent event) {
        if (event.getHarvester() == null) {
            return;
        }
        final ItemStack tool = DualToolHarvestUtils.getItemstackToUse((EntityLivingBase)event.getHarvester(), event.getState());
        if (this.isTool(tool) && !ToolHelper.isBroken(tool)) {
            TinkerUtil.getTraitsOrdered(tool).forEach(trait -> trait.blockHarvestDrops(tool, event));
        }
    }
    
    @SubscribeEvent
    public void playerBlockOrHurtEvent(final LivingHurtEvent event) {
        final boolean isPlayerGettingDamaged = event.getEntityLiving() instanceof EntityPlayer;
        final boolean isClient = event.getEntityLiving().func_130014_f_().field_72995_K;
        final boolean isReflectedDamage = event.getSource() instanceof EntityDamageSource && ((EntityDamageSource)event.getSource()).func_180139_w();
        if (!isPlayerGettingDamaged || isClient || isReflectedDamage) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
        final Entity attacker = event.getSource().func_76346_g();
        final List<ItemStack> heldTools = new ArrayList<ItemStack>();
        for (final ItemStack tool : event.getEntity().func_184214_aD()) {
            if (this.isTool(tool) && !ToolHelper.isBroken(tool)) {
                heldTools.add(tool);
            }
        }
        if (player.func_184585_cz()) {
            for (final ItemStack tool : heldTools) {
                if (!event.isCanceled()) {
                    TinkerUtil.getTraitsOrdered(tool).forEach(trait -> trait.onBlock(tool, player, event));
                }
            }
        }
        else if (attacker instanceof EntityLivingBase && !attacker.field_70128_L) {
            for (final ItemStack tool : heldTools) {
                if (!event.isCanceled()) {
                    TinkerUtil.getTraitsOrdered(tool).forEach(trait -> trait.onPlayerHurt(tool, player, (EntityLivingBase)attacker, event));
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onRepair(final TinkerToolEvent.OnRepair event) {
        final ItemStack tool = event.itemStack;
        TinkerUtil.getTraitsOrdered(tool).forEach(trait -> trait.onRepair(tool, event.amount));
    }
    
    private boolean isTool(final ItemStack stack) {
        return stack != null && stack.func_77973_b() instanceof ToolCore;
    }
}
