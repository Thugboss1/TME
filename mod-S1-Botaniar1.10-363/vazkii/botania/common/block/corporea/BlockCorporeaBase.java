// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.corporea;

import vazkii.botania.common.core.helper.InventoryHelper;
import vazkii.botania.common.block.tile.TileSimpleInventory;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import vazkii.botania.common.block.BlockMod;

public abstract class BlockCorporeaBase extends BlockMod
{
    public BlockCorporeaBase(final Material material, final String name) {
        super(material, name);
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileSimpleInventory inv = (TileSimpleInventory)world.func_175625_s(pos);
        InventoryHelper.dropInventory(inv, world, state, pos);
        super.func_180663_b(world, pos, state);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
}
