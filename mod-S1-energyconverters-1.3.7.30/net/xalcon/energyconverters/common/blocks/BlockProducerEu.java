// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.xalcon.energyconverters.common.tiles.TileEntityProducerEu;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;

public class BlockProducerEu extends BlockConverterEuBase implements ITileEntityProvider
{
    public static final String INTERNAL_NAME = "energy_producer_eu";
    
    public BlockProducerEu() {
        super(Material.field_151573_f, "energy_producer_eu");
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileEntityProducerEu(meta + 1);
    }
}
