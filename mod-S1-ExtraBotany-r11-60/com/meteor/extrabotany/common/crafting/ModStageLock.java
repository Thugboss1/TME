// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import com.meteor.extrabotany.common.entity.gaia.EntityGaiaIII;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.core.handler.StatHandler;
import com.meteor.extrabotany.api.item.IAdvancementRequired;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.relauncher.Side;

public class ModStageLock
{
    private static final Side SIDE;
    private static final EntityEquipmentSlot[] values;
    
    @SubscribeEvent
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (ConfigHandler.DISABLE_ADVANCEMENTREQUIREMENT) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        final ItemStack itemStack = event.getItemStack();
        if (event.isCancelable() && !player.func_184812_l_()) {
            if (itemStack.func_77973_b() instanceof IAdvancementRequired) {
                final IAdvancementRequired r = (IAdvancementRequired)itemStack.func_77973_b();
                final ResourceLocation location = r.getRequiredAdvancementId(itemStack);
                if (ModStageLock.SIDE.isServer()) {
                    if (!StatHandler.hasStat(player, location)) {
                        event.setCanceled(true);
                    }
                }
                else if (!StatHandler.hasAdvancement(location)) {
                    event.setCanceled(true);
                }
            }
            if (ConfigHandler.GAIA_DISARM) {
                final BlockPos source = player.func_180425_c();
                final float range = 12.0f;
                final List<EntityLivingBase> livings = player.field_70170_p.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
                for (final EntityLivingBase living : livings) {
                    if ((living instanceof EntityGaiaIII || living instanceof EntityVoidHerrscher) && !EntityGaiaIII.match(itemStack)) {
                        event.setCanceled(true);
                    }
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onTooltip(final ItemTooltipEvent event) {
        if (ConfigHandler.DISABLE_ADVANCEMENTREQUIREMENT) {
            return;
        }
        final ItemStack itemStack = event.getItemStack();
        if (itemStack.func_190926_b()) {
            return;
        }
        if (itemStack.func_77973_b() instanceof IAdvancementRequired) {
            final IAdvancementRequired required = (IAdvancementRequired)itemStack.func_77973_b();
            final EntityPlayerSP playerSP = Minecraft.func_71410_x().field_71439_g;
            if (playerSP != null && !StatHandler.hasAdvancement(required.getRequiredAdvancementId(itemStack))) {
                event.getToolTip().add(TextFormatting.RED + "" + TextFormatting.ITALIC + I18n.func_135052_a("tooltip.extrabotany.description", new Object[] { I18n.func_135052_a("advancement.extrabotany:" + required.getAdvancementName(itemStack), new Object[0]) }));
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            return;
        }
        if (ConfigHandler.DISABLE_ADVANCEMENTREQUIREMENT) {
            return;
        }
        if (event.player.field_70170_p.field_72995_K) {
            return;
        }
        if (event.player.field_70173_aa % 20 != 0) {
            return;
        }
        final EntityPlayer player = event.player;
        if (player.func_184812_l_()) {
            return;
        }
        for (final EntityEquipmentSlot slot : ModStageLock.values) {
            final ItemStack stack = player.func_184582_a(slot);
            if (stack.func_77973_b() instanceof IAdvancementRequired) {
                final IAdvancementRequired r = (IAdvancementRequired)stack.func_77973_b();
                if (!StatHandler.hasStat(player, r.getRequiredAdvancementId(stack))) {
                    player.func_184201_a(slot, ItemStack.field_190927_a);
                    player.func_71019_a(stack, false);
                }
            }
        }
    }
    
    static {
        SIDE = FMLCommonHandler.instance().getSide();
        values = EntityEquipmentSlot.values();
    }
}
