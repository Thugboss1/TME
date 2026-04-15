// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.core;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.creativetab.CreativeTabs;

public final class ModCreativeTabs
{
    public static final CreativeTabs tabStorageDrawers;
    
    private ModCreativeTabs() {
    }
    
    static {
        tabStorageDrawers = new CreativeTabs("storagedrawers") {
            @Nonnull
            @SideOnly(Side.CLIENT)
            public ItemStack func_78016_d() {
                return new ItemStack(Item.func_150898_a((Block)ModBlocks.basicDrawers), 1, 1);
            }
        };
    }
}
