// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.chameleon.resources.register;

import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Iterator;
import org.apache.commons.lang3.tuple.Pair;
import com.jaquadro.minecraft.chameleon.resources.IItemMeshMapper;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.block.Block;

public abstract class DefaultRegister<T extends Block> implements IUnifiedRegister
{
    private final T block;
    
    public DefaultRegister(final T block) {
        this.block = block;
    }
    
    @Override
    public Item getItem() {
        return Item.func_150898_a((Block)this.block);
    }
    
    @Override
    public List<ItemStack> getItemVariants() {
        final Item item = this.getItem();
        final NonNullList<ItemStack> variants = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        if (item instanceof IItemMeshMapper) {
            for (final Pair<ItemStack, ModelResourceLocation> pair : ((IItemMeshMapper)item).getMeshMappings()) {
                variants.add(pair.getKey());
            }
        }
        else {
            item.func_150895_a(item.func_77640_w(), (NonNullList)variants);
        }
        return (List<ItemStack>)variants;
    }
    
    @Override
    public List<ResourceLocation> getTextureResources() {
        return new ArrayList<ResourceLocation>();
    }
    
    public T getBlock() {
        return this.block;
    }
}
