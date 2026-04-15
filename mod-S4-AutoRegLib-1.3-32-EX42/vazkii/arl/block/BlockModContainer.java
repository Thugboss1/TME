// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.ITileEntityProvider;

public abstract class BlockModContainer extends BlockMod implements ITileEntityProvider
{
    public BlockModContainer(final String name, final Material materialIn, final String... variants) {
        super(name, materialIn, variants);
        this.field_149758_A = true;
    }
    
    public void func_180663_b(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        worldIn.func_175713_t(pos);
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int eventID, final int eventParam) {
        super.func_189539_a(state, worldIn, pos, eventID, eventParam);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        return tileentity != null && tileentity.func_145842_c(eventID, eventParam);
    }
    
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return null;
    }
}
