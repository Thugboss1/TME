// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.xalcon.energyconverters.common.tiles.TileEntityConsumerEu;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;

public class BlockConsumerEu extends BlockConverterEuBase implements ITileEntityProvider
{
    public static final String INTERNAL_NAME = "energy_consumer_eu";
    
    public BlockConsumerEu() {
        super(Material.field_151573_f, "energy_consumer_eu");
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileEntityConsumerEu(meta + 1);
    }
}
