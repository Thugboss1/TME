// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.items;

import com.focamacho.vampiresneedumbrellas.config.ConfigUmbrella;
import com.focamacho.vampiresneedumbrellas.handlers.VampirismHandler;
import com.focamacho.vampiresneedumbrellas.utils.Utils;
import net.minecraft.entity.Entity;
import com.focamacho.vampiresneedumbrellas.handlers.ModObjects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import com.focamacho.vampiresneedumbrellas.VampiresNeedUmbrellas;
import net.minecraft.item.Item;

public class ItemUmbrella extends Item
{
    private boolean breakable;
    
    public ItemUmbrella(final String name, final int durability, final int color) {
        this.setRegistryName(name);
        this.func_77655_b(name);
        this.func_77625_d(1);
        this.func_77637_a(VampiresNeedUmbrellas.vampiresNeedUmbrellasTab);
        if (durability != -1) {
            this.func_77656_e(durability);
            this.breakable = true;
        }
        else {
            this.breakable = false;
        }
        this.func_185043_a(new ResourceLocation("vampiresneedumbrellas", "color"), (IItemPropertyGetter)new IItemPropertyGetter() {
            public float func_185085_a(final ItemStack stack, final World worldIn, final EntityLivingBase entityIn) {
                return (float)color;
            }
        });
        ModObjects.itemsList.add(this);
    }
    
    public void func_77663_a(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (Utils.isVampirismLoaded) {
            VampirismHandler.applyEffect(stack, worldIn, entityIn, this.breakable);
        }
    }
    
    public boolean isBookEnchantable(final ItemStack stack, final ItemStack book) {
        return ConfigUmbrella.umbrellaAnvil;
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, final ItemStack newStack, final boolean slotChanged) {
        return false;
    }
}
