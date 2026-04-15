// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.xalcon.energyconverters.common.tiles.TileEntityTeslaConsumer;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;

public class BlockConsumerTesla extends BlockBase implements ITileEntityProvider
{
    public static final String INTERNAL_NAME = "energy_consumer_tesla";
    
    public BlockConsumerTesla() {
        super(Material.field_151573_f, "energy_consumer_tesla");
    }
    
    @Nonnull
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return new TileEntityTeslaConsumer();
    }
}
