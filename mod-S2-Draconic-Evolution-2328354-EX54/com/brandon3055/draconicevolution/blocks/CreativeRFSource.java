// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import com.brandon3055.draconicevolution.blocks.tileentity.TileCreativeRFCapacitor;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class CreativeRFSource extends BlockBCore implements ITileEntityProvider
{
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileCreativeRFCapacitor();
    }
}
