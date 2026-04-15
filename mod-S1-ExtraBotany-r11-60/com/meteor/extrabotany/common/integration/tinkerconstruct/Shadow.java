// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.tinkerconstruct;

import com.meteor.extrabotany.common.entity.EntityDarkPixie;
import java.util.Iterator;
import java.util.List;
import com.meteor.extrabotany.common.core.handler.DarkPixieHandler;
import net.minecraft.util.math.AxisAlignedBB;
import baubles.api.cap.IBaublesItemHandler;
import baubles.api.BaublesApi;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.entity.EntityLivingBase;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class Shadow extends AbstractTrait
{
    public static final Shadow shadow;
    
    public Shadow() {
        super("shadow", 8388736);
    }
    
    public void miningSpeed(final ItemStack tool, final PlayerEvent.BreakSpeed event) {
    }
    
    public void onUpdate(final ItemStack tool, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer && ToolHelper.getCurrentDurability(tool) < ToolHelper.getMaxDurability(tool) && drawMana((EntityPlayer)entity)) {
            ToolHelper.unbreakTool(tool);
            ToolHelper.healTool(tool, 1, (EntityLivingBase)entity);
        }
    }
    
    public int onToolDamage(final ItemStack tool, final int damage, int newDamage, final EntityLivingBase entity) {
        if (!entity.func_130014_f_().field_72995_K && entity instanceof EntityPlayer && drawMana((EntityPlayer)entity)) {
            --newDamage;
        }
        return super.onToolDamage(tool, damage, newDamage, entity);
    }
    
    private static boolean drawMana(final EntityPlayer ent) {
        final IItemHandler handler = (IItemHandler)ent.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
        for (int i = 0; i < handler.getSlots(); ++i) {
            if (ManaItemHandler.requestManaExactForTool(handler.getStackInSlot(i), ent, 100, true)) {
                return true;
            }
        }
        final IBaublesItemHandler ib = BaublesApi.getBaublesHandler(ent);
        for (int j = 0; j < ib.getSlots(); ++j) {
            if (ManaItemHandler.requestManaExactForTool(ib.getStackInSlot(j), ent, 100, true)) {
                return true;
            }
        }
        return false;
    }
    
    public void onHit(final ItemStack tool, final EntityLivingBase entity, final EntityLivingBase target, final float damage, final boolean isCritical) {
        final int RANGE = 8;
        if (entity instanceof EntityPlayer && !entity.func_130014_f_().func_72935_r()) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (!player.func_184614_ca().func_77969_a(tool)) {
                return;
            }
            final List<EntityLivingBase> livings = entity.func_130014_f_().func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(player.func_180425_c().func_177982_a(-RANGE, -RANGE, -RANGE), player.func_180425_c().func_177982_a(RANGE + 1, RANGE + 1, RANGE + 1)));
            if (livings.size() > 1) {
                for (final EntityLivingBase living : livings) {
                    if (living == player) {
                        continue;
                    }
                    if (!living.func_70089_S() || !ManaItemHandler.requestManaExactForTool(tool, player, 100, true)) {
                        continue;
                    }
                    final EntityDarkPixie pixie = DarkPixieHandler.getPixie(player, living, tool);
                    if (!entity.func_130014_f_().field_72995_K) {
                        entity.func_130014_f_().func_72838_d((Entity)pixie);
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    static {
        shadow = new Shadow();
    }
}
