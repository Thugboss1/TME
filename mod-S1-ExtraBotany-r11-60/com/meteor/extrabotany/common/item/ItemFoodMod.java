// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import com.meteor.extrabotany.client.ClientProxy;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import com.meteor.extrabotany.ExtraBotanyCreativeTab;
import com.meteor.extrabotany.client.render.IModelReg;
import net.minecraft.item.ItemFood;

public class ItemFoodMod extends ItemFood implements IModelReg
{
    public ItemFoodMod(final int amount, final float saturation, final boolean isWolfFood, final String name) {
        super(amount, saturation, isWolfFood);
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", name));
        this.func_77655_b(name);
        this.func_77848_i();
        this.func_185043_a(new ResourceLocation("extrabotany:chris"), (stack, worldIn, entityIn) -> ClientProxy.christmas ? 1.0f : 0.0f);
    }
    
    @Nonnull
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}
