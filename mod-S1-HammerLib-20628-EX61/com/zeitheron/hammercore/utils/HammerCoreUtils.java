// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;

public class HammerCoreUtils
{
    public static CreativeTabs createStaticIconCreativeTab(final String name, final ItemStack iconStack) {
        return new CreativeTabs(name) {
            public ItemStack func_151244_d() {
                return iconStack.func_77946_l();
            }
            
            public ItemStack func_78016_d() {
                return iconStack.func_77946_l();
            }
        };
    }
    
    public static CreativeTabs createDynamicCreativeTab(final String name, final int delayTicks) {
        return new CreativeTabs(name) {
            public ItemStack func_78016_d() {
                final NonNullList<ItemStack> items = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                this.func_78018_a((NonNullList)items);
                if (items.size() == 0) {
                    return new ItemStack(Blocks.field_180401_cv);
                }
                return (ItemStack)items.get((int)(Minecraft.func_71386_F() / (50L * delayTicks) % items.size()));
            }
            
            public ItemStack func_151244_d() {
                return this.func_78016_d();
            }
        };
    }
}
