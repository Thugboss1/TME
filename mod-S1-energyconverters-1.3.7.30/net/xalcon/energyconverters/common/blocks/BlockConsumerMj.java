// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import javax.annotation.Nullable;
import net.xalcon.energyconverters.common.tiles.TileEntityConsumerMj;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;

public class BlockConsumerMj extends BlockBase implements ITileEntityProvider
{
    public static final String INTERNAL_NAME = "energy_consumer_mj";
    
    public BlockConsumerMj() {
        super(Material.field_151573_f, "energy_consumer_mj");
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileEntityConsumerMj();
    }
}
