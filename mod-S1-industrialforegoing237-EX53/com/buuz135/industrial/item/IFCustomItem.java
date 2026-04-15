// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.item.Item;

public class IFCustomItem extends Item
{
    public IFCustomItem(final String name) {
        this.func_77655_b("industrialforegoing_" + name);
        this.func_77637_a(IndustrialForegoing.creativeTab);
        this.setRegistryName("industrialforegoing", name);
    }
    
    public void register(final IForgeRegistry<Item> items) {
        items.register((IForgeRegistryEntry)this);
    }
    
    public void registerRender() {
        ModelLoader.setCustomModelResourceLocation((Item)this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
    
    public void createRecipe() {
    }
}
