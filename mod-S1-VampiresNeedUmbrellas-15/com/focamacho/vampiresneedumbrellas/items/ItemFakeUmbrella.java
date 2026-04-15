// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.items;

import com.focamacho.vampiresneedumbrellas.handlers.ModObjects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemFakeUmbrella extends Item
{
    public ItemFakeUmbrella(final String name, final int color) {
        this.setRegistryName(name);
        this.func_77655_b(name);
        this.func_77625_d(1);
        this.func_77637_a((CreativeTabs)null);
        this.func_185043_a(new ResourceLocation("vampiresneedumbrellas", "color"), (IItemPropertyGetter)new IItemPropertyGetter() {
            public float func_185085_a(final ItemStack stack, final World worldIn, final EntityLivingBase entityIn) {
                return (float)color;
            }
        });
        ModObjects.itemsList.add(this);
    }
}
