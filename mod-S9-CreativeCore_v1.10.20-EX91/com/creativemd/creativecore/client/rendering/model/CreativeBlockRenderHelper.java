// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering.model;

import com.creativemd.creativecore.client.CreativeCoreClient;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class CreativeBlockRenderHelper
{
    public static HashMap<ResourceLocation, Block> blocks;
    public static HashMap<ResourceLocation, Item> items;
    
    public static void registerCreativeRenderedItem(final Item item) {
        CreativeBlockRenderHelper.items.put(item.getRegistryName(), item);
        CreativeCoreClient.registerItemRenderer(item);
    }
    
    public static void registerCreativeRenderedBlock(final Block block) {
        CreativeBlockRenderHelper.blocks.put(block.getRegistryName(), block);
        CreativeCoreClient.registerBlockItem(block);
    }
    
    static {
        CreativeBlockRenderHelper.blocks = new HashMap<ResourceLocation, Block>();
        CreativeBlockRenderHelper.items = new HashMap<ResourceLocation, Item>();
    }
}
