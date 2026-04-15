// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.multipart;

import net.minecraft.item.Item;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public abstract class BlockMultipartProvider extends Block implements IMultipartProvider
{
    public BlockMultipartProvider(final Material materialIn) {
        super(materialIn);
    }
    
    public BlockMultipartProvider(final Material blockMaterialIn, final MapColor blockMapColorIn) {
        super(blockMaterialIn, blockMapColorIn);
    }
    
    public Item createItem() {
        return new ItemBlockMultipartProvider(this).func_77655_b(this.func_149739_a());
    }
}
