// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawer;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGroup;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;

public class DrawerInventoryHelper
{
    private static final Random RANDOM;
    
    public static void dropInventoryItems(final World world, final BlockPos pos, final IDrawerGroup group) {
        for (int i = 0; i < group.getDrawerCount(); ++i) {
            final IDrawer drawer = group.getDrawer(i);
            if (drawer.isEnabled()) {
                while (drawer.getStoredItemCount() > 0) {
                    final ItemStack stack = drawer.getStoredItemPrototype().func_77946_l();
                    final int storedCount = drawer.getStoredItemCount();
                    final int stackLimit = stack.func_77976_d();
                    final int stackSize = Math.min(storedCount, stackLimit);
                    stack.func_190920_e(stackSize);
                    if (stack.func_190926_b()) {
                        break;
                    }
                    spawnItemStack(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), stack);
                    drawer.adjustStoredItemCount(-stackSize);
                }
            }
        }
    }
    
    private static void spawnItemStack(final World world, final double x, final double y, final double z, final ItemStack stack) {
        final float xOff = DrawerInventoryHelper.RANDOM.nextFloat() * 0.8f + 0.1f;
        final float yOff = DrawerInventoryHelper.RANDOM.nextFloat() * 0.8f + 0.1f;
        final float zOff = DrawerInventoryHelper.RANDOM.nextFloat() * 0.8f + 0.1f;
        while (!stack.func_190926_b()) {
            final EntityItem entityitem = new EntityItem(world, x + xOff, y + yOff, z + zOff, stack.func_77979_a(DrawerInventoryHelper.RANDOM.nextInt(21) + 10));
            final float velocity = 0.05f;
            entityitem.field_70159_w = DrawerInventoryHelper.RANDOM.nextGaussian() * velocity;
            entityitem.field_70181_x = DrawerInventoryHelper.RANDOM.nextGaussian() * velocity + 0.20000000298023224;
            entityitem.field_70179_y = DrawerInventoryHelper.RANDOM.nextGaussian() * velocity;
            world.func_72838_d((Entity)entityitem);
        }
    }
    
    static {
        RANDOM = new Random();
    }
}
