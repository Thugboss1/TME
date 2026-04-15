// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import baubles.api.BaubleType;
import baubles.api.IBauble;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.common.item.ItemBaubleBox;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.mana.IManaGivingItem;

public class ItemAFORing extends ItemBaubleRelic implements IManaGivingItem
{
    public ItemAFORing(final String name) {
        super(name);
    }
    
    public ItemAFORing() {
        this("allforone");
    }
    
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack box = player.field_71071_by.func_70301_a(i);
            if (box.func_77973_b() instanceof ItemBaubleBox && player.field_71071_by.func_70431_c(box)) {
                final IItemHandler newInv = (IItemHandler)box.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                for (int s = 0; s < this.getSize(newInv); ++s) {
                    if (newInv.getStackInSlot(s).func_77973_b() instanceof IBauble && !(newInv.getStackInSlot(s).func_77973_b() instanceof ItemAFORing)) {
                        ((IBauble)newInv.getStackInSlot(s).func_77973_b()).onWornTick(newInv.getStackInSlot(s), (EntityLivingBase)player);
                    }
                }
                break;
            }
        }
    }
    
    public int getSize(final IItemHandler inv) {
        return inv.getSlots();
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
}
