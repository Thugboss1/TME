// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public abstract class XUItemFlatMetadata extends XUItemFlat
{
    private final String[] textures;
    
    public XUItemFlatMetadata(final String... textures) {
        this.textures = textures;
        if (textures.length > 1) {
            this.func_77627_a(true);
        }
    }
    
    @Override
    public void getSubItemsBase(final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        if (this.textures.length > 1) {
            for (int i = 0; i < this.textures.length; ++i) {
                subItems.add(new ItemStack(itemIn, 1, i));
            }
        }
        else {
            super.getSubItemsBase(itemIn, tab, subItems);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        Textures.register(this.textures);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        int damage = StackHelper.isNonNull(itemStack) ? itemStack.func_77952_i() : 0;
        if (damage < 0) {
            damage = 0;
        }
        if (damage >= this.textures.length) {
            damage = this.textures.length - 1;
        }
        return this.textures[damage];
    }
    
    @Override
    public int getMaxMetadata() {
        return this.textures.length - 1;
    }
    
    @Override
    public boolean allowOverride() {
        return true;
    }
    
    @Override
    public String getModelSubName(int metadata) {
        if (metadata < 0) {
            metadata = 0;
        }
        if (metadata >= this.textures.length) {
            metadata = this.textures.length - 1;
        }
        return this.textures[metadata];
    }
}
