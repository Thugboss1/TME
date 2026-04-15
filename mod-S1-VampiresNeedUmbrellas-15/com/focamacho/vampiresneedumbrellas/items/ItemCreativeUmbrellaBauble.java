// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.items;

import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import com.focamacho.vampiresneedumbrellas.handlers.VampirismHandler;
import com.focamacho.vampiresneedumbrellas.utils.Utils;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.focamacho.vampiresneedumbrellas.handlers.ModObjects;
import com.focamacho.vampiresneedumbrellas.VampiresNeedUmbrellas;
import baubles.api.IBauble;
import net.minecraft.item.Item;

public class ItemCreativeUmbrellaBauble extends Item implements IBauble
{
    public ItemCreativeUmbrellaBauble() {
        this.setRegistryName("creative_umbrella");
        this.func_77655_b("creative_umbrella");
        this.func_77625_d(1);
        this.func_77637_a(VampiresNeedUmbrellas.vampiresNeedUmbrellasTab);
        ModObjects.itemsList.add(this);
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (Utils.isVampirismLoaded) {
            VampirismHandler.applyCreativeEffect(stack, worldIn, entityIn);
        }
    }
    
    public boolean func_77636_d(final ItemStack stack) {
        return true;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return false;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.HEAD;
    }
    
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
        if (Utils.isVampirismLoaded) {
            VampirismHandler.applyBaubleEffect(itemstack, player.field_70170_p, (Entity)player, false);
        }
    }
}
