// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.bonus;

import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.lib.LibItemsName;
import com.meteor.extrabotany.api.item.Bonus;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import com.meteor.extrabotany.api.item.WeightCategory;
import java.util.List;

public class ItemRewardBag extends ItemBonusBase
{
    final int types = 4;
    public static List<WeightCategory> categoryA;
    public static List<WeightCategory> categoryB;
    public static List<WeightCategory> categoryC;
    public static List<WeightCategory> categoryD;
    
    public ItemRewardBag() {
        super("rewardbag");
        this.func_77627_a(true);
    }
    
    public static void parseItems(final String str, final List<WeightCategory> category) {
        final String[] entry = str.replace(" ", "").split(":");
        final int meta = (entry.length > 3) ? Integer.valueOf(entry[3]) : 0;
        final int size = (entry.length > 4) ? Integer.valueOf(entry[4]) : 1;
        final ItemStack stack = new ItemStack((Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(entry[0], entry[1])), size, meta);
        if (entry.length > 2) {
            Bonus.addItem(stack, Integer.valueOf(entry[2]), category);
        }
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        return "item." + LibItemsName.REWARD_BAGS_NAMES[Math.min(3, par1ItemStack.func_77952_i())];
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 4; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (int i = 0; i < LibItemsName.REWARD_BAGS_NAMES.length; ++i) {
            if (!"UNUSED".equals(LibItemsName.REWARD_BAGS_NAMES[i])) {
                ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation("extrabotany:" + LibItemsName.REWARD_BAGS_NAMES[i], "inventory"));
            }
        }
    }
    
    @Override
    public List<WeightCategory> getWeightCategory(final ItemStack stack) {
        switch (stack.func_77960_j()) {
            case 0: {
                return ItemRewardBag.categoryA;
            }
            case 1: {
                return ItemRewardBag.categoryB;
            }
            case 2: {
                return ItemRewardBag.categoryC;
            }
            case 3: {
                return ItemRewardBag.categoryD;
            }
            default: {
                return null;
            }
        }
    }
    
    static {
        ItemRewardBag.categoryA = new ArrayList<WeightCategory>();
        ItemRewardBag.categoryB = new ArrayList<WeightCategory>();
        ItemRewardBag.categoryC = new ArrayList<WeightCategory>();
        ItemRewardBag.categoryD = new ArrayList<WeightCategory>();
    }
}
