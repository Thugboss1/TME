// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraft.item.ItemBlock;
import net.minecraft.util.NonNullList;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import com.rwtema.extrautils2.backend.entries.Entry;
import com.rwtema.extrautils2.backend.entries.EntryHandler;
import com.google.common.collect.Lists;
import com.rwtema.extrautils2.utils.ItemStackNonNull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.item.ItemStack;
import java.util.Comparator;
import net.minecraft.creativetab.CreativeTabs;

public class MyCreativeTabs extends CreativeTabs implements Comparator<ItemStack>
{
    public MyCreativeTabs() {
        super("extrautils2");
    }
    
    @SideOnly(Side.CLIENT)
    @ItemStackNonNull
    public ItemStack func_151244_d() {
        if (XU2Entries.angelBlock.enabled) {
            return super.func_151244_d();
        }
        return this.func_78016_d();
    }
    
    @Nonnull
    public ItemStack func_78016_d() {
        if (XU2Entries.angelBlock.enabled) {
            return XU2Entries.angelBlock.newStack();
        }
        final List<ItemStack> stacks = Lists.newArrayList();
        for (final Entry<?> activeEntry : EntryHandler.activeEntries) {
            stacks.addAll(activeEntry.getCreativeStacks());
        }
        final int n = stacks.size();
        if (n == 0) {
            throw new IllegalStateException("No active entries");
        }
        final Random random = new Random(Minecraft.func_71386_F() / 1024L / 4L);
        final int i = random.nextInt(n);
        return stacks.get(i);
    }
    
    public boolean func_78023_l() {
        return super.func_78023_l();
    }
    
    public void func_78018_a(@Nonnull final NonNullList<ItemStack> itemStacks) {
        final List<ItemStack> newList = Lists.newArrayList();
        super.func_78018_a((NonNullList)new NonNullListWrapper<Object>(newList));
        newList.sort(this);
        itemStacks.addAll((Collection)newList);
    }
    
    public int compare(final ItemStack o1, final ItemStack o2) {
        int i = -Boolean.compare(this.isBlock(o1), this.isBlock(o2));
        if (i != 0) {
            return i;
        }
        i = new ItemStack(o1.func_77973_b()).func_82833_r().compareTo(new ItemStack(o2.func_77973_b()).func_82833_r());
        if (i != 0) {
            return i;
        }
        return o1.func_82833_r().compareTo(o2.func_82833_r());
    }
    
    public String func_78013_b() {
        return super.func_78013_b();
    }
    
    public String func_78024_c() {
        return "itemgroup." + this.func_78013_b();
    }
    
    public boolean isBlock(final ItemStack a) {
        return a.func_77973_b() instanceof ItemBlock;
    }
}
