// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.blocks.BlockColors;
import java.util.Map;
import com.rwtema.extrautils2.structure.PatternRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import com.google.common.collect.ImmutableMap;
import com.rwtema.extrautils2.machine.TileGrouper;
import com.rwtema.extrautils2.machine.TileItemWrapper;
import com.rwtema.extrautils2.blocks.BlockOneWay;
import com.rwtema.extrautils2.blocks.BlockGrouper;
import com.rwtema.extrautils2.blocks.BlockItemWrapper;

public class XU2EntriesDev
{
    public static final BlockClassEntry<BlockItemWrapper> itemWrapper;
    public static final BlockClassEntry<BlockGrouper> grouper;
    public static BlockClassEntry<BlockOneWay> oneWay;
    
    public static void init() {
    }
    
    static {
        itemWrapper = new BlockClassEntry<BlockItemWrapper>(BlockItemWrapper.class, new Class[] { TileItemWrapper.class }) {
            @Override
            public void addRecipes() {
            }
        };
        grouper = new BlockClassEntry<BlockGrouper>(BlockGrouper.class, new Class[] { TileGrouper.class }) {
            @Override
            public void addRecipes() {
            }
        };
        XU2EntriesDev.oneWay = new BlockClassEntry<BlockOneWay>(BlockOneWay.class, new Class[0]) {};
        PatternRecipe.register(new String[][] { { "sssss", "sgggs", "sgggs", "sgggs", "sssss" }, { "sssss", "s   s", "s   s", "s   s", "sgggs" }, { "sssss", "s   s", "s   s", "s   s", "sgggs" }, { "sssss", "sfffs", "sfffs", "sfffs", "sgggs" }, { "sssss", "snnns", "snnns", "snnns", "sssss" } }, (Map<Character, Object>)ImmutableMap.builder().put((Object)'s', (Object)Blocks.field_150348_b.func_176223_P()).put((Object)' ', (Object)Blocks.field_150350_a.func_176223_P()).put((Object)'n', (Object)Blocks.field_150424_aL.func_176223_P()).put((Object)'g', (Object)Blocks.field_150359_w.func_176223_P()).put((Object)'f', (Object)Blocks.field_150480_ab.func_176223_P()).build(), new ItemStack[0]);
    }
    
    private static class BlockColorsBlockEntry extends BlockEntry<BlockColors>
    {
        private String tex;
        
        public BlockColorsBlockEntry(final String tex) {
            super("colored_" + tex, (Class[])new Class[0]);
            this.tex = tex;
        }
        
        @Override
        protected BlockColors initValue() {
            return new BlockColors(Material.field_151576_e, "minecraft:blocks/" + this.tex);
        }
    }
}
