// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;

public class ItemArtificalDye extends IFCustomItem
{
    public ItemArtificalDye() {
        super("artificial_dye");
        this.func_77627_a(true);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 16; ++i) {
                subItems.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @Override
    public void registerRender() {
        for (int i = 0; i < 16; ++i) {
            ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation(this.getRegistryName().toString(), "inventory"));
        }
    }
    
    public String func_77653_i(final ItemStack stack) {
        return new TextComponentTranslation("item.fireworksCharge." + EnumDyeColor.func_176764_b(stack.func_77960_j()).func_176762_d().replaceAll("_", ""), new Object[0]).func_150254_d() + " " + super.func_77653_i(stack);
    }
    
    public boolean func_111207_a(final ItemStack stack, final EntityPlayer playerIn, final EntityLivingBase target, final EnumHand hand) {
        if (target instanceof EntitySheep) {
            final EntitySheep sheepboi = (EntitySheep)target;
            final EnumDyeColor dyeboi = EnumDyeColor.func_176764_b(stack.func_77960_j());
            if (!sheepboi.func_70892_o() && sheepboi.func_175509_cj() != dyeboi) {
                sheepboi.func_175512_b(dyeboi);
                stack.func_190918_g(1);
            }
            return true;
        }
        return false;
    }
}
