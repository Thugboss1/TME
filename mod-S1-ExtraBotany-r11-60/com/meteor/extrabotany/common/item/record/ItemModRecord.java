// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.record;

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
import net.minecraft.util.SoundEvent;
import com.meteor.extrabotany.client.render.IModelReg;
import net.minecraft.item.ItemRecord;

public class ItemModRecord extends ItemRecord implements IModelReg
{
    private final String file;
    
    public ItemModRecord(final String record, final SoundEvent sound, final String name) {
        super("extrabotany:" + record, sound);
        this.func_77637_a((CreativeTabs)ExtraBotanyCreativeTab.INSTANCE);
        this.setRegistryName(new ResourceLocation("extrabotany", name));
        this.func_77655_b(name);
        this.file = "extrabotany:music." + record;
    }
    
    public String func_77657_g(@Nonnull final ItemStack par1ItemStack) {
        return super.func_77657_g(par1ItemStack).replaceAll("item\\.", "item.extrabotany:");
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}
