// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import net.minecraft.util.IStringSerializable;
import net.minecraft.block.Block;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class InventoryRenderHelper
{
    private final String domain;
    
    public InventoryRenderHelper(final String domain) {
        this.domain = domain;
    }
    
    public void registerRender(final Item item, final int meta, final String name, final String variant) {
        ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(new ResourceLocation(this.domain, "item/" + name), "type=" + variant));
    }
    
    public void registerRender(final Item item, final int meta, final String variant) {
        this.registerRender(item, meta, item.getRegistryName().func_110623_a(), variant);
    }
    
    public void registerRender(final Item item, final String name, final String variant) {
        this.registerRender(item, 0, name, variant);
    }
    
    public void registerRender(final Item item, final String variant) {
        this.registerRender(item, item.getRegistryName().func_110623_a(), variant);
    }
    
    public void registerRender(final Block block, final int meta, final String name) {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a(block), meta, new ModelResourceLocation(new ResourceLocation(this.domain, name), "inventory"));
    }
    
    public void registerRender(final Block block, final int meta) {
        this.registerRender(block, meta, block.getRegistryName().func_110623_a());
    }
    
    public void registerRender(final Block block, final String name) {
        this.registerRender(block, 0, name);
    }
    
    public void registerRender(final Block block) {
        this.registerRender(block, 0, block.getRegistryName().func_110623_a());
    }
    
    public void registerRenderAllMeta(final Item item, final int meta_count) {
        for (int i = 0; i < meta_count; ++i) {
            this.registerRender(item, i, "meta_" + i);
        }
    }
    
    public void registerRenderAllMeta(final Item item, final String[] variants) {
        for (int i = 0; i < variants.length; ++i) {
            this.registerRender(item, i, variants[i]);
        }
    }
    
    public void registerRenderAllMeta(final Item item, final int meta_count, final String state) {
        for (int i = 0; i < meta_count; ++i) {
            this.registerRender(item, i, state);
        }
    }
    
    public void registerRenderAllMeta(final Item item, final IStringSerializable[] variants) {
        for (int i = 0; i < variants.length; ++i) {
            this.registerRender(item, i, variants[i].func_176610_l());
        }
    }
}
