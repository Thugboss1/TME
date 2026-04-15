// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.consumables;

import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.player.EntityPlayer;
import com.verdantartifice.thaumicwonders.common.entities.EntityPrimalArrow;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import com.verdantartifice.thaumicwonders.common.items.base.IVariantItem;
import net.minecraft.item.ItemArrow;

public class ItemPrimalArrow extends ItemArrow implements IVariantItem
{
    protected final String baseName;
    protected String[] variants;
    protected int[] variantsMeta;
    
    public ItemPrimalArrow() {
        this.setRegistryName("thaumicwonders", this.baseName = "primal_arrow");
        this.func_77655_b("thaumicwonders." + this.getRegistryName().func_110623_a());
        this.func_77637_a(ThaumicWonders.CREATIVE_TAB);
        this.variants = new String[] { "air", "earth", "fire", "water", "order", "entropy" };
        this.func_77627_a(true);
        this.variantsMeta = new int[this.variants.length];
        for (int index = 0; index < this.variants.length; ++index) {
            this.variantsMeta[index] = index;
        }
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (this.func_77614_k() && stack.func_77960_j() < this.variants.length && this.variants[stack.func_77960_j()] != this.baseName) {
            return String.format(super.func_77658_a() + ".%s", this.variants[stack.func_77960_j()]);
        }
        return super.func_77667_c(stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (tab == ThaumicWonders.CREATIVE_TAB || tab == CreativeTabs.field_78027_g) {
            if (!this.func_77614_k()) {
                super.func_150895_a(tab, (NonNullList)items);
            }
            else {
                for (final int meta : this.variantsMeta) {
                    items.add((Object)new ItemStack((Item)this, 1, meta));
                }
            }
        }
    }
    
    public Item getItem() {
        return (Item)this;
    }
    
    public String[] getVariantNames() {
        return this.variants;
    }
    
    public int[] getVariantMeta() {
        return this.variantsMeta;
    }
    
    public ModelResourceLocation getCustomModelResourceLocation(final String variant) {
        if (this.baseName.equals(variant)) {
            return new ModelResourceLocation("thaumicwonders:" + this.baseName);
        }
        return new ModelResourceLocation("thaumicwonders:" + this.baseName, variant);
    }
    
    public EntityArrow func_185052_a(final World worldIn, final ItemStack stack, final EntityLivingBase shooter) {
        final EntityPrimalArrow entity = new EntityPrimalArrow(worldIn, shooter);
        entity.setArrowType(stack.func_77960_j());
        return entity;
    }
    
    public boolean isInfinite(final ItemStack stack, final ItemStack bow, final EntityPlayer player) {
        final int enchantLevel = EnchantmentHelper.func_77506_a(Enchantments.field_185312_x, bow);
        return enchantLevel > 0 && player.field_70170_p.field_73012_v.nextInt(3) == 0;
    }
}
