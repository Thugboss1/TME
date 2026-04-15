// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.integration.tinkerconstruct;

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
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class Body extends AbstractTrait
{
    public static final Body body;
    
    public Body() {
        super("body", 16729344);
    }
    
    public void onUpdate(final ItemStack tool, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (!world.field_72995_K && entity instanceof EntityPlayer && ToolHelper.getCurrentDurability(tool) < ToolHelper.getMaxDurability(tool) && drawMana((EntityPlayer)entity)) {
            ToolHelper.unbreakTool(tool);
            ToolHelper.healTool(tool, 1, (EntityLivingBase)entity);
        }
    }
    
    public float damage(final ItemStack tool, final EntityLivingBase player, final EntityLivingBase target, final float damage, float newDamage, final boolean isCritical) {
        newDamage += damage / 2.0f;
        return super.damage(tool, player, target, damage, newDamage, isCritical);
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
            if (ManaItemHandler.requestManaExactForTool(handler.getStackInSlot(i), ent, 80, true)) {
                return true;
            }
        }
        final IBaublesItemHandler ib = BaublesApi.getBaublesHandler(ent);
        for (int j = 0; j < ib.getSlots(); ++j) {
            if (ManaItemHandler.requestManaExactForTool(ib.getStackInSlot(j), ent, 80, true)) {
                return true;
            }
        }
        return false;
    }
    
    static {
        body = new Body();
    }
}
