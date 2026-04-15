// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import com.buuz135.industrial.utils.RecipeUtils;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.proxy.ItemRegistry;
import net.minecraft.init.Items;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class LaserLensItem extends IFCustomItem
{
    private static String[] dyes;
    private boolean inverted;
    
    public LaserLensItem(final boolean inverted) {
        super("laser_lens" + (inverted ? "_inverted" : ""));
        this.func_77625_d(1);
        this.func_77627_a(true);
        this.inverted = inverted;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 16; ++i) {
                subItems.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Override
    public void register(final IForgeRegistry<Item> items) {
        super.register(items);
    }
    
    @Override
    public void createRecipe() {
        for (int i = 0; i < 16; ++i) {
            RecipeUtils.addShapedRecipe(new ItemStack((Item)this, 1, i), " i ", "ipi", " i ", 'i', this.inverted ? new ItemStack(Items.field_151042_j) : new ItemStack((Item)ItemRegistry.pinkSlime), 'p', new ItemStack((Block)Blocks.field_150397_co, 1, i));
            RecipeUtils.addShapelessRecipe("recolor", new ItemStack((Item)this, 1, i), new ItemStack((Item)this, 1, 32767), "dye" + LaserLensItem.dyes[15 - i]);
        }
    }
    
    @Override
    public void registerRender() {
        for (int i = 0; i < 16; ++i) {
            ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation(this.getRegistryName().toString() + i, "inventory"));
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        return new TextComponentTranslation("item.fireworksCharge." + EnumDyeColor.func_176764_b(stack.func_77960_j()).func_176762_d().replaceAll("_", ""), new Object[0]).func_150254_d() + " " + super.func_77653_i(stack);
    }
    
    public boolean isInverted() {
        return this.inverted;
    }
    
    static {
        LaserLensItem.dyes = new String[] { "Black", "Red", "Green", "Brown", "Blue", "Purple", "Cyan", "LightGray", "Gray", "Pink", "Lime", "Yellow", "LightBlue", "Magenta", "Orange", "White" };
    }
}
