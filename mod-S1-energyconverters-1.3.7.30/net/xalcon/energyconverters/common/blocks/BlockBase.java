// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraft.creativetab.CreativeTabs;
import net.xalcon.energyconverters.common.CreativeTabEnergyConverters;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockBase extends Block
{
    protected String internalName;
    
    public BlockBase(final Material material, final String name) {
        super(material);
        this.func_149663_c(this.internalName = name);
        this.setRegistryName(this.internalName);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.func_149647_a((CreativeTabs)CreativeTabEnergyConverters.Instance);
    }
    
    public Item createItemBlock() {
        return (Item)new ItemBlock((Block)this).setRegistryName(this.getRegistryName());
    }
    
    public void registerItemModel(final Item item) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
    }
}
