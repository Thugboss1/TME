// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import codechicken.lib.util.ItemUtils;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraft.item.ItemBlock;
import codechicken.lib.vec.Vector3;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class FeatureUtils
{
    public static void dropItem(final ItemStack stack, final World world, final Vector3 dropLocation) {
        if (stack.func_190926_b()) {
            return;
        }
        final Item item = stack.func_77973_b();
        final Object object = (item instanceof ItemBlock) ? ((ItemBlock)item).func_179223_d() : item;
        if (ModFeatureParser.isFeature(object) && !ModFeatureParser.isEnabled(object)) {
            return;
        }
        ItemUtils.dropItem(stack, world, dropLocation);
    }
    
    public static void dropItemNoDellay(final ItemStack stack, final World world, final Vector3 dropLocation) {
        if (stack.func_190926_b()) {
            return;
        }
        final Item item = stack.func_77973_b();
        final Object object = (item instanceof ItemBlock) ? ((ItemBlock)item).func_179223_d() : item;
        if (ModFeatureParser.isFeature(object) && !ModFeatureParser.isEnabled(object)) {
            return;
        }
        final EntityItem entityItem = new EntityItem(world, dropLocation.x, dropLocation.y, dropLocation.z, stack);
        entityItem.field_70159_w = world.field_73012_v.nextGaussian() * 0.05;
        entityItem.field_70181_x = world.field_73012_v.nextGaussian() * 0.05 + 0.20000000298023224;
        entityItem.field_70179_y = world.field_73012_v.nextGaussian() * 0.05;
        entityItem.func_174868_q();
        world.func_72838_d((Entity)entityItem);
    }
}
