// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.seed;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import com.zeitheron.thaumicadditions.blocks.plants.BlockVoidCrop;
import net.minecraft.item.ItemSeeds;

public class ItemVoidSeed extends ItemSeeds
{
    public ItemVoidSeed() {
        super((Block)BlockVoidCrop.CROP, Blocks.field_150458_ak);
        this.func_77655_b("void_seed");
    }
}
